#!/usr/bin/env python3
"""给一个类的每个成员族生成成员页草稿：drafts/<包路径>/<类>/<slug>/index.md

草稿不是页面。**事实部分由数据生成**——完整签名、参数名、`@return`、`@throws`、
版本表里的 slug 清单，全部来自 data/*-members.json（JDK 8 反射 + src.zip javadoc）
与 data/compat.json，写的时候照抄不会错；**叙述部分留「待写」**，那是人唯一要动的地方。

写完用 scripts/audit.py 查漏（待写残留、参数表与签名对不上、示例为空…），
再把目录挪进 content/ 才算发布。

用法：
  python3 scripts/draft_members.py java.util.ArrayList
  python3 scripts/draft_members.py java.util.ArrayList --only add,get
  python3 scripts/draft_members.py java.util.ArrayList --force     # 覆盖已有草稿
"""
import argparse
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / 'drafts'

# 成员族的展示顺序与页内分组一致：构造器 → 静态方法 → 实例方法 → 字段
KIND_ORDER = {'constructor': 0, 'method': 1, 'field': 2}


def load(name):
    return json.loads((ROOT / 'data' / name).read_text(encoding='utf-8'))


def detailed_types():
    """所有 data/*-members.json 里的类（与 gen_compat.py 的 detailed_types 同一口径）"""
    out = {}
    for p in sorted((ROOT / 'data').glob('*-members.json')):
        data = json.loads(p.read_text(encoding='utf-8'))
        if not isinstance(data, dict):
            continue
        for fqcn, t in data.items():
            if isinstance(t, dict) and isinstance(t.get('members'), dict):
                out.setdefault(fqcn, t)
    return out


def zh_map():
    out = {}
    for p in sorted((ROOT / 'data').glob('*-zh.json')):
        out.update(json.loads(p.read_text(encoding='utf-8')))
    return out


def anchor(entry):
    return entry.get('page') or entry['slug']


def display_name(head, kind, simple):
    """页面的显示名：重载合并页用 compat 里的 pageTitle，单页按 h1 的规矩来 ——
    方法 `name()`、字段 `name`、构造器 `Class(...)`，**不带参数列表**（完整签名在正文代码块里）。"""
    if kind == 'constructor':
        return f'{simple}(...)'
    if kind == 'field':
        return head['name']
    return head.get('pageTitle') or head['name'] + '()'


def families(cls):
    """按 compat.json 的 page/slug 归一，把重载收成族：[(anchor, kind, [slug...])]"""
    members = load('compat.json')[cls]['members']
    fam = {}
    for slug, m in members.items():
        fam.setdefault(anchor(m), []).append(slug)
    order = sorted(fam, key=lambda a: (KIND_ORDER.get(members[fam[a][0]]['kind'], 9),
                                       members[fam[a][0]]['name']))
    return [(a, members[fam[a][0]]['kind'], fam[a]) for a in order]


def signature_block(slugs, mem, limit=8):
    """签名代码块：全部重载不超过 limit 个就都列上，否则列前 limit 个并注明总数"""
    sigs = [mem[s]['signature'] for s in slugs]
    shown = sigs[:limit]
    note = ''
    if len(sigs) > limit:
        note = (f'<!-- 共 {len(sigs)} 个重载，上面是其中 {limit} 个；'
                f'剩下的 {"、".join(slugs[limit:])} 形状同类，用文字概括即可 -->\n')
    return '```java\n' + '\n'.join(shown) + '\n```\n' + note


def param_block(slugs, mem):
    """参数表骨架：参数名取并集（重载之间同名，非同名说明这组形状差得远）"""
    names, docs = [], {}
    for s in slugs:
        for p in mem[s].get('param_docs') or []:
            if p['name'] not in names:
                names.append(p['name'])
            if p.get('doc'):
                docs.setdefault(p['name'], p['doc'])
    if not names:
        return ''
    rows = [f'<dt><code>{n}</code></dt>\n<dd>待写</dd>' for n in names]
    tail = ('\n<!-- 参数含义参照：' + '；'.join(f'{n}={docs[n]}' for n in names if n in docs)
            + ' -->\n' if docs else '')
    return '## 参数\n\n<dl class="api-list">\n' + '\n'.join(rows) + '\n</dl>\n' + tail


def returns_block(slugs, mem):
    """返回值：javadoc 的 @return 原文先摆进注释，人改写成中文口径"""
    docs = []
    for s in slugs:
        r = mem[s].get('returns')
        if r and r not in docs:
            docs.append(r)
    if not docs:
        return ''
    return ('## 返回值\n\n待写\n\n<!-- javadoc @return: ' + ' / '.join(docs) + ' -->\n')


def throws_block(slugs, mem):
    seen = []
    for s in slugs:
        for t in mem[s].get('throws') or []:
            if t['type'] not in seen:
                seen.append(t['type'])
    if not seen:
        return ''
    rows = '\n'.join(f'| 待写 | `{t}` |' for t in seen)
    return f'## 异常\n\n| 情况 | 抛出的异常 |\n|---|---|\n{rows}\n'


def draft(cls, a, kind, slugs, compat, mem, zh):
    members = compat[cls]['members']
    head = members[slugs[0]]
    simple = compat[cls]['title']
    title = display_name(head, kind, simple)
    hint = zh.get(f'{cls}#{head["name"]}', '')
    body = []
    body.append('---')
    body.append(f'title: {title}')
    body.append(f'compat: {cls}#{head.get("page") or head["slug"]}')
    body.append('draft: true')
    body.append('---\n')
    body.append(f'# {title}\n')
    body.append('<!-- 待写：一段话说清这组重载做什么、什么时候用它。下面这条是 javadoc 原文，'
                '仅供参照，写完正文连同本条注释一起删掉。 -->')
    if hint:
        body.append(f'<!-- 已有中文说明（data/*-zh.json）：{hint} -->')
    for s in slugs:
        en = mem[s].get('summary_en', '')
        en = ' '.join(en.split())
        if en:
            body.append(f'<!-- javadoc({s}): {en[:400]} -->')
    body.append('')
    body.append(signature_block(slugs, mem))
    if kind == 'field':
        body.append('**字段值**：待写\n')
    else:
        body.append(param_block(slugs, mem))
        if kind != 'constructor':
            body.append(returns_block(slugs, mem))
        body.append(throws_block(slugs, mem))
    body.append('## 示例\n')
    body.append(f'<!-- doctest java/{"/".join(cls.split(".")[1:-1])}/{simple}/{head["name"].capitalize()}.java'
                f'#{a} -->\n```java\n```\n<!-- /doctest -->\n')
    body.append('## 版本兼容性\n')
    refs = ', '.join(f'{cls}#{s}' for s in slugs)
    body.append('{{Compat ' + refs + '}}\n')
    body.append('## 参见\n')
    body.append('<!-- 待写：用 Jref 指向相关的成员，每个后面跟一句为什么相关 -->\n')
    return '\n'.join(x for x in body if x is not None)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('cls')
    ap.add_argument('--only', default='', help='只生成这几个成员族（逗号分隔的族锚点）')
    ap.add_argument('--force', action='store_true', help='覆盖已有草稿')
    args = ap.parse_args()

    compat = load('compat.json')
    if args.cls not in compat:
        raise SystemExit(f'compat.json 里没有 {args.cls}')
    detail = detailed_types().get(args.cls)
    if not detail:
        raise SystemExit(f'data/*-members.json 里没有 {args.cls}：先跑 scripts/gen_pkg.py')
    zh = zh_map()
    only = {s.strip() for s in args.only.split(',') if s.strip()}

    outdir = OUT.joinpath(*args.cls.split('.'))
    made = skipped = 0
    for a, kind, slugs in families(args.cls):
        if only and a not in only:
            continue
        path = outdir / a / 'index.md'
        if path.exists() and not args.force:
            skipped += 1
            continue
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(draft(args.cls, a, kind, slugs, compat, detail['members'], zh),
                        encoding='utf-8')
        made += 1
    print(f'{args.cls}: 生成 {made} 篇草稿' + (f'，已存在跳过 {skipped} 篇' if skipped else '')
          + f' -> {outdir.relative_to(ROOT)}/')


if __name__ == '__main__':
    main()
