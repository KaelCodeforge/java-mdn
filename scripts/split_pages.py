#!/usr/bin/env python3
"""把一个类页里的成员小节拆成独立成员页。

「一个类一页」在 String 上滚到 6600 行，找一条语法要翻半天。改成「每个语法一页」：
类页只留概述 + 成员一览 + 版本兼容表，每个成员小节落到 <类目录>/<slug>/index.md。

    content/java/lang/String/index.md               类页
    content/java/lang/String/charAt/index.md        成员页
    content/java/lang/String/constructors/index.md  合并页（一组重载共用）

用法：
    python3 scripts/split_pages.py            # 拆全部已写成员
    python3 scripts/split_pages.py --dry-run  # 只打印，不写文件
"""
import argparse
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
CONTENT = ROOT / 'content'
COMPAT = json.loads((ROOT / 'data' / 'compat.json').read_text(encoding='utf-8'))

# 成员分组标题：## 实例方法 {#group-methods}
GROUP_RE = re.compile(r'^## (?:字段|构造函数|实例方法) \{#group-[A-Za-z]+\}\s*$')
# 成员小节：### charAt() {#charAt}
MEMBER_RE = re.compile(r'^### (.+?) \{#([A-Za-z0-9_-]+)\}\s*$')
# 独立成行的粗体小标题
BOLD_RE = re.compile(r'^\*\*(.+?)\*\*\s*$')

# 定义段里这些粗体是结构，拆页后升级成 h2，右侧「在本页」才有内容
PROMOTE = {'参数', '返回值', '异常', '字段值', '实现约束', '语法', '类型参数'}
# 这两个之后是示例区，里面的粗体是示例自己的小标题，保持原样
SECTION_MARKS = {'示例', '参见'}

# 页内锚点链接：类页里的 [equals](#equals) 拆页后得指向成员页
ANCHOR_LINK_RE = re.compile(r'\]\(#([A-Za-z0-9_-]+)\)')
# 成员页指向兄弟类的相对链接：../String/index.md 要先上一层才能到 lang/
SIBLING_RE = re.compile(r'\]\(\.\./([A-Za-z0-9_]+/index\.md)\)')
# 行内定义段：`**参数**：xxx`——挤在一行里，拆页后要摊成 `## 参数`
INLINE_HEAD_RE = re.compile(r'\*\*(参数|返回值|返回|异常|字段值|实现约束)\*\*：')
# `**返回**：` 和 `**返回值**：` 是同一节
HEAD_ALIAS = {'返回': '返回值'}


def frontmatter(text: str):
    m = re.match(r'^---\n(.*?)\n---\n', text, re.S)
    if not m:
        return {}, text
    fm = {}
    for line in m.group(1).splitlines():
        if ':' in line:
            k, _, v = line.partition(':')
            fm[k.strip()] = v.strip().strip('\'"')
    return fm, text[m.end():]


def split_members(text: str):
    """切出 (分组之前的部分, [(slug, 标题, 正文行)], 分组之后的部分)。

    只有落在 `## 字段/构造函数/实例方法` 之下的 `###` 才是成员小节；
    Comparable 的 `## 示例` 下面也有一堆 `###`，那些是用法示例，留在类页。
    """
    lines = text.split('\n')
    in_group = False
    head, tail, members = [], [], []
    cur = None                     # (slug, title, body)
    for line in lines:
        if GROUP_RE.match(line):
            in_group = True
            if cur is not None:
                members.append(cur)
                cur = None
            continue
        if line.startswith('## '):
            # 出了成员分组区：`## 版本兼容性`/`## 参见`/`## 示例` 都从这里开始
            if cur is not None:
                members.append(cur)
                cur = None
            in_group = False
        if in_group:
            m = MEMBER_RE.match(line)
            if m:
                if cur is not None:
                    members.append(cur)
                cur = (m.group(2), m.group(1), [])
                continue
            if cur is not None:
                cur[2].append(line)
            continue
        if members:
            tail.append(line)
        else:
            head.append(line)
    if cur is not None:
        members.append(cur)
    return head, members, tail


def expand_inline(line: str):
    """`**参数**：`i` —— 计数对象。**返回**：1 的个数。` 摊成两个 h2 小节。

    一页里挤两个标签的写法最常见（参数+返回同一行），所以按标签位置切段，
    而不是只认行首。
    """
    marks = list(INLINE_HEAD_RE.finditer(line))
    out = []
    pre = line[:marks[0].start()].strip()
    if pre:
        out.extend([pre, ''])
    for i, m in enumerate(marks):
        end = marks[i + 1].start() if i + 1 < len(marks) else len(line)
        text = line[m.end():end].strip()
        if out and out[-1] != '':
            out.append('')
        out.extend(['## ' + HEAD_ALIAS.get(m.group(1), m.group(1)), ''])
        if text:
            out.extend([text, ''])
    return out


def promote(body):
    """把定义段里的 `**参数**` 升级成 `## 参数`，示例区的粗体小标题不动。"""
    out, in_example = [], False
    for line in body:
        m = BOLD_RE.match(line.strip())
        if m and m.group(1) in SECTION_MARKS:
            in_example = m.group(1) == '示例'
            out.append('## ' + m.group(1))
            continue
        if not in_example and m and m.group(1) in PROMOTE:
            out.append('## ' + m.group(1))
            continue
        if not in_example and INLINE_HEAD_RE.search(line):
            out.extend(expand_inline(line))
            continue
        out.append(line)
    return out


def trim(lines):
    """去掉首尾空行。"""
    out = list(lines)
    while out and not out[0].strip():
        out.pop(0)
    while out and not out[-1].strip():
        out.pop()
    return out


def ensure_example_head(lines):
    """示例前没有 `## 示例` 就补一个。

    原文里示例往往直接跟在定义段后面，连标题都不写；拆页后右侧「在本页」就少一块，
    也看不出哪段是示例。字段页、构造器页甚至整页一个 h2 都没有。
    """
    idx = next((i for i, line in enumerate(lines) if line.startswith('<!-- doctest')), None)
    if idx is None:
        return lines
    prev = next((line for line in reversed(lines[:idx]) if line.startswith('## ')), None)
    if prev == '## 示例':
        return lines
    head = lines[:idx]
    if head and head[-1].strip():
        head = head + ['']
    return head + ['## 示例', ''] + lines[idx:]


def squeeze(text: str) -> str:
    """连续空行压成一个——行内定义段摊开后常留下双空行。"""
    return re.sub(r'\n{3,}', '\n\n', text)


def rewrite_class_links(text: str, slugs: set) -> str:
    """类页里的 `[equals](#equals)` -> `[equals](equals/)`，指向新的成员页。"""
    return ANCHOR_LINK_RE.sub(
        lambda m: f']({m.group(1)}/)' if m.group(1) in slugs else m.group(0), text)


def rewrite_member_links(text: str, slugs: set) -> str:
    """成员页里的 `[equals](#equals)` -> `[equals](../equals/)`（兄弟成员页）。"""
    text = ANCHOR_LINK_RE.sub(
        lambda m: f'](../{m.group(1)}/)' if m.group(1) in slugs else m.group(0), text)
    # ../String/index.md 在成员页里少了一层：成员页多了一级目录
    return SIBLING_RE.sub(lambda m: f'](../../{m.group(1)})', text)


def compat_section(cls, klass, slug):
    """成员页的版本表。合并页把该页覆盖的所有重载都列出来，一行一个签名。"""
    keys = [f'{cls}#{m["slug"]}' for m in klass['members'].values()
            if (m.get('page') or m['slug']) == slug]
    keys = keys or [f'{cls}#{slug}']
    return '## 版本兼容性\n\n{{Compat ' + ', '.join(keys) + '}}'


def with_compat(body: str, block: str) -> str:
    """版本表放在示例之后、参见之前（MDN 把兼容性放在页尾）。"""
    marker = '\n## 参见'
    if marker in body:
        return body.replace(marker, f'\n{block}\n{marker}', 1)
    return body.rstrip() + '\n\n' + block


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--dry-run', action='store_true')
    args = ap.parse_args()

    made, kept = 0, []
    for cls, klass in COMPAT.items():
        page = CONTENT.joinpath(*cls.split('.')) / 'index.md'
        if not page.exists():
            continue
        fm, body = frontmatter(page.read_text(encoding='utf-8'))
        if fm.get('stub'):
            continue                       # 骨架页没有成员小节
        head, members, tail = split_members(body)
        if not members:
            continue
        known = {m.get('page') or m['slug'] for m in klass['members'].values()}
        orphans = [s for s, _, _ in members if s not in known]
        if orphans:
            print(f'跳过 {cls}：这些小节不是 compat.json 里的成员 {orphans}', file=sys.stderr)
            continue

        for slug, title, sec in members:
            target = CONTENT.joinpath(*cls.split('.')) / slug / 'index.md'
            body_lines = squeeze(rewrite_member_links(
                '\n'.join(ensure_example_head(promote(trim(sec)))), known))
            body_lines = with_compat(body_lines, compat_section(cls, klass, slug))
            text = '\n'.join([
                '---',
                f'title: {title}',
                f'compat: {cls}#{slug}',
                '---',
                '',
                f'# {title}',
                '',
                body_lines,
                '',
            ])
            made += 1
            if not args.dry_run:
                target.parent.mkdir(parents=True, exist_ok=True)
                target.write_text(text, encoding='utf-8')

        # 类页：概述 + 成员一览 + 版本兼容表，成员小节与分组标题都不留
        head_text = rewrite_class_links('\n'.join(trim(head)), known)
        tail_text = rewrite_class_links('\n'.join(trim(tail)), known)
        page_text = '\n'.join([
            '---',
            *[f'{k}: {v}' for k, v in fm.items()],
            '---',
            '',
            head_text,
            '',
            tail_text,
            '',
        ])
        kept.append((cls, len(members)))
        if not args.dry_run:
            page.write_text(page_text, encoding='utf-8')

    for cls, n in kept:
        print(f'{cls}: 拆出 {n} 个成员页')
    print(f'合计 {made} 个成员页' + ('（dry-run，未写盘）' if args.dry_run else ''))


if __name__ == '__main__':
    main()
