#!/usr/bin/env python3
"""把 String 的 57 个成员页合并进类页 `content/java/lang/String/index.md`。

页面粒度定为「一个类一页 + 页内锚点」：成员不再是独立路由，而是类页里的
`### 名字() {#slug}` 小节，URL 变成 `/java/lang/String/#isBlank`。原成员页地址
由 `data/redirects.json` 记录，构建时生成 meta refresh 跳转页（见 .vitepress/config.ts）。

成员页里的小节按统一规则折叠成紧凑结构，正文与 doctest 标记一个字都不改：

    ## 语法 / ## 描述 / ## 通用规则      -> 去掉标题，正文直接接在定义段后面
    ## 版本兼容性                        -> 整节删掉（类页底部有一张覆盖全部成员的表）
    ## 示例 / ## 参见                    -> **示例** / **参见**
    ## 其它（合并页里的主题分类）        -> #### 其它
    ### 参数 / ### 返回值 / ### 小标题    -> **参数** / **返回值** / **小标题**

用法：python3 scripts/merge_members.py [--dry-run]
"""
import json
import re
import shutil
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
CONTENT = ROOT / 'content'
COMPAT = json.loads((ROOT / 'data' / 'compat.json').read_text(encoding='utf-8'))
REDIRECTS = ROOT / 'data' / 'redirects.json'
BACKUP = Path('/tmp/java-mdn-string-members')

KIND_ORDER = [
    ('constructor', '构造函数', 'constructors'),
    ('field', '字段', 'fields'),
    ('method', '实例方法', 'methods'),
    ('nested', '嵌套类型', 'nested'),
]

FLATTEN = {'语法', '描述', '通用规则'}      # 标题去掉，正文留下
LABELED = {'示例', '参见'}                  # 标题换成粗体标签


def label(m: dict, simple: str) -> str:
    if m['kind'] == 'constructor':
        return f'{simple}(...)'
    if m['kind'] in ('field', 'nested'):
        return m['name']
    return m['name'] + '()'


def anchor(m: dict) -> str:
    """成员在类页里的锚点：合并页（一组重载共用一个页面）用页面 slug"""
    return m.get('page') or m['slug']


def strip_frontmatter(text: str) -> str:
    return re.sub(r'^---\n.*?\n---\n', '', text, count=1, flags=re.S)


def convert(text: str, title: str, anch: str) -> str:
    """一个成员页 -> 类页里的一个 ### 小节（含锚点）"""
    lines = strip_frontmatter(text).split('\n')

    # 去掉 `# String.isBlank()` 这一行，定义段从它下一行开始
    start = 0
    while start < len(lines) and not lines[start].startswith('# '):
        start += 1
    lines = lines[start + 1:]

    # 第一个 `## ` 之前是「一句定义」，原样保留
    head = 0
    while head < len(lines) and not lines[head].startswith('## '):
        head += 1
    intro = '\n'.join(lines[:head]).strip()

    out: list[str] = []
    dropping = False
    for line in lines[head:]:
        if line.startswith('## '):
            name = line[3:].strip()
            dropping = name == '版本兼容性'
            if dropping or name in FLATTEN:
                continue
            if name in LABELED:
                out += ['', f'**{name}**', '']
                continue
            out += ['', f'#### {name}', '']
            continue
        if dropping:
            continue
        if line.startswith('### '):
            sub = line[4:].strip()
            out += ['', f'**{sub}**', '']
            continue
        out.append(line)

    body = '\n'.join(out)
    # 成员页之间的相对链接（./strip.md）在同一个页面里变成锚点
    body = re.sub(r'\]\(\./([A-Za-z0-9_\-]+)\.md\)', r'](#\1)', body)
    body = re.sub(r'\n{3,}', '\n\n', body).strip()

    return f'### {title} {{#{anch}}}\n\n{intro}\n\n{body}\n'


def main() -> int:
    dry = '--dry-run' in sys.argv
    klass = COMPAT['java.lang.String']
    simple = 'String'
    page = CONTENT / 'java' / 'lang' / simple / 'index.md'
    original = page.read_text(encoding='utf-8')

    # 类页原有的 `# String` 到 `{{Members}}` 之间是手写导语，原样留下；
    # `## 版本兼容性` 之后是页脚，也原样留下。中间插成员正文。
    members_macro = '{{Members java.lang.String}}'
    compat_head = '## 版本兼容性'
    if members_macro not in original or compat_head not in original:
        print('✗ 类页结构与预期不符，先人工确认')
        return 1
    lead = original.split(members_macro)[0].rstrip()
    tail = compat_head + original.split(compat_head, 1)[1]

    sections: list[str] = []
    redirects: dict[str, str] = {}
    used = set()
    for kind, zh, group_id in KIND_ORDER:
        rows = [m for m in klass['members'].values() if m['kind'] == kind]
        if not rows:
            continue
        rows.sort(key=lambda m: label(m, simple).lower())
        seen, blocks = set(), []
        for m in rows:
            anch = anchor(m)
            if anch in seen:
                continue
            seen.add(anch)
            src = page.parent / (anch + '.md')
            if not src.exists():
                continue                      # 还没写正文的成员：只出现在 {{Members}} 索引里
            used.add(src.name)
            blocks.append(convert(src.read_text(encoding='utf-8'), label(m, simple), anch))
            redirects[f'/java/lang/{simple}/{anch}'] = f'#{anch}'
        if not blocks:
            continue
        # 分组标题的 id 加 group- 前缀，避免和「组级小节」的锚点撞名
        sections.append(f'## {zh} {{#group-{group_id}}}\n\n' + '\n'.join(blocks))

    body = lead + '\n\n' + members_macro + '\n\n' + '\n'.join(sections) + '\n\n' + tail

    # 页脚的「参见」还指向已删除的成员页，统一改成锚点
    body = re.sub(r'\(/java/lang/String/([A-Za-z0-9_\-]+)\)', r'(#\1)', body)

    if dry:
        print(body[:3000])
        print(f'\n--- dry-run: {len(used)} 个成员页 -> {len(redirects)} 条跳转，'
              f'合并后 {len(body.splitlines())} 行 ---')
        return 0

    # 备份后删掉成员页，再写回类页
    if BACKUP.exists():
        shutil.rmtree(BACKUP)
    BACKUP.mkdir(parents=True)
    for name in sorted(used):
        shutil.copy2(page.parent / name, BACKUP / name)
        (page.parent / name).unlink()
    page.write_text(body, encoding='utf-8')
    REDIRECTS.write_text(json.dumps(redirects, ensure_ascii=False, indent=2, sort_keys=True) + '\n',
                         encoding='utf-8')

    print(f'✅ 合并 {len(used)} 个成员页 -> {page.relative_to(ROOT)}'
          f'（{len(body.splitlines())} 行）；备份在 {BACKUP}')
    print(f'   跳转表 {REDIRECTS.relative_to(ROOT)}：{len(redirects)} 条')
    return 0


if __name__ == '__main__':
    sys.exit(main())
