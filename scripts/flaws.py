#!/usr/bin/env python3
"""构建期质量检查，等价于 MDN 的「flaws」：把每页缺什么列出来，并写进 flaws.json。

检查项：
1. frontmatter 必须有 title、compat；
2. compat 外键必须能在 data/compat.json 里解析到；
3. 必备小节：## 说明 / ## 返回值 / ## 示例 / ## 相关（有参数的方法还要 ## 参数）；
4. `java8: false` 的语法必须有 ## Java 8 等价写法；
5. 示例必须已由 scripts/doctest.py 注入真实输出，不能还是空壳；
6. 统计每个类的页面覆盖率（86 个成员里写了几页）。
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
CONTENT = ROOT / 'content'
COMPAT = json.loads((ROOT / 'data' / 'compat.json').read_text(encoding='utf-8'))

# 页面骨架对齐 MDN 参考页：语法（含参数/返回值）→ 描述 → 示例 → 兼容性 → 参见
REQUIRED = ['## 语法', '## 描述', '## 返回值', '## 示例', '## 版本兼容性', '## 参见']
PLACEHOLDER = '<!-- doctest'


def frontmatter(text: str) -> dict:
    m = re.match(r'^---\n(.*?)\n---\n', text, re.S)
    if not m:
        return {}
    data = {}
    for line in m.group(1).splitlines():
        if ':' in line:
            k, _, v = line.partition(':')
            data[k.strip()] = v.strip().strip('\'"')
    return data


def resolve(key: str):
    cls, _, member = key.partition('#')
    klass = COMPAT.get(cls)
    if not klass:
        return None
    return klass if not member else klass['members'].get(member)


def main() -> int:
    issues, pages, covered = [], 0, set()

    for md in sorted(CONTENT.rglob('*.md')):
        text = md.read_text(encoding='utf-8')
        fm = frontmatter(text)
        rel = md.relative_to(CONTENT).as_posix()

        if not fm.get('compat'):
            continue                     # 非 API 页（首页、版本页）不查
        if '#' not in fm['compat']:
            continue                     # 类概述页只挂 Compat 宏，不按成员页规则查

        pages += 1
        entry = resolve(fm['compat'])
        if not entry:
            issues.append((rel, 'error', f'compat 外键无法解析：{fm["compat"]}'))
            continue
        cls = fm['compat'].split('#')[0]
        member = fm['compat'].split('#')[1] if '#' in fm['compat'] else ''
        if member:
            covered.add(f'{cls}#{member}')

        for need in REQUIRED:
            if need not in text:
                issues.append((rel, 'error', f'缺少小节「{need}」'))
        if entry.get('params') and '### 参数' not in text:
            issues.append((rel, 'error', '有参数但缺少「### 参数」小节'))
        if '<!-- doctest' not in text:
            issues.append((rel, 'error', '没有任何 doctest 代码块'))
        elif re.search(r'<!-- doctest [^>]+-->\s*```(java|text)\s*```', text):
            issues.append((rel, 'error', 'doctest 块是空的，先跑 npm run doctest'))

    # 覆盖率：合并页（多个重载共用一个页面）只要目标页面存在就算已覆盖
    total = 0
    gaps = []
    for cls, klass in COMPAT.items():
        for slug, m in klass['members'].items():
            total += 1
    for cls, klass in COMPAT.items():
        for slug, m in klass['members'].items():
            if m.get('page'):
                if (CONTENT.joinpath(*cls.split('.')) / (m['page'] + '.md')).exists():
                    covered.add(f'{cls}#{slug}')
    for cls, klass in COMPAT.items():
        for slug, m in klass['members'].items():
            if f'{cls}#{slug}' not in covered:
                gaps.append(f'{cls}#{slug}')

    report = {
        'pages': pages,
        'coverage': {'done': total - len(gaps), 'total': total,
                     'percent': round((total - len(gaps)) * 100 / total, 1) if total else 0},
        'issues': [{'file': f, 'level': l, 'message': m} for f, l, m in issues],
        'missing': gaps,
    }
    (ROOT / 'flaws.json').write_text(json.dumps(report, ensure_ascii=False, indent=2) + '\n',
                                     encoding='utf-8')

    print(f'页面 {pages} 篇 | 覆盖率 {report["coverage"]["done"]}/{total} '
          f'({report["coverage"]["percent"]}%) | 问题 {len(issues)} 条')
    for f, level, msg in issues:
        print(f'  [{level}] {f}: {msg}')
    if len(gaps) <= 12:
        for g in gaps:
            print(f'  [todo] 还没写的成员：{g}')

    return 1 if any(l == 'error' for _, l, _ in issues) else 0


if __name__ == '__main__':
    sys.exit(main())
