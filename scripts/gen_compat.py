#!/usr/bin/env python3
"""从 data/km-members.json + data/members-jdk12plus.json 生成 data/compat.json
（集中式版本数据，等价于 MDN 的 BCD）。

设计要点：
- 页面只写 `compat: java.lang.String#strip` 这类外键，版本信息不写进正文；
- `since` 只在**核对过**的成员上填写，其余留 null，由 scripts/flaws.py 报「待核」；
- `java8` 是硬结论（能否在 JDK 8 编译），必须有；
- `slug` 就是站点上的 URL 片段，同名重载用参数类型区分。
"""
import json
import re

SRC = 'data/km-members.json'
SRC_NEW = 'data/members-jdk12plus.json'
LANG = 'data/lang-types.json'
OUT = 'data/compat.json'

# 已核实的起始版本（javadoc 的 Since: 语义），没把握的一律留空
SINCE = {
    'CASE_INSENSITIVE_ORDER': '1.2',
    'String': '1.0',
    'String-String': '1.0',
    'String-char': '1.0',
    'String-char-int-int': '1.0',
    'String-int-int-int': '1.5',
    'String-StringBuffer': '1.4',
    'String-StringBuilder': '1.6',
    'equals': '1.0',
    'equalsIgnoreCase': '1.0',
    'hashCode': '1.0',
    'toString': '1.0',
    'length': '1.0',
    'isEmpty': '1.6',
    'charAt': '1.0',
    'compareTo': '1.0',
    'compareToIgnoreCase': '1.2',
    'concat': '1.0',
    'contains': '1.5',
    'contentEquals': '1.5',
    'endsWith': '1.0',
    'startsWith': '1.0',
    'indexOf-int': '1.0',
    'indexOf-int-int': '1.0',
    'indexOf-String': '1.4',
    'indexOf-String-int': '1.4',
    'lastIndexOf-int': '1.0',
    'lastIndexOf-int-int': '1.0',
    'lastIndexOf-String': '1.4',
    'lastIndexOf-String-int': '1.4',
    'intern': '1.0',
    'matches': '1.4',
    'replaceAll': '1.4',
    'replaceFirst': '1.4',
    'split': '1.4',
    'substring': '1.0',
    'subSequence': '1.4',
    'toCharArray': '1.0',
    'toLowerCase': '1.0',
    'toUpperCase': '1.0',
    'trim': '1.0',
    'format': '1.5',
    'valueOf': '1.0',
    'copyValueOf': '1.0',
    'getChars': '1.0',
    'getBytes': '1.1',
    'getBytes-Charset': '1.6',
    'getBytes-String': '1.1',
    'getBytes-int-int-byte-int': '1.0',
    'codePointAt': '1.5',
    'codePointBefore': '1.5',
    'codePointCount': '1.5',
    'offsetByCodePoints': '1.5',
    'regionMatches': '1.0',
    'replace-char-char': '1.0',
    'replace-CharSequence-CharSequence': '1.5',
    'join': '1.8',
    'chars': '1.8',
    'codePoints': '1.8',
    'strip': '11', 'stripLeading': '11', 'stripTrailing': '11',
    'isBlank': '11', 'lines': '11', 'repeat': '11',
}

# 能否在 JDK 8 上编译。默认按 since 推导：1.x 可以，11 及以后不行。
# 表里只列例外（例如声明的 since 晚于 JDK 8，但仍能通过接口/超类在 8 上用）。
JAVA8_OVERRIDE = {}


def derive_java8(since):
    if since is None:
        return True   # since 待核的先按能用处理，flaws.py 会报出来
    return since.startswith('1.') and float(since) <= 1.8



# 合并页：多个成员共用一个页面（构造器就是同一个语法 new String(...) 的重载）
CONSTRUCTORS = [
    'String', 'String-String', 'String-StringBuffer', 'String-StringBuilder',
    'String-byte', 'String-byte-Charset', 'String-byte-String', 'String-byte-int',
    'String-byte-int-int', 'String-byte-int-int-Charset', 'String-byte-int-int-String',
    'String-byte-int-int-int', 'String-char', 'String-char-int-int', 'String-int-int-int',
]
PAGE = {s: ('constructors', 'String 构造器') for s in CONSTRUCTORS}
CONSTRUCTORS_SUMMARY = '从字节数组、字符数组或已有字符串 / 缓冲区构造字符串，共 15 个重载'


# 已核实为 @Deprecated 的成员（hibyte 构造器、旧版 getBytes）
DEPRECATED = {'String-byte-int', 'String-byte-int-int-int', 'getBytes-int-int-byte-int'}


def types_of(params):
    """'byte[] bytes, int offset, Charset charset' -> ['byte', 'int', 'Charset']"""
    out = []
    for p in [x.strip() for x in params.split(',') if x.strip()]:
        p = p.replace('[]', '')
        parts = p.split()
        out.append(parts[0] if len(parts) > 1 else parts[0])
    return out


def build_slugs(sigs):
    names = {}
    for s in sigs:
        n = s.partition('(')[0]
        names[n] = names.get(n, 0) + 1
    used, slugs = set(), {}
    for s in sigs:
        name = s.partition('(')[0]
        params = s.partition('(')[2].rstrip(')')
        if names[name] == 1:
            slug = name
        else:
            slug = '-'.join([name] + types_of(params)) if params else name
        slug = re.sub(r'[^A-Za-z0-9_\-]', '', slug.replace('[]', ''))
        base, i = slug, 2
        while slug in used:
            slug = '%s-%d' % (base, i)
            i += 1
        used.add(slug)
        slugs[s] = slug
    return slugs


def main():
    members = json.load(open(SRC, encoding='utf-8'))
    members += json.load(open(SRC_NEW, encoding='utf-8'))
    sigs = [m['title'] for m in members]
    slugs = build_slugs(sigs)
    table = {}
    for m in members:
        sig = m['title']
        slug = slugs[sig]
        name = sig.partition('(')[0]
        params = sig.partition('(')[2].rstrip(')')
        kind = m.get('kind') or (
            'field' if re.fullmatch(r'[A-Z][A-Z0-9_]*', sig.partition('(')[0])
            else 'constructor' if sig.partition('(')[0] == 'String' and '(' in sig
            else 'method')
        since = m.get('since') or SINCE.get(slug) or SINCE.get(name)
        java8 = m.get('java8', JAVA8_OVERRIDE.get(slug, derive_java8(since)))
        table[slug] = {
            'title': sig,
            'name': name,
            'slug': slug,
            'kind': kind,
            'params': params,
            'since': since,
            'java8': java8,
            'deprecated': '已废弃' in sig or slug in DEPRECATED,
            'summary': m['summary'],
        }
        if slug in PAGE:
            table[slug]['page'], table[slug]['pageTitle'] = PAGE[slug]
            table[slug]['pageSummary'] = CONSTRUCTORS_SUMMARY

    # 同名重载合并：一页一个方法名，标题就是 String.xxx()
    counts = {}
    for v in table.values():
        if v['kind'] == 'method':
            counts[v['name']] = counts.get(v['name'], 0) + 1
    for v in table.values():
        if v['kind'] == 'method' and counts[v['name']] > 1:
            v['page'] = v['name']
            v['pageTitle'] = '%s()' % v['name']

    # 合并页的摘要：取参数最少的那个重载，给成员列表用
    groups = {}
    for v in table.values():
        if v.get('page') and v['kind'] == 'method':
            groups.setdefault(v['page'], []).append(v)
    for vs in groups.values():
        primary = sorted(vs, key=lambda v: (
            len([p for p in v['params'].split(',') if p.strip()]), len(v['title'])))[0]
        for v in vs:
            v['pageSummary'] = primary['summary']

    out = {'java.lang.String': {
        'title': 'String', 'kind': 'class', 'since': '1.0', 'java8': True, 'members': table}}

    # java.lang 其余类型：结构来自 data/lang-types.json（JDK 反射 + javadoc @since），
    # 成员的中文说明与逐成员版本还没核对，先留空，由页面显示「待写 / ?」
    added = 0
    for name, t in json.load(open(LANG, encoding='utf-8')).items():
        if name in out:
            continue            # String 用人工词条，含 96 个成员的摘要
        # 反射签名里的内部类用 $ 连接（StackWalker$Option），展示时换成 javadoc 的写法 .
        titles = [m['name'].replace('$', '.') + ('(%s)' % m['params'].replace('$', '.') if m.get('params') else '') for m in t['members']]
        slots = build_slugs(titles)
        members = {}
        for m, title in zip(t['members'], titles):
            slug = slots[title]
            members[slug] = {
                'title': title,
                'name': m['name'].replace('$', '.'),
                'slug': slug,
                'kind': m['kind'],
                'params': m.get('params', '').replace('$', '.'),
                # 后续版本才出现的类型，成员的起始版本就是类型本身的（反射拿不到 @since）
                'since': t['java8'] and None or t['since'],
                'java8': t['java8'],
                'deprecated': bool(m.get('deprecated')),
                'summary': '',
            }
        out[name] = {'title': t['simple'], 'kind': t['kind'], 'since': t['since'],
                     'java8': t['java8'], 'members': members}
        added += 1
    json.dump(out, open(OUT, 'w', encoding='utf-8'), ensure_ascii=False, indent=2, sort_keys=True)
    total = sum(len(k['members']) for k in out.values())
    print('类: %d | 成员: %d（String 人工词条 %d + 自动生成 %d）'
          % (len(out), total, len(table), total - len(table)))
    miss = sorted(v['slug'] for v in table.values() if not v['since'])
    print('members: %d | since 待核: %d' % (len(table), len(miss)))
    if miss:
        print('待核:', ', '.join(miss))


if __name__ == '__main__':
    main()
