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
from pathlib import Path

SRC = 'data/km-members.json'
SRC_NEW = 'data/members-jdk12plus.json'
SRC_OBJECT = 'data/object-members.json'
SRC_INTEGER = 'data/integer-members.json'
SRC_COMPARABLE = 'data/comparable-members.json'
LANG = 'data/lang-types.json'
PKG = 'data'          # data/*-members.json（scripts/gen_pkg.py 产出）
ZH = 'data'           # data/*-zh.json（成员中文说明，key: 全限定类名#方法名）
OUT = 'data/compat.json'


def short_params(s: str) -> str:
    """显示名里的类型去掉包名：java.util.Comparator<? super T> -> Comparator<? super T>"""
    return re.sub(r'\b(?:java|javax)\.(?:\w+\.)*', '', s)


def load_zh():
    """所有 data/*-zh.json 合起来：'java.util.Arrays#sort' -> '排序，基本类型用双轴快排…'。
    类级的 key 就是全限定类名，是页面标题下的一句概述。"""
    out = {}
    for p in sorted(Path(ZH).glob('*-zh.json')):
        out.update(json.load(open(p, encoding='utf-8')))
    return out


def detailed_types():
    """data/*-members.json：JDK 8 反射结构 + src.zip javadoc 事实，全部核过，没有待填的空。
    人工词条那几个文件顶层是「成员列表」，形状不同，这里只认 gen_pkg.py 的 {类名: 类} 形状。"""
    out = {}
    for p in sorted(Path(PKG).glob('*-members.json')):
        data = json.load(open(p, encoding='utf-8'))
        if not isinstance(data, dict):
            continue            # 人工词条文件是成员列表
        for fqcn, t in data.items():
            if isinstance(t, dict) and isinstance(t.get('members'), dict):
                out.setdefault(fqcn, t)
    return out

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
    # 版本号可能是 1.0.2 这种三段式，只比 主.次
    parts = since.split('.')
    version = float('%s.%s' % (parts[0], parts[1] if len(parts) > 1 else '0'))
    return since.startswith('1.') and version <= 1.8



# 合并页：多个成员共用一个页面（构造器就是同一个语法 new String(...) 的重载）
CONSTRUCTORS = [
    'String', 'String-String', 'String-StringBuffer', 'String-StringBuilder',
    'String-byte', 'String-byte-Charset', 'String-byte-String', 'String-byte-int',
    'String-byte-int-int', 'String-byte-int-int-Charset', 'String-byte-int-int-String',
    'String-byte-int-int-int', 'String-char', 'String-char-int-int', 'String-int-int-int',
]
PAGE = {s: ('constructors', 'String 构造器') for s in CONSTRUCTORS}
CONSTRUCTORS_SUMMARY = '从字节数组、字符数组或已有字符串 / 缓冲区构造字符串，共 15 个重载'

# 合并页的 pageSummary 默认取参数最少、标题最短的重载，个别实际含义是整组重载的
# 页面需要显式给出组级摘要，避免只剩某一个重载的说法。
PAGE_SUMMARY = {
    ('java.lang.String', 'valueOf'):
        '返回基本类型、任意对象或字符数组的字符串表示形式（共 9 个重载）',
}


# 已核实为 @Deprecated 的成员（hibyte 构造器、旧版 getBytes）
DEPRECATED = {'String-byte-int', 'String-byte-int-int-int', 'getBytes-int-int-byte-int'}

# 在后续 JDK 中已被删除的 API（JDK 24 反射核对）：
# 页面仍保留 Java 8 的语法与示例，但菜单和版本标记要提示“已删除”。
REMOVED_CLASSES = {'java.lang.Compiler'}
REMOVED = {
    ('java.lang.Runtime', 'getLocalizedInputStream'),
    ('java.lang.Runtime', 'getLocalizedOutputStream'),
    ('java.lang.Runtime', 'runFinalizersOnExit'),
    ('java.lang.Runtime', 'traceInstructions'),
    ('java.lang.Runtime', 'traceMethodCalls'),
    ('java.lang.SecurityManager', 'checkAwtEventQueueAccess'),
    ('java.lang.SecurityManager', 'checkMemberAccess'),
    ('java.lang.SecurityManager', 'checkSystemClipboardAccess'),
    ('java.lang.SecurityManager', 'checkTopLevelWindow'),
    ('java.lang.SecurityManager', 'getInCheck'),
    ('java.lang.System', 'runFinalizersOnExit'),
    ('java.lang.Thread', 'countStackFrames'),
    ('java.lang.Thread', 'destroy'),
    ('java.lang.Thread', 'resume'),
    ('java.lang.Thread', 'stop-Throwable'),
    ('java.lang.Thread', 'suspend'),
    ('java.lang.ThreadGroup', 'allowThreadSuspension'),
    ('java.lang.ThreadGroup', 'resume'),
    ('java.lang.ThreadGroup', 'stop'),
    ('java.lang.ThreadGroup', 'suspend'),
}

# 类级 @Deprecated（JDK 24 反射核对；类本身还在，但已不建议使用）
DEPRECATED_CLASSES = {
    'java.lang.SecurityManager',
    'java.lang.ThreadDeath',
    'java.util.Observable',
    'java.util.Observer',
}

# 后续 JDK 才标 @Deprecated、但 JDK 8 源码里还没有的成员（JDK 24 反射核对）
DEPRECATED_LATER = {
    ('java.lang.Class', 'newInstance'),
    ('java.lang.Package', 'getPackage'),
    ('java.lang.Runtime', 'exec-String'),
    ('java.lang.Runtime', 'exec-String-2'),
    ('java.lang.Runtime', 'exec-String-String'),
    ('java.lang.Runtime', 'exec-String-String-2'),
    ('java.lang.Runtime', 'exec-String-String-File'),
    ('java.lang.Runtime', 'exec-String-String-File-2'),
    ('java.lang.Runtime', 'runFinalization'),
    ('java.lang.System', 'getSecurityManager'),
    ('java.lang.System', 'runFinalization'),
    ('java.lang.System', 'setSecurityManager'),
    ('java.lang.Thread', 'checkAccess'),
    ('java.lang.Thread', 'getId'),
    ('java.lang.ThreadGroup', 'checkAccess'),
    ('java.lang.ThreadGroup', 'destroy'),
    ('java.lang.ThreadGroup', 'isDaemon'),
    ('java.lang.ThreadGroup', 'isDestroyed'),
    ('java.lang.ThreadGroup', 'setDaemon'),
}


def types_of(params):
    """'byte[] bytes, int offset, Charset charset' -> ['byte', 'int', 'Charset']"""
    out = []
    for p in [x.strip() for x in params.split(',') if x.strip()]:
        p = p.replace('[]', '')
        parts = p.split()
        out.append(parts[0] if len(parts) > 1 else parts[0])
    return out


def param_types(params):
    """参数类型签名，保留数组维度：'char[] data, int offset' -> ('char[]', 'int')。
    用来跨人工词条与反射清单匹配重载，避免 char 与 char[] 因 slug 相同而错配。"""
    out = []
    for p in [x.strip() for x in params.split(',') if x.strip()]:
        parts = p.rsplit(' ', 1)
        t = parts[0] if len(parts) == 2 and parts[1].isidentifier() else p
        t = short_params(t).replace('...', '[]')
        out.append(re.sub(r'\s+', '', t))
    return tuple(out)


# 人工词条把多个基本类型重载合成一行时，拆成逐重载条目并补各自的摘要
GROUPED_PRIMITIVE_VALUE_OF = {
    'boolean': '返回 boolean 参数的字符串表示形式，等价于 Boolean.toString(boolean)',
    'char': '返回 char 参数的字符串表示形式，即长度为 1 的字符串，等价于 Character.toString(char)',
    'int': '返回 int 参数的字符串表示形式，等价于 Integer.toString(int)',
    'long': '返回 long 参数的字符串表示形式，等价于 Long.toString(long)',
    'float': '返回 float 参数的字符串表示形式，等价于 Float.toString(float)',
    'double': '返回 double 参数的字符串表示形式，等价于 Double.toString(double)',
}


def expand_grouped(members):
    """把 title 形如 `valueOf(boolean / char / int / long)` 的合并词条拆成单个重载。"""
    out = []
    for m in members:
        sig = m.get('title') or m.get('sig', '')
        name, sep, rest = sig.partition('(')
        params = rest.rstrip(')') if sep else ''
        if ' / ' in params:
            for t in [x.strip() for x in params.split('/') if x.strip()]:
                item = dict(m)
                item['title'] = '%s(%s)' % (name, t)
                item['summary'] = GROUPED_PRIMITIVE_VALUE_OF.get(
                    t, m.get('summary', ''))
                out.append(item)
        else:
            out.append(m)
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


def build_table(members, simple):
    """人工词条 -> 该类在 compat.json 里的 members 表（包含重载合并）"""
    members = expand_grouped(members)
    sigs = [m['title'] for m in members]
    slugs = build_slugs(sigs)
    table = {}
    for m in members:
        sig = m['title']
        slug = slugs[sig]
        name = sig.partition('(')[0]
        params = sig.partition('(')[2].rstrip(')')
        kind = m.get('kind') or (
            'field' if re.fullmatch(r'[A-Z][A-Z0-9_]*', name)
            else 'constructor' if name == simple and '(' in sig
            else 'method'
        )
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
            'deprecated': bool(m.get('deprecated')) or '已废弃' in sig or slug in DEPRECATED,
            'summary': m['summary'],
        }
        if m.get('protected'):
            table[slug]['protected'] = True
        if slug in PAGE:
            table[slug]['page'], table[slug]['pageTitle'] = PAGE[slug]
            table[slug]['pageSummary'] = CONSTRUCTORS_SUMMARY

    return merge_overloads(table, simple)


def merge_overloads(table, simple):
    """同名重载合并：一个方法名 / 一组构造器只占一条（page/pageTitle），页面内再按重载拆小节。

    人工词条与反射生成的成员走同一套规则，
    这样骨架页的 `toString` / `toString-int` 不再各占一个锚点。
    """
    counts = {}
    for v in table.values():
        if v['kind'] in ('method', 'constructor'):
            counts[(v['kind'], v['name'])] = counts.get((v['kind'], v['name']), 0) + 1
    for v in table.values():
        if v['kind'] not in ('method', 'constructor'):
            continue
        if counts[(v['kind'], v['name'])] <= 1:
            continue
        if v['kind'] == 'constructor':
            v['page'], v['pageTitle'] = 'constructors', '%s 构造器' % simple
        else:
            v['page'], v['pageTitle'] = v['name'], '%s()' % v['name']

    # 合并页的摘要：取参数最少的那个重载，给成员列表用
    groups = {}
    for v in table.values():
        if v.get('page'):
            groups.setdefault(v['page'], []).append(v)
    for vs in groups.values():
        primary = sorted(vs, key=lambda v: (
            len([p for p in v['params'].split(',') if p.strip()]), len(v['title'])))[0]
        for v in vs:
            v['pageSummary'] = primary['summary']

    return table


def main():
    # 有人工词条的类：成员摘要、逐成员版本都核对过
    string_members = json.load(open(SRC, encoding='utf-8'))
    string_members += json.load(open(SRC_NEW, encoding='utf-8'))
    table = build_table(string_members, 'String')
    tables = {'java.lang.String': table}
    out = {'java.lang.String': {
        'title': 'String', 'kind': 'class', 'since': '1.0', 'java8': True, 'members': table}}

    object_table = build_table(json.load(open(SRC_OBJECT, encoding='utf-8')), 'Object')
    tables['java.lang.Object'] = object_table
    out['java.lang.Object'] = {
        'title': 'Object', 'kind': 'class', 'since': '1.0', 'java8': True, 'members': object_table}

    integer_table = build_table(json.load(open(SRC_INTEGER, encoding='utf-8')), 'Integer')
    tables['java.lang.Integer'] = integer_table
    out['java.lang.Integer'] = {
        'title': 'Integer', 'kind': 'class', 'since': '1.0', 'java8': True, 'members': integer_table}

    comparable_table = build_table(json.load(open(SRC_COMPARABLE, encoding='utf-8')), 'Comparable')
    tables['java.lang.Comparable'] = comparable_table
    out['java.lang.Comparable'] = {
        'title': 'Comparable', 'kind': 'interface', 'since': '1.2', 'java8': True, 'members': comparable_table}

    # gen_pkg.py 产出的包（java.util / java.util.function / java.util.stream…）：
    # 成员清单与 javadoc 来自 JDK 8 反射 + src.zip，版本、参数、返回值都是核过的，不留空。
    # 成员中文说明在 data/<包>-zh.json，还没写到的先留空，由页面显示「待写」。
    zh = load_zh()
    detail = detailed_types()

    # 人工词条文件可能把多个重载合成一行（例如 String 的
    # `valueOf(boolean / char / int / long / float / double)`），而反射清单里是逐个重载。
    # 用反射清单补齐缺的成员，已有 slug 一律保留人工词条的版本与摘要。
    for fqcn, table in tables.items():
        t = detail.get(fqcn)
        if not t:
            continue
        # 按（方法名 + 参数类型）匹配，而不是按 slug：char 与 char[] 的 slug 可能因
        # 历史命名互换，按 slug 会把同一签名重复加入。
        existing = {(v['name'], param_types(v['params'])) for v in table.values()}
        # 人工词条里只有一个重载时，title 可能省略参数列表（如 `charAt`），
        # 反射清单同名也只有一个重载时视为同一成员。
        bare = {v['name'] for v in table.values() if not v['params']}
        counts = {}
        for m in t['members'].values():
            counts[m['name']] = counts.get(m['name'], 0) + 1
        added = []
        for slug, m in t['members'].items():
            key = (m['name'], param_types(m['params']))
            if key in existing or (m['name'] in bare and counts[m['name']] == 1):
                continue
            cands = {v.get('summary', '') for v in table.values()
                     if v['name'] == m['name'] and v.get('summary')}
            summary = cands.pop() if len(cands) == 1 else ''
            target = slug
            i = 2
            while target in table:
                target = '%s-%d' % (slug, i)
                i += 1
            entry = {
                'title': m['name'] + ('(%s)' % short_params(m['params']) if m['params'] else ''),
                'name': m['name'],
                'slug': target,
                'kind': m['kind'],
                'params': m['params'],
                'since': m['since'],
                'java8': derive_java8(m['since']),
                'deprecated': bool(m.get('deprecated')),
                'static': bool(m.get('static')),
                'summary': summary,
            }
            for flag in ('protected', 'abstract', 'final', 'varargs', 'declaration'):
                if m.get(flag):
                    entry[flag] = m[flag]
            table[target] = entry
            existing.add(key)
            added.append(target)
        if added:
            merge_overloads(table, t['simple'])

    for fqcn, table in tables.items():
        for v in table.values():
            override = PAGE_SUMMARY.get((fqcn, v.get('page')))
            if override:
                v['pageSummary'] = override

    for fqcn, t in detail.items():
        if fqcn in out:
            continue            # 人工词条（String / Object / Integer / Comparable）优先
        members = {}
        for slug, m in t['members'].items():
            members[slug] = {
                'title': m['name'] + ('(%s)' % short_params(m['params']) if m['params'] else ''),
                'name': m['name'],
                'slug': slug,
                'kind': m['kind'],
                'params': m['params'],
                'since': m['since'],
                'java8': derive_java8(m['since']),
                'deprecated': bool(m.get('deprecated')),
                'static': bool(m.get('static')),
                'summary': zh.get('%s#%s' % (fqcn, m['name']), ''),
            }
            if m.get('protected'):
                members[slug]['protected'] = True
            if m.get('abstract'):
                members[slug]['abstract'] = True
            if m.get('final'):
                members[slug]['final'] = True
            if m.get('varargs'):
                members[slug]['varargs'] = True
            if m.get('declaration'):
                members[slug]['declaration'] = m['declaration']
        merge_overloads(members, t['simple'])
        out[fqcn] = {'title': t['simple'], 'kind': t['kind'], 'since': t['since'],
                     'java8': derive_java8(t['since']), 'members': members,
                     'summary': zh.get(fqcn, '')}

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
                'static': bool(m.get('static')),
                'summary': '',
            }
            if m.get('protected'):
                members[slug]['protected'] = True
            if m.get('abstract'):
                members[slug]['abstract'] = True
            if m.get('final'):
                members[slug]['final'] = True
            if m.get('varargs'):
                members[slug]['varargs'] = True
            if m.get('declaration'):
                members[slug]['declaration'] = m['declaration']
        merge_overloads(members, t['simple'])
        out[name] = {'title': t['simple'], 'kind': t['kind'], 'since': t['since'],
                     'java8': t['java8'], 'members': members}
        added += 1

    # 人工词条（String / Object / Integer / Comparable）没有 static 字段，按反射清单回填：
    # 一个名字下的重载全静态才算静态，避免把重载混着的情况标错
    lang = json.load(open(LANG, encoding='utf-8'))
    for cls, table in tables.items():
        refl = {}
        for m in lang.get(cls, {}).get('members', []):
            refl.setdefault(m['name'], []).append(bool(m.get('static')))
        for v in table.values():
            flags = refl.get(v['name'])
            if flags and all(flags):
                v['static'] = True

    # 类级 / 成员级的删除与过时状态：只给真正命中的条目加字段，保持 compat.json 紧凑
    for fqcn, t in out.items():
        if fqcn in REMOVED_CLASSES:
            t['removed'] = True
        if fqcn in DEPRECATED_CLASSES:
            t['deprecated'] = True
        for slug, m in t['members'].items():
            if (fqcn, slug) in REMOVED:
                m['removed'] = True
            if (fqcn, slug) in DEPRECATED_LATER:
                m['deprecated'] = True

    json.dump(out, open(OUT, 'w', encoding='utf-8'), ensure_ascii=False, indent=2, sort_keys=True)
    total = sum(len(k['members']) for k in out.values())
    manual = sum(len(t) for t in tables.values())
    print('类: %d | 成员: %d（人工词条 %d + 自动生成 %d）'
          % (len(out), total, manual, total - manual))
    miss = sorted('%s#%s' % (cls.split('.')[-1], v['slug'])
                  for cls, t in tables.items() for v in t.values() if not v['since'])
    print('人工词条: %d | since 待核: %d' % (manual, len(miss)))
    if miss:
        print('待核:', ', '.join(miss))


if __name__ == '__main__':
    main()
