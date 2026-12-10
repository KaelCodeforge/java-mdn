#!/usr/bin/env python3
"""为 java.lang 里还没有正文的类型生成「骨架页」。

骨架页只放能从 JDK 确证的内容：一句中文说明（取自包页）、声明行、成员清单（{{Members}}）、
类级版本表（{{Compat}}）。正文、示例、逐成员版本留给人工补——页头标了 `stub: true`，
scripts/flaws.py 据此把「正文待补」单独统计，不混进已经写完的成员页。

**只生成缺失的页面，已存在的一律跳过**，所以人工写好的页面不会被覆盖；
唯一例外是 `stub: true` 的骨架页——包页里那句中文摘要变了，会跟着同步那一行。

用法：python3 scripts/gen_pages.py
"""
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
TYPES = ROOT / 'data' / 'lang-types.json'
LANGS = ROOT / 'content' / 'java' / 'lang'

KIND_ZH = {'class': '类', 'interface': '接口', 'enum': '枚举', 'annotation': '注解'}

TEMPLATE = '''---
title: {simple}
compat: {fqcn}
stub: true
---

# {simple}

{summary}

## 语法

```java
{declaration}
```

## 描述

这一页目前只有「结构」：类型信息与成员清单都是从 JDK 反射出来的，签名可以直接查；用法、边界条件和示例还没写。
骨架与 [`String`](../String/index.md) 一致，后续按同样的骨架逐页补正文。

{{{{Members {fqcn}}}}}

## 版本兼容性

{{{{Compat {fqcn}}}}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型，本{kind_zh}{since_note}
'''


def strip_stub(page: Path):
    """读 frontmatter，只对 stub: true 的骨架页返回行列表；否则返回 None。"""
    text = page.read_text(encoding='utf-8')
    parts = text.split('---')
    if len(parts) < 3 or 'stub: true' not in parts[1]:
        return None
    return text.split('\n')


def refresh_block(page: Path, simple: str, heading: str, body: str) -> bool:
    """骨架页的摘要行、声明行跟着数据走（只改 stub: true 的页面，只换那一段）。"""
    lines = strip_stub(page)
    if lines is None:
        return False
    try:
        i = lines.index(heading)
    except ValueError:
        return False
    if heading == '# ' + simple:
        # 摘要：标题下空一行就是那句中文说明
        if i + 2 < len(lines) and lines[i + 2] != body:
            lines[i + 2] = body
            page.write_text('\n'.join(lines), encoding='utf-8')
            return True
        return False
    # 代码块：## 语法 下面 ```java ... ``` 围栏里的内容就是声明行
    for j in range(i + 1, len(lines)):
        if lines[j].startswith('```java'):
            try:
                k = lines.index('```', j + 1)
            except ValueError:
                return False
            if '\n'.join(lines[j + 1:k]) == body:
                return False
            lines[j + 1:k] = body.split('\n')
            page.write_text('\n'.join(lines), encoding='utf-8')
            return True
    return False


def main():
    data = json.loads(TYPES.read_text(encoding='utf-8'))
    written, skipped, refreshed = [], [], []
    for fqcn, t in sorted(data.items()):
        simple = t['simple']
        page = LANGS / simple / 'index.md'
        if page.exists():
            skipped.append(simple)
            changed = refresh_block(page, simple, '# ' + simple, t['summary'])
            changed = refresh_block(page, simple, '## 语法', t['declaration']) or changed
            if changed:
                refreshed.append(simple)
            continue
        page.parent.mkdir(parents=True, exist_ok=True)
        body = TEMPLATE.format(
            simple=simple,
            fqcn=fqcn,
            summary=t['summary'],
            declaration=t['declaration'],
            kind_zh=KIND_ZH.get(t['kind'], '类型'),
            since_note=f'从 JDK {t["since"]} 起提供' if t['since'] else '的起始版本待核',
        )
        page.write_text(body, encoding='utf-8')
        written.append(simple)
    print(f'✅ 生成骨架页 {len(written)} 篇，跳过已存在 {len(skipped)} 篇')
    if written:
        print('   新增:', ', '.join(written))
    if refreshed:
        print('   摘要/声明已同步:', ', '.join(refreshed))


if __name__ == '__main__':
    main()
