#!/usr/bin/env python3
"""构建期质量检查，等价于 MDN 的「flaws」：把每页缺什么列出来，并写进 flaws.json。

页面粒度是「一个类一页 + 页内锚点」，所以只有两类页面，各有各的门槛：
- 成品类页：## 描述 / {{Members}} / {{Compat}} + 至少一段已注入的 doctest；
  并且类页里每个成员小节（### 名字 {#锚点}）都要有定义段和 doctest；
- 骨架页（stub: true）：声明块 / {{Members}} / {{Compat}}，且不允许出现 doctest（正文还没写）。

四类结构守卫：
- 孤儿页：content 里有这个 .md、却不是任何类的 index.md（成员已并入类页）；
- 孤儿锚点：类页里写了 `{#锚点}`，但 compat.json 里没有这个成员；
- JDK 8 反射里有、人工清单里缺的成员：真缺口；
- 人工清单标了 java8=true、JDK 8 反射里却没有的成员：版本标注错了。
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
CONTENT = ROOT / 'content'
COMPAT = json.loads((ROOT / 'data' / 'compat.json').read_text(encoding='utf-8'))
LANG = ROOT / 'data' / 'lang-types.json'

CLASS_REQUIRED = ['## 描述', '{{Members', '{{Compat']
STUB_REQUIRED = ['## 语法', '{{Members', '{{Compat']

# 成员小节标题：`### isBlank() {#isBlank}`，锚点由 scripts/merge_members.py 写入
SECTION_RE = re.compile(r'^### .+? \{#([A-Za-z0-9_\-]+)\}\s*$', re.M)
# 分组锚点（## 构造函数 {#group-constructors}）不算成员小节
GROUP_PREFIX = 'group-'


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


def class_dir(cls: str) -> Path:
    """java.lang.String -> content/java/lang/String"""
    return CONTENT.joinpath(*cls.split('.'))


def anchor_of(m: dict) -> str:
    """成员在类页里的锚点：合并页（一组重载共用一个页面）用页面 slug"""
    return m.get('page') or m['slug']


def sections(text: str):
    """切出类页里的成员小节：[(锚点, 标题, 正文行列表)]"""
    out = []
    cur = None
    for line in text.split('\n'):
        m = SECTION_RE.match(line)
        if m:
            title = line[4:].split('{#')[0].strip()
            cur = (m.group(1), title, [])
            out.append(cur)
            continue
        if line.startswith('## ') or line.startswith('### '):
            cur = None
            continue
        if cur is not None:
            cur[2].append(line)
    return out


def check_section(rel, anchor, title, body, issues):
    """一个成员小节：要有定义段、真实跑过的示例，还要把返回值说清楚"""
    text = '\n'.join(body)
    prose = [ln for ln in body if ln.strip() and not ln.startswith('```') and not ln.startswith('<!--')]
    if not prose:
        issues.append((f'{rel}#{anchor}', 'error', '成员小节没有定义段'))
    # 返回值口径：方法是「返回值」，字段是「字段值」——两套词不能串用
    sig = re.search(r'```java\n(.*?)\n```', text, re.S)
    sig = sig.group(1) if sig else ''
    is_ctor = '...' in title
    is_field = '(' not in title and not is_ctor
    has_ret = '**返回值**' in text or '**返回' in text
    is_void = bool(re.search(r'\bvoid\s+\w+\s*\(', sig))
    if is_field and '**返回值**' in text:
        issues.append((f'{rel}#{anchor}', 'error', '字段没有返回值：这段要写「字段值」或直接描述，别用「返回值」'))
    elif not is_field and not is_ctor and not is_void and sig and not has_ret:
        issues.append((f'{rel}#{anchor}', 'error', '方法小节没写返回值：加一段「**返回值**：…」，把边界和是否返回原对象说清楚'))
    if '<!-- doctest' not in text:
        issues.append((f'{rel}#{anchor}', 'error', '成员小节没有 doctest 代码块'))
    elif re.search(r'<!-- doctest [^>]+-->\s*```(java|text)\s*```', text):
        issues.append((f'{rel}#{anchor}', 'error', 'doctest 块是空的，先跑 npm run doctest'))


def check_class_page(rel, text, stub, cls, issues):
    if stub:
        for need in STUB_REQUIRED:
            if need not in text:
                issues.append((rel, 'error', f'骨架页缺少「{need}」'))
        if '```java' not in text:
            issues.append((rel, 'error', '骨架页缺少类型声明代码块'))
        if '<!-- doctest' in text:
            issues.append((rel, 'error', '骨架页不该有 doctest：要么补正文并去掉 stub，要么别放示例'))
        return 0

    for need in CLASS_REQUIRED:
        if need not in text:
            issues.append((rel, 'error', f'类页缺少「{need}」'))
    if '<!-- doctest' not in text:
        issues.append((rel, 'error', '成品类页没有任何 doctest'))
    elif re.search(r'<!-- doctest [^>]+-->\s*```(java|text)\s*```', text):
        issues.append((rel, 'error', 'doctest 块是空的，先跑 npm run doctest'))

    # 成员小节：锚点必须是 compat.json 里的成员，每条都要有定义段和示例
    valid = {anchor_of(m) for m in COMPAT[cls]['members'].values()}
    for anchor, title, body in sections(text):
        if anchor.startswith(GROUP_PREFIX):
            continue
        if anchor not in valid:
            issues.append((f'{rel}#{anchor}', 'error',
                           '孤儿锚点：compat.json 里没有这个成员，左栏和正文都链不到它'))
            continue
        check_section(rel, anchor, title, body, issues)


def check_orphans(issues):
    """content 里有 .md、却不是任何类的 index.md：成员已并入类页，这类页面永远点不到。"""
    java = CONTENT / 'java'
    if not java.is_dir():
        return
    for md in sorted(java.rglob('*.md')):
        if md.name == 'index.md':
            continue                       # 包索引页 / 类页，按目录存在即合法
        issues.append((md.relative_to(CONTENT).as_posix(), 'error',
                       '孤儿页：成员应该写进类页的成员小节，不再单独开页面'))


def check_reflection(warnings, issues):
    """人工清单与 JDK 8 反射互校：缺口要报错，版本标注也要对得上。"""
    if not LANG.exists():
        warnings.append('data/lang-types.json 缺失，跳过反射交叉校验（先跑 npm run lang）')
        return
    types = json.loads(LANG.read_text(encoding='utf-8'))
    for cls, klass in COMPAT.items():
        refl_type = types.get(cls)
        if not refl_type:
            continue
        declared = {m['name'] for m in refl_type['members']}
        # 可用性：声明在类上的 + 从父类型继承来的（default 方法在 declare 里看不见，
        # 例如 String.chars() 是 CharSequence 的 default 方法）
        # protected 清单单独给出：Object.clone/finalize 这类「给子类覆写的契约」
        # 不在 public 成员里，但文档要写，不能当成标注错
        visible = (set(refl_type.get('visible') or [])
                   | set(refl_type.get('protected') or [])
                   | declared)
        hand = {m['name'] for m in klass['members'].values()}
        for name in sorted(declared - hand):
            issues.append((cls, 'error', f'JDK 8 反射有这个成员、人工清单里没有：{name}'))
        for name in sorted(hand - visible):
            wrong = [s for s, m in klass['members'].items() if m['name'] == name and m['java8']]
            if wrong:
                issues.append((f'{cls}#{wrong[0]}', 'error',
                               f'{name} 在 JDK 8 里不存在，却标成了 java8=true'))


def main() -> int:
    issues, warnings = [], []
    hand, stub = [], []
    written: dict[str, tuple[int, int]] = {}

    for md in sorted(CONTENT.rglob('*.md')):
        text = md.read_text(encoding='utf-8')
        fm = frontmatter(text)
        rel = md.relative_to(CONTENT).as_posix()
        key = fm.get('compat')
        if not key:
            continue                       # 非 API 页（首页、包索引、版本页）不查

        # 目录里的 index.md 是类页；成员正文已经并进类页，不再有独立成员页
        if md.name != 'index.md':
            continue                       # 由 check_orphans 统一报
        if not resolve(key) or '#' in key:
            issues.append((rel, 'error', f'类页 compat 外键无法解析：{key}'))
            continue
        is_stub = bool(fm.get('stub'))
        (stub if is_stub else hand).append(key)
        check_class_page(rel, text, is_stub, key, issues)
        # 覆盖按成员算：合并页的多个重载共用一个锚点，锚点在就等于这一组写完了
        anchors = {a for a, _, _ in sections(text) if not a.startswith(GROUP_PREFIX)}
        covered = sum(1 for m in COMPAT[key]['members'].values() if anchor_of(m) in anchors)
        written[key] = (covered, len(COMPAT[key]['members']))

    # 类型覆盖：compat.json 里的每个类都得有类页
    types_missing = [cls for cls in COMPAT if not (class_dir(cls) / 'index.md').exists()]
    for cls in types_missing:
        issues.append((cls, 'error', 'compat.json 里有这个类，但没有 content/<类>/index.md'))

    check_orphans(issues)
    check_reflection(warnings, issues)

    report = {
        'classPages': {'handwritten': len(hand), 'stub': len(stub)},
        'types': {'pages': len(COMPAT) - len(types_missing), 'total': len(COMPAT)},
        'memberSections': {cls: {'written': w, 'total': t}
                           for cls, (w, t) in written.items() if w or t},
        'issues': [{'file': f, 'level': l, 'message': m} for f, l, m in issues],
        'warnings': warnings,
    }
    (ROOT / 'flaws.json').write_text(json.dumps(report, ensure_ascii=False, indent=2) + '\n',
                                     encoding='utf-8')

    done = sum(w for w, _ in written.values())
    total = sum(t for _, t in written.values())
    started = [f'{cls.split(".")[-1]} {w}/{t}' for cls, (w, t) in written.items() if w]
    print(f'类页 {len(hand) + len(stub)} 篇（手写 {len(hand)} / 骨架 {len(stub)}）'
          f' | 类型覆盖 {len(COMPAT) - len(types_missing)}/{len(COMPAT)}'
          f' | 成员正文 {done}/{total}'
          + (f'（{"、".join(started)}）' if started else ''))
    print(f'问题 {len(issues)} 条' + (f'，提醒 {len(warnings)} 条' if warnings else ''))
    for f, level, msg in issues:
        print(f'  [{level}] {f}: {msg}')
    for w in warnings:
        print(f'  [warn] {w}')

    return 1 if any(l == 'error' for _, l, _ in issues) else 0


if __name__ == '__main__':
    sys.exit(main())
