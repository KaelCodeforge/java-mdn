#!/usr/bin/env python3
"""把 compat.json 里的成员族批量生成成**可发布**的成员页。

和 scripts/draft_members.py 的区别：草稿留「待写」给人改，这里生成的页面直接进
content/，事实部分（签名、参数名、`@return`、`@throws`、兼容表的全部 slug）全部来自
data/*-members.json；叙述部分用两条腿站着：

1. 有中文摘要（data/*-zh.json）就用它当前两句；
2. 没有就用签名结构拼一句中文（静态/实例、几个参数、返回什么），
   再把 javadoc 原文以「规范原文」引用块附上——不装成中文，读者知道那是权威原文。

页头标 `generated: true`：scripts/flaws.py 对这级的页面放宽「必须有跑过的示例」，
改为必须显式写 `<!-- 示例待补 -->`；补了手写示例就删掉这行、去掉标记。

**只生成缺失的页面**，已存在的一律跳过（手写页永远不会被覆盖）。

用法：
  python3 scripts/gen_members.py                    # 全部包
  python3 scripts/gen_members.py --pkg java.util    # 只跑一个包
  python3 scripts/gen_members.py --only java.util.HashMap
  python3 scripts/gen_members.py --force            # 重写已有的 generated 页
"""
import argparse
import html
import json
import re
from pathlib import Path

import paramnames as PN

ROOT = Path(__file__).resolve().parent.parent
CONTENT = ROOT / 'content'

KIND_ORDER = {'constructor': 0, 'method': 1, 'field': 2, 'nested': 3}
KIND_ZH = {'constructor': '构造器', 'method': '方法', 'field': '字段', 'nested': '嵌套类型'}
SIG_LIMIT = 8


def load(name):
    return json.loads((ROOT / 'data' / name).read_text(encoding='utf-8'))


def detailed_types():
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
    if kind == 'constructor':
        return f'{simple}(...)'
    if kind in ('field', 'nested'):
        return head['name']
    return head.get('pageTitle') or head['name'] + '()'


def families(members):
    """按 page/slug 归族，顺序：构造器 → 静态 → 实例 → 字段"""
    fam = {}
    for slug, m in members.items():
        fam.setdefault(anchor(m), []).append(slug)
    order = sorted(fam, key=lambda a: (KIND_ORDER.get(members[fam[a][0]]['kind'], 9),
                                       members[fam[a][0]]['name']))
    return [(a, members[fam[a][0]]['kind'], fam[a]) for a in order]


JAVADOC_TAGS = re.compile(r'</?(?:tt|i|b|code|p|em|strong)>')
INLINE_CODE = re.compile(r'\{@code\s+([^}]*)\}')
INLINE_LINK = re.compile(r'\{@link(?:plain)?\s+([^}]*)\}')


def clean(s):
    """javadoc 摘要/参数说明 → 一行纯文本（保留反引号语义之外的原文，不翻译）"""
    if not s:
        return ''
    s = INLINE_CODE.sub(r'`\1`', s)
    s = INLINE_LINK.sub(lambda m: m.group(1).split()[-1].rstrip(')').split('.')[-1], s)
    s = re.sub(r'\{@\w+\s*([^}]*)\}', r'\1', s)
    s = JAVADOC_TAGS.sub('', s)
    s = s.replace('{@inheritDoc}', '').replace('&lt;', '<').replace('&gt;', '>')
    # 正文不许出现版本话术（守卫会拦），javadoc 原文里带的也一并中和掉
    s = re.sub(r'(?:Java|JDK)\s*\d+(?:\.\d+)*', '早期发行版', s)
    s = s.replace('&amp;', '&').replace('<', '&lt;').replace('>', '&gt;')
    s = ' '.join(s.split())
    return s.strip(' .')


def plain(s):
    """同一套清洗，但不转义 HTML 实体——给反引号代码片段用（markdown 会自己转义）"""
    return clean(s).replace('&lt;', '<').replace('&gt;', '>').replace('&amp;', '&')


def shorten(s, limit=90):
    return s if len(s) <= limit else s[:limit].rstrip(' ,;') + '…'


def params_of(m):
    """参数个数：按签名括号里切，不能按逗号直接 split——泛型里的逗号会多算"""
    return PN.sig_parts(m.get('signature') or '')


def structural_sentence(head, kind, slugs, mem, simple):
    """没有中文摘要时的一句中文：只描述签名结构，不猜语义"""
    name = head['name']
    ret = plain(head.get('returns_type') or '')
    if kind == 'field':
        bits = [f'`{simple}` 的 `{name}` 字段', f'类型 `{ret}`']
        if head.get('final'):
            bits.append('不可变')
        if head.get('static'):
            bits.append('属于类本身')
        return '，'.join(bits) + '。'
    if kind == 'constructor':
        extra = f'共 {len(slugs)} 个重载' if len(slugs) > 1 else '只有一个重载'
        return f'`{simple}` 的构造器重载组，{extra}，参数形状见下面的签名块。'
    if kind == 'nested':
        k = {'class': '类', 'interface': '接口', 'enum': '枚举', 'annotation': '注解'}.get(
            head.get('returns_type') or '', '类型')
        return f'`{simple}` 里声明的嵌套{k} `{name}`。'
    bits = [f'`{simple}` 的 `{name}` 是{"静态" if head.get("static") else "实例"}方法']
    counts = {len(params_of(mem[s])) for s in slugs}
    if len(counts) == 1:
        n = counts.pop()
        bits.append('不接收参数' if n == 0 else f'接收 {n} 个参数')
    rets = {plain(mem[s].get('returns_type') or '') for s in slugs} - {''}
    if len(rets) == 1:
        only = next(iter(rets))
        if only != 'void':
            bits.append(f'返回 `{only}`')
    if len(slugs) > 1:
        bits.append(f'共 {len(slugs)} 个重载')
    return '，'.join(bits) + '。'


def signature_block(cls, slugs, mem):
    if mem[slugs[0]].get('kind') == 'nested':
        sigs = [mem[s]['signature'] for s in slugs]
    else:
        sigs = [PN.with_param_names(mem[s]['signature'], PN.names_for(mem[s], cls)) for s in slugs]
    block = '```java\n' + '\n'.join(sigs[:SIG_LIMIT]) + '\n```'
    if len(sigs) > SIG_LIMIT:
        block += f'\n\n共 {len(sigs)} 个重载，上面列的是前 {SIG_LIMIT} 个，其余形状同类。'
    return block


def param_block(cls, slugs, mem):
    names, docs = [], {}
    for s in slugs:
        m = mem[s]
        new_names = PN.names_for(m, cls)
        old_docs = PN.docs_list(m)
        for i, new in enumerate(new_names):
            if new not in names:
                names.append(new)
            doc = old_docs[i][1] if i < len(old_docs) else None
            if doc and new not in docs:
                docs[new] = clean(doc)
    if not names:
        return ''
    rows = [f'<dt><code>{html.escape(n, quote=False)}</code></dt>\n'
            f'<dd>{shorten(docs[n]) if n in docs else "javadoc 里没有这个参数的说明。"}</dd>'
            for n in names]
    lead = ('*下面的释义是 javadoc 原文。*' if docs
            else '*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*')
    return (f'## 参数\n\n{lead}\n\n<dl class="api-list">\n'
            + '\n'.join(rows) + '\n</dl>\n')


def is_void(sig):
    return re.search(r'\bvoid\s+\w+\s*\(', sig) is not None


def returns_block(slugs, mem, kind='method'):
    """返回值章节：没有返回值的成员也保留这一节，只写一句「没有返回值。」。

    混合重载（void + 非 void）逐个签名说清楚，别让「没有返回值」盖住有返回值的那几个。
    """
    if kind == 'constructor':
        return '## 返回值\n\n没有返回值。\n'
    non_void = [s for s in slugs if not is_void(mem[s]['signature'])]
    if not non_void:
        return '## 返回值\n\n没有返回值。\n'
    if len(non_void) < len(slugs):
        bits = []
        for s in slugs:
            m = mem[s]
            types = ', '.join(PN.type_of(p) for p in PN.sig_parts(m['signature']))
            label = f"`{m['name']}({types})`"
            r = clean(m.get('returns') or '')
            if is_void(m['signature']):
                bits.append(f'{label} 没有返回值')
            elif r:
                rt = plain(m.get('returns_type') or '')
                bits.append(f'{label} 返回 `{rt}`：{shorten(r, 150)}')
            else:
                rt = plain(m.get('returns_type') or '')
                bits.append(f'{label} 返回 `{rt}`')
        return '## 返回值\n\n' + '；'.join(bits) + '。\n'
    docs = []
    for s in non_void:
        r = clean(mem[s].get('returns') or '')
        if r and r not in docs:
            docs.append(r)
    if not docs:
        # javadoc 没写 @return：只报返回类型，不补废话
        rets = []
        for s in non_void:
            rt = plain(mem[s].get('returns_type') or '')
            if rt and rt not in rets:
                rets.append(rt)
        if not rets:
            return ''
        return '## 返回值\n\n返回 ' + ' 或 '.join(f'`{r}`' for r in rets) + '。\n'
    if len(docs) == 1:
        return f'## 返回值\n\n{shorten(docs[0], 300)}\n'
    return ('## 返回值\n\n' + '\n'.join(f'- {shorten(d, 200)}' for d in docs) + '\n')


def throws_block(slugs, mem):
    rows, seen = [], set()
    for s in slugs:
        for t in mem[s].get('throws') or []:
            if t['type'] in seen:
                continue
            seen.add(t['type'])
            why = shorten(clean(t.get('doc') or ''), 70) or 'javadoc 只列了类型，没写条件'
            rows.append(f'| {why} | `{t["type"]}` |')
    if not rows:
        return ''
    return '## 异常\n\n| 情况 | 抛出的异常 |\n|---|---|\n' + '\n'.join(rows) + '\n'


def see_also(cls, simple, self_anchor, kind, fams):
    """参见：同类型的相关成员（同类优先，取名称相邻的两个）+ 回类页

    注意引用的是**成员的 slug**（`LinkedHashSet`），不是合并页的目录名（`constructors`）：
    {{Jref}} 只认 slug 和成员名，写目录名构建期会直接抛错。"""
    others = [f for f in fams if f[0] != self_anchor]
    same = [f for f in others if f[1] == kind]
    picks = (same or others)[:2]
    lines = []
    for a, k, slugs in picks:
        lines.append(f'- {{{{Jref {cls}#{slugs[0]}}}}} —— 同类的{KIND_ZH.get(k, "成员")}，放在一起看更清楚')
    lines.append(f'- [`{simple}`](../index.md) —— 这个类型的全部成员')
    return '\n'.join(lines)


def page(cls, simple, a, kind, slugs, mem, zh, fams):
    head = mem[slugs[0]]
    title = display_name(head, kind, simple)
    hint = zh.get(f'{cls}#{head["name"]}', '')
    intro = hint or structural_sentence(head, kind, slugs, mem, simple)
    body = ['---', f'title: {title}', f'compat: {cls}#{a}', 'generated: true', '---\n']
    body.append(f'# {title}\n')
    body.append(signature_block(cls, slugs, mem) + '\n')
    body.append('## 描述\n')
    if hint:
        body.append(hint + '\n')
        body.append(structural_sentence(head, kind, slugs, mem, simple) + '\n')
    else:
        body.append(intro + '\n')
    en = [clean(mem[s].get('summary_en') or '') for s in slugs]
    en = [x for x in en if x]
    if en:
        body.append('> 规范原文：' + shorten(en[0], 400) + '\n')
        for extra in en[1:3]:
            body.append(f'> 其余重载：{shorten(extra, 300)}\n')
    if kind != 'nested':
        body.append(param_block(cls, slugs, mem))
    if kind == 'field':
        body.append('## 字段值\n\n' + (f'类型 `{plain(head.get("returns_type") or "")}`。'
                                     + ('标记为 `final`，赋值后不再改变。' if head.get('final') else '')) + '\n')
    elif kind != 'nested':
        body.append(returns_block(slugs, mem, kind))
    if kind != 'nested':
        body.append(throws_block(slugs, mem))
    body.append('## 示例\n\n<!-- 示例待补 -->\n\n这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，'
                '示例等写它的时候补。\n')
    body.append('## 版本兼容性\n')
    body.append('{{Compat ' + ', '.join(f'{cls}#{s}' for s in slugs) + '}}\n')
    body.append('## 参见\n\n' + see_also(cls, simple, a, kind, fams))
    return '\n'.join(b for b in body if b)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--pkg', default='', help='只跑这个包，默认全部')
    ap.add_argument('--only', default='', help='只跑这个类（全限定名）')
    ap.add_argument('--force', action='store_true', help='重写已有的 generated 页（手写页仍不动）')
    args = ap.parse_args()

    compat = load('compat.json')
    detail = detailed_types()
    zh = zh_map()
    made = skipped = hand = 0
    for cls in sorted(compat):
        if args.pkg and cls.rsplit('.', 1)[0] != args.pkg:
            continue
        if args.only and cls != args.only:
            continue
        t = detail.get(cls)
        if not t:
            continue
        simple = t['simple']
        mem = t['members']
        fams = families(compat[cls]['members'])
        base = CONTENT.joinpath(*cls.split('.'))
        for a, kind, slugs in fams:
            path = base / a / 'index.md'
            if path.exists():
                if not args.force:
                    skipped += 1
                    continue
                if 'generated: true' not in path.read_text(encoding='utf-8'):
                    hand += 1
                    continue
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_text(page(cls, simple, a, kind, slugs, mem, zh, fams), encoding='utf-8')
            made += 1
    print(f'✅ 生成成员页 {made} 篇，跳过已存在 {skipped} 篇'
          + (f'（其中手写页 {hand} 篇不动）' if hand else ''))


if __name__ == '__main__':
    main()
