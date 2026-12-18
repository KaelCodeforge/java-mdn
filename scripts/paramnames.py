#!/usr/bin/env python3
"""参数名的可读化规则。

JDK 的 javadoc 和反射签名里，参数常是 `a`、`b`、`val`、`o` 这种单字母或缩写。
页面上直接照抄，读者得从上下文猜它是什么。这里按**参数类型**给出一个能读懂的
名字：数值一律 `value`、数组 `array`、字符串 `string`、比较器 `comparator`……
JDK 源码里常见的缩写（`op`、`len`、`nm`、`obj`、`str`、`src`/`dst` 之类）也展开
成全称，页面上不出现简写。
"""
import json
import re
from pathlib import Path

SHORT_RE = re.compile(r'^[a-z]\d?$')

# 缩写换成全称。占位符指“看类型/文档再决定”的，在 full_name 里处理
FULL = {
    'val': 'value', 'obj': 'object', 'str': 'string', 'ch': 'character',
    'args': 'arguments', 'seq': 'sequence', 'coll': 'collection',
    'comp': 'comparator', 'cmp': 'comparator',
    'cs': 'charSequence', 'csq': 'charSequence', 'csn': 'charsetName',
    'cls': 'type', 'clazz': 'type',
    'sb': 'stringBuffer', 'sbuf': 'stringBuffer', 'tb': 'stringBuilder',
    'op': 'operation', 'cmd': 'command', 'len': 'length', 'lng': 'value',
    'dst': 'destination', 'dest': 'destination',
    'dstBegin': 'destinationBegin', 'dstIndex': 'destinationIndex',
    'dstOffset': 'destinationOffset', 'dstSavings': 'daylightSavings',
    'src': 'source', 'srcBegin': 'sourceBegin', 'srcEnd': 'sourceEnd',
    'srcPos': 'sourcePosition', 'destPos': 'destinationPosition',
    'millis': 'milliseconds', 'nanos': 'nanoseconds',
    'millisSavedDuringDST': 'daylightSavings',
    'hrs': 'hours', 'min': 'minutes', 'sec': 'seconds',
    'delim': 'delimiter', 'angdeg': 'angleDegrees', 'angrad': 'angleRadians',
    'tarray': 'threadArray', 'cmdarray': 'commandArray', 'envp': 'environment',
    'dir': 'directory', 'ex': 'exception', 'fd': 'fileDescriptor',
    'cl': 'classLoader', 'eh': 'handler', 'cb': 'buffer',
    'bb': 'byteBuffer', 'lb': 'longBuffer', 'ps': 'printStream',
    'os': 'outputStream', 'inStream': 'inputStream', 'in': 'inputStream',
    'out': 'outputStream', 'err': 'errorStream', 'def': 'defaultValue',
    'msg': 'message', 'perm': 'permission', 'pkg': 'packageName',
    'pri': 'priority', 'rnd': 'random', 'lib': 'libraryName',
    'libname': 'libraryName', 'maddr': 'multicastAddress',
    'ttl': 'timeToLive', 'zdt': 'zonedDateTime', 'nbits': 'numberOfBits',
    'oldVal': 'oldValue', 'newVal': 'newValue',
    'aLocale': 'locale', 'inLocale': 'locale', 'ID': 'zoneId',
    'mostSigBits': 'mostSignificantBits', 'leastSigBits': 'leastSignificantBits',
    'numElements': 'initialCapacity', 'minCapacity': 'minimumCapacity',
    'expectedMaxSize': 'expectedMaximumSize', 'maxSize': 'maximumSize',
    'toffset': 'offset', 'ooffset': 'otherOffset', 'anObject': 'object', 'anArray': 'array',
    'props': 'properties',
    'cf': 'configuration', 'clf': 'classLoaderFunction',
    'on': 'enabled', 'up': 'increasing',
}

# 同名参数在不同场景下要翻成不同全称的
SPECIAL = {'nm', 'func', 'arg'}


def full_name(name, type_str, doc):
    d = (doc or '').lower()
    if name == 'nm':
        return 'propertyName' if 'property' in d else 'numberString'
    if name == 'func':
        return 'combiner' if 'combiner' in d else 'function'
    if name == 'arg':
        return 'argumentClass' if 'class' in (type_str or '').lower() else 'argument'
    return FULL[name]

ARRAY_RE = re.compile(r'(\[\])$|\.\.\.$')

# 泛型类型变量：K/V/E 这种本身就有约定含义，别一律叫 value
TYPE_VARS = {'K': 'key', 'V': 'value', 'E': 'element'}

PRIMITIVES = {'boolean', 'byte', 'short', 'int', 'long', 'float', 'double'}
BOXED = {'Boolean', 'Byte', 'Short', 'Integer', 'Long', 'Float', 'Double', 'Number'}

# 类型名（去掉包名和泛型之后）→ 参数名
BY_SIMPLE = {
    'char': 'character', 'Character': 'character',
    'String': 'string', 'CharSequence': 'charSequence',
    'StringBuilder': 'stringBuilder', 'StringBuffer': 'stringBuffer',
    'Object': 'object', 'Class': 'type',
    'Comparator': 'comparator',
    'Locale': 'locale',
    'Thread': 'thread', 'ThreadGroup': 'group',
    'Throwable': 'cause', 'Permission': 'permission',
    'List': 'list', 'ArrayList': 'list', 'LinkedList': 'list',
    'Set': 'set', 'HashSet': 'set', 'TreeSet': 'set', 'SortedSet': 'set',
    'Map': 'map', 'HashMap': 'map', 'TreeMap': 'map', 'SortedMap': 'map',
    'Collection': 'collection',
    'Stream': 'stream', 'IntStream': 'stream', 'LongStream': 'stream', 'DoubleStream': 'stream',
    'Optional': 'optional', 'Iterator': 'iterator', 'Iterable': 'iterable',
    'Deque': 'deque', 'Queue': 'queue', 'Enumeration': 'enumeration',
    'Collector': 'collector',
    'Appendable': 'appendable',
    'OutputStream': 'outputStream', 'PrintStream': 'printStream',
    'InputStream': 'inputStream',
    'File': 'file', 'Charset': 'charset', 'Pattern': 'pattern',
}

# 类型名后缀兜底：EnumMap -> map、PriorityQueue -> queue、DataInputStream -> 不猜
SUFFIX = (
    ('Map', 'map'), ('Set', 'set'), ('List', 'list'), ('Queue', 'queue'), ('Deque', 'deque'),
    ('Collection', 'collection'), ('Comparator', 'comparator'), ('Iterator', 'iterator'),
    ('Iterable', 'iterable'), ('Consumer', 'consumer'), ('Predicate', 'predicate'),
    ('Supplier', 'supplier'), ('Operator', 'function'), ('Function', 'function'), ('Stream', 'stream'),
    ('Builder', 'builder'), ('Buffer', 'buffer'), ('Exception', 'exception'), ('Error', 'error'),
)


def is_short(name):
    """`a`、`x` 这种单字母需要按类型/文档换掉；`key`、`index` 这些保留"""
    return SHORT_RE.match(name) is not None


def base_name(type_str):
    """按类型给一个默认名"""
    t = (type_str or '').strip()
    if ARRAY_RE.search(t):
        return 'array'
    core = re.split(r'<', t)[0].strip()
    simple = core.rsplit('.', 1)[-1]
    if simple in TYPE_VARS:
        return TYPE_VARS[simple]
    if simple in PRIMITIVES or simple in BOXED:
        return 'value'
    if simple in BY_SIMPLE:
        return BY_SIMPLE[simple]
    for tail, name in SUFFIX:
        if simple.endswith(tail):
            return name
    return 'value'


def hint_name(type_str, doc):
    """数值参数才看 javadoc 描述里的关键词——`index`/`length` 这种比 `value` 准"""
    if base_name(type_str) != 'value':
        return None
    d = (doc or '').lower()
    if not d:
        return None
    for word, name in (
        ('dividend', 'dividend'), ('divisor', 'divisor'),
        ('ordinate', 'yCoordinate'), ('abscissa', 'xCoordinate'),
        ('index', 'index'), ('length', 'length'), ('offset', 'offset'),
        ('radix', 'radix'), ('shift', 'shift'), ('count', 'count'),
        ('position', 'index'), ('exponent', 'exponent'), ('copies', 'count'),
    ):
        if re.search(rf'\b{word}\b', d):
            return name
    return None


def readable(types, docs):
    """types：参数类型列表；docs：[(名字, 描述)] 与 types 同序。

    返回等长的可读名列表：短名换成语义名；撞名时换成 `other` / `otherIndex`。
    """
    names = []
    for type_str, (name, doc) in zip(types, docs):
        if name in FULL or name in SPECIAL:
            names.append(full_name(name, type_str, doc))
        elif name == 'n':                     # JDK 里 n 基本都是「个数」（nCopies、skip）
            names.append('count')
        elif is_short(name):
            names.append(hint_name(type_str, doc) or base_name(type_str))
        else:
            names.append(name)
    return dedupe(names)


def dedupe(names):
    """同名参数加前缀：数值/对象用 `other`，其余用 `otherIndex` 这种驼峰"""
    out, used = [], set()
    for i, new in enumerate(names):
        if new in used:
            if new in ('value', 'object'):
                cand = 'other'
            else:
                cand = 'other' + new[:1].upper() + new[1:]
            if cand in used:
                cand = f'{new}{i + 1}'
            new = cand
        used.add(new)
        out.append(new)
    return out


def split_params(s):
    """按逗号切参数，别切在泛型/括号里面（Map<K, V> 不能切成两半）"""
    out, depth, cur = [], 0, ''
    for ch in s:
        if ch in '<([':
            depth += 1
        elif ch in '>)]':
            depth -= 1
        if ch == ',' and depth == 0:
            out.append(cur)
            cur = ''
        else:
            cur += ch
    return [x for x in (p.strip() for p in out + [cur]) if x]


def sig_parts(sig):
    """签名括号里的参数段列表（反射签名里只有类型，手写页面里带名字）"""
    i, j = sig.find('('), sig.rfind(')')
    if i < 0 or j < 0:
        return []
    return split_params(sig[i + 1:j])


def type_of(part):
    """`int[] a` -> `int[]`；`java.util.List<? extends E>` 原样返回"""
    p = part.strip()
    m = re.match(r'^(.*?[\w\]>])\s+([A-Za-z_$][\w$]*)$', p)
    return m.group(1).strip() if m else p


def rename_in_signature(sig, old, new):
    """把签名里的参数名换掉（只在参数括号里换，不动类型名）"""
    i = sig.find('(')
    j = sig.rfind(')')
    if i < 0 or j < 0:
        return sig
    head, body, tail = sig[:i + 1], sig[i + 1:j], sig[j:]
    return head + re.sub(rf'\b{re.escape(old)}\b', new, body) + tail


def docs_list(m):
    """成员的 (名字, 描述) 列表；`<T>` 是类型参数说明，不是输入参数，跳过"""
    return [(p['name'], p.get('doc'))
            for p in (m.get('param_docs') or [])
            if not p['name'].startswith('<')]


_SRC = None


def src_names(cls, sig):
    """JDK 源码里的真实参数名（由 scripts/param_src.py 抽好存在 data/param-names.json）"""
    global _SRC
    if _SRC is None:
        f = Path(__file__).resolve().parent.parent / 'data' / 'param-names.json'
        _SRC = json.loads(f.read_text(encoding='utf-8')) if f.exists() else {}
    return _SRC.get(f'{cls}|{sig}')


def names_for(m, cls=None):
    """按成员签名 + javadoc（缺了就用 JDK 源码）算出参数名列表（含可读化与去重）"""
    types = [type_of(x) for x in sig_parts(m.get('signature') or '')]
    docs = docs_list(m)
    if len(docs) == len(types):
        return readable(types, docs)
    raw = src_names(cls, m.get('signature') or '') if cls else None
    if raw and len(raw) == len(types):
        return readable(types, [(n, '') for n in raw])
    return dedupe([base_name(t) for t in types])


def with_param_names(sig, names):
    """反射签名里没有参数名，按 names 补上：`get(Object)` -> `get(Object key)`"""
    parts = sig_parts(sig)
    if not parts or len(parts) != len(names):
        return sig
    inner = ', '.join(f'{type_of(p)} {n}' for p, n in zip(parts, names))
    i, j = sig.find('('), sig.rfind(')')
    return sig[:i + 1] + inner + sig[j:]
