#!/usr/bin/env python3
"""从 JDK 源码注释里抽「事实」，给 gen_pkg / draft_members 这些脚本复用。

这里只负责**能从 JDK 确证的东西**：成员清单（反射）、正文首句、@param / @return / @throws / @since。
中文说明一律不在这里生成——那是写页的人的事，脚本不编话。

数据来源两条，都可复核：
1. 结构：scripts/java/DumpLang.java 用真实 JDK 反射；
2. 文档标签：JDK 自带 src.zip 里对应 .java 的 javadoc 注释。
"""
import json
import re
import subprocess
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent.parent
JDK8_HOME = Path('/Library/Java/JavaVirtualMachines/jdk1.8.0_201.jdk/Contents/Home')
WORK = ROOT / 'build' / 'dumplang'

DOC_RE = re.compile(r'/\*\*(?:[^*]|\*(?!/))*\*/')
SIG_RE = re.compile(r'(\w+)\s*\(([^)]*)\)\s*(?:throws [\w,\s.$]+)?\s*(?:\{|;)', re.S)


def src_zip(home=JDK8_HOME):
    for p in (Path(home) / 'src.zip', Path(home) / 'lib' / 'src.zip'):
        if p.exists():
            return p
    raise SystemExit(f'{home} 里没有 src.zip')


def source_of(fqcn, home=JDK8_HOME):
    """java.util.Objects -> 这个类型的源码文本"""
    rel = fqcn.replace('.', '/') + '.java'
    with zipfile.ZipFile(src_zip(home)) as z:
        # JDK 8 的 src.zip 是顶层目录；JDK 9+ 多了模块前缀 java.base/
        for key in (rel, 'java.base/' + rel):
            try:
                return z.read(key).decode('utf-8', 'replace')
            except KeyError:
                continue
        return ''


def strip_tags(doc):
    """去掉 /** */ 与每行行首的 *，留下正文与标签"""
    body = doc[3:-2]
    lines = [re.sub(r'^\s*\*\s?', '', ln).rstrip() for ln in body.split('\n')]
    return '\n'.join(lines).strip()


def split_tags(text):
    """把正文与块标签分开：@param / @return / @throws / @since / @see"""
    main, tags = [], []
    for line in text.split('\n'):
        if re.match(r'^@\w+', line.strip()):
            tags.append(line.strip())
        elif tags:
            tags[-1] += ' ' + line.strip()
        else:
            main.append(line)
    return '\n'.join(main).strip(), tags


def param_brief(sig_params):
    """`int[] a, int fromIndex` -> ['int[]', 'int']（去掉变量名；泛型里的逗号不切）"""
    parts, depth, cur = [], 0, ''
    for ch in sig_params:
        if ch == '<':
            depth += 1
        elif ch == '>':
            depth -= 1
        if ch == ',' and depth == 0:
            parts.append(cur)
            cur = ''
        else:
            cur += ch
    if cur.strip():
        parts.append(cur)
    out = []
    for p in parts:
        p = re.sub(r'@\w+(\([^)]*\))?', '', p).strip()
        p = re.sub(r'\bfinal\b', '', p).strip()
        # JDK 早期源码有 `Thread list[]` 这种 C 风格数组声明
        c_arr = re.match(r'^(.*?[\w\]>])\s+([A-Za-z_$][\w$]*)\s*((?:\[\])+)$', p)
        if c_arr:
            p = c_arr.group(1) + c_arr.group(3)
        p = re.sub(r'\s+\w+$', '', p).strip()
        p = re.sub(r'\s*\.\.\.\s*', '[]', p)
        out.append(p)
    return out


def _erase_generics(t):
    """去掉所有泛型参数，包括嵌套的（Function<? super T, Optional<U>> -> Function）。"""
    while '<' in t:
        nxt = re.sub(r'<[^<>]*>', '', t)
        if nxt == t:
            break
        t = nxt
    return t


def type_key(t):
    """类型比对用的键：去包名、去泛型、保数组维度，类型变量统一成 T"""
    t = _erase_generics(t).replace(' ', '')
    dims = ''
    while t.endswith('[]'):
        dims += '[]'
        t = t[:-2]
    t = t.replace('$', '.').split('.')[-1]
    if len(t) == 1 and t.isupper():
        t = 'T'
    return t + dims


def _legacy_type_key(t):
    """历史 slug 用的类型键（不改动已发布页面 URL）。"""
    t = re.sub(r'<[^<>]*>', '', t).replace(' ', '')
    dims = ''
    while t.endswith('[]'):
        dims += '[]'
        t = t[:-2]
    t = t.split('.')[-1]
    if len(t) == 1 and t.isupper():
        t = 'T'
    return t + dims


def reflect_key(params):
    if not params or not params.strip():
        return []
    # 必须按括号深度切分：Function<? super K, ? extends V> 里的逗号不是参数分隔符
    return [type_key(p) for p in param_brief(params)]


def _strip_comments(s):
    """去掉普通 /* */ 与 // 注释（javadoc 已经单独切出来了）。"""
    s = re.sub(r'/\*.*?\*/', ' ', s, flags=re.S)
    return re.sub(r'//[^\n]*', ' ', s)


def _is_class_doc(text, m):
    """这段文档注释是不是顶层类注释：只有文件里第一条 javadoc，且紧跟类型声明。"""
    first = DOC_RE.search(text)
    if not first or first.start() != m.start():
        return False
    nxt = text.find('/**', m.end())
    tail = _strip_comments(text[m.end():min(nxt if nxt != -1 else len(text), m.end() + 800)])
    head = re.split(r'[;={}(]', tail, 1)[0]
    return re.search(r'(?:^|\s)(?:@interface|class|interface|enum)\s+\w+', head) is not None


def _after_doc(text, m, limit):
    """注释结束到下一个 javadoc 注释（或 limit 字符）之间的源码。"""
    nxt = text.find('/**', m.end())
    end = m.end() + limit
    if nxt != -1 and nxt < end:
        end = nxt
    return text[m.end():end]


def slug_key(params):
    """URL slug 用的参数类型键：沿用历史分隔方式，保证已发布页面地址不变。"""
    if not params or not params.strip():
        return []
    return [_legacy_type_key(p) for p in params.split(',')]


def docs_from_source(text):
    """[(方法名, [参数类型键], 文档注释)]：源码里每个带 javadoc 的方法（不含类注释）"""
    out = []
    for m in DOC_RE.finditer(text):
        if _is_class_doc(text, m):
            continue
        tail = _strip_comments(_after_doc(text, m, 800))
        sig = SIG_RE.search(tail)
        if not sig:
            continue
        name, params = sig.group(1), sig.group(2)
        if name in ('if', 'for', 'while', 'switch'):
            continue
        out.append((name, [type_key(p) for p in param_brief(params)], strip_tags(m.group(0))))
    return out


def class_doc(text):
    """类级文档注释（源码里第一个 /** */）"""
    m = DOC_RE.search(text)
    return m.group(0) if m else ''


def _vkey(v):
    """版本号可比较的键：1.2 -> (1, 2)，9 -> (9, 0)"""
    parts = [int(x) for x in re.findall(r'\d+', v or '')] or [0]
    return (parts[0], parts[1] if len(parts) > 1 else 0)


def later(a, b):
    if not a:
        return b
    if not b:
        return a
    return a if _vkey(a) >= _vkey(b) else b


def method_since(fqcn, name, params='', home=JDK8_HOME):
    """某个类型里同名方法的 @since。重写的方法 javadoc 通常不重复写 @since，
    真正的引入版本在父类 / 接口那边（ArrayList.forEach 的就在 Iterable 上）。
    同名重载按参数个数区分（Map 有两个 remove，一个 1.2 一个 1.8）。找不到返回 None。"""
    text = source_of(fqcn, home)
    if not text:
        return None
    want = reflect_key(params)
    cands = [(k, body) for n, k, body in docs_from_source(text) if n == name]
    pick = [b for k, b in cands if k == want] or [b for k, b in cands if len(k) == len(want)]
    for body in pick:
        m = re.search(r'@since\s+(?:JDK\s*)?(\d+(?:\.\d+)?)', body)
        if m:
            return m.group(1)
    return None


def since_of(text, default=None):
    """类级 @since，没有就退到第一个带 @since 的成员，再没有就给 default"""
    doc = class_doc(text)
    if doc:
        tags = re.findall(r'@since\s+(?:JDK\s*)?(\d+(?:\.\d+)?)', doc)
        if tags:
            return tags[-1]
    for _name, _key, body in docs_from_source(text):
        tags = re.findall(r'@since\s+(?:JDK\s*)?(\d+(?:\.\d+)?)', body)
        if tags:
            return tags[-1]
    return default


def plain(text):
    """去掉 javadoc 的行内标签，留下能读的纯文本（{@link X} -> X、{@code X} -> X）"""
    def link(m):
        body = m.group(1).strip()
        return body.split()[-1] if ' ' in body else body
    t = re.sub(r'\{@(?:link|linkplain)\s+([^}]*)\}', link, text)
    t = re.sub(r'\{@code\s+([^}]*)\}', r'\1', t)
    t = re.sub(r'\{@(?:inheritDoc|docRoot|literal|value)\}', '', t)
    t = re.sub(r'&[a-zA-Z]+;|&#\d+;', ' ', t)
    return ' '.join(t.split())


def summary_en(body):
    """正文首段压成一行（英文原文，写页时当参考）"""
    main, _tags = split_tags(body)
    return plain(main)


def slugs(titles):
    """一族一页的 slug 规则：唯一的名字就是 name，同名重载用 name-参数类型 区分。
    titles 是 [(name, params)]，返回同序的 slug 列表。"""
    counts = {}
    for name, _params in titles:
        counts[name] = counts.get(name, 0) + 1
    used, out = set(), []
    for name, params in titles:
        if counts[name] == 1:
            slug = name
        else:
            keys = [k.replace('[]', '') for k in slug_key(params)]
            slug = '-'.join([name] + keys) if keys else name
        slug = re.sub(r'[^A-Za-z0-9_\-]', '', slug)
        base, i = slug, 2
        while slug in used:
            slug = '%s-%d' % (base, i)
            i += 1
        used.add(slug)
        out.append(slug)
    return out


def dump_types(names, home=JDK8_HOME, preview=False):
    """用指定 JDK 反射出这些类型的成员清单。preview=True 时给 JVM 加 --enable-preview，
    否则预览 API（如 java.lang.StableValue）会因类文件带预览标记而加载失败。"""
    WORK.mkdir(parents=True, exist_ok=True)
    lst = WORK / 'gen.txt'
    lst.write_text('\n'.join(sorted(names)) + '\n', encoding='utf-8')
    subprocess.run([str(Path(home) / 'bin' / 'javac'), '-d', str(WORK),
                    str(ROOT / 'scripts' / 'java' / 'DumpLang.java')],
                   check=True, capture_output=True, text=True)
    java_cmd = [str(Path(home) / 'bin' / 'java')]
    if preview:
        java_cmd.append('--enable-preview')
    res = subprocess.run(java_cmd + ['-cp', str(WORK), 'DumpLang', str(lst)],
                         check=True, capture_output=True, text=True)
    return json.loads(res.stdout)


def list_types(packages, home=JDK8_HOME):
    """某个（些）包里所有 public 顶层类型，返回全名（java.util.Objects）"""
    WORK.mkdir(parents=True, exist_ok=True)
    jar = Path(home) / 'jre' / 'lib' / 'rt.jar'
    if not jar.exists():
        raise SystemExit(f'{home} 里没有 rt.jar')
    subprocess.run([str(Path(home) / 'bin' / 'javac'), '-d', str(WORK),
                    str(ROOT / 'scripts' / 'java' / 'ListTypes.java')],
                   check=True, capture_output=True, text=True)
    res = subprocess.run([str(Path(home) / 'bin' / 'java'), '-cp', str(WORK), 'ListTypes',
                          str(jar), ','.join(packages)],
                         check=True, capture_output=True, text=True)
    return [ln.strip() for ln in res.stdout.split('\n') if ln.strip()]


def find_doc(docs, used, name, key):
    """把反射出来的成员和源码里的文档对上：只按类型键精确匹配，不按参数个数瞎配。"""
    for i, (n, k, doc) in enumerate(docs):
        if i in used or n != name:
            continue
        if k == key:
            return i, doc
    return -1, None


def find_type_doc(text, name):
    """嵌套类型的 javadoc：注释后紧跟 `class NAME` / `interface NAME` / `enum NAME` 等声明。"""
    pat = re.compile(r'(?:^|\s)(?:@interface|class|interface|enum)\s+%s\b' % re.escape(name))
    for m in DOC_RE.finditer(text):
        if _is_class_doc(text, m):
            continue
        tail = _strip_comments(_after_doc(text, m, 800))
        stop = re.search(r'[;={]', tail)
        head = tail[:stop.start()] if stop else tail
        if '(' in head:
            continue
        head = re.sub(r'@\w+(?:\([^)]*\))?', ' ', head)
        if pat.search(head):
            return strip_tags(m.group(0))
    return None


def find_field_doc(text, name):
    """字段的 javadoc：注释后面紧跟的字段声明，声明的变量名必须正是 NAME。"""
    for m in DOC_RE.finditer(text):
        if _is_class_doc(text, m):
            continue
        tail = _strip_comments(_after_doc(text, m, 600))
        tail = re.sub(r'@\w+(?:\([^)]*\))?', ' ', tail)      # 去掉紧贴声明的注解
        stop = re.search(r'[=;]', tail)
        if not stop:
            continue
        decl = tail[:stop.start()]
        if '(' in decl:                                     # 这是方法文档，不是字段
            continue
        idents = re.findall(r'[A-Za-z_$][\w$]*', decl)
        if idents and idents[-1] == name:
            return strip_tags(m.group(0))
    return None


def tidy_type(t):
    """展示用的类型写法：去掉全限定包名（java.util.List<T> -> List<T>），内部类 $ 换成 ."""
    if not t:
        return t
    t = t.replace('$', '.')
    return re.sub(r'\b(?:java|javax)(?:\.\w+)*?\.(?=[A-Z])', '', t)


def signature_of(simple, raw):
    """一行可读签名：public static List<T> asList(T[])、public Objects()、public static final int SIZE"""
    params = (raw.get('params') or '').replace('$', '.')
    kind = raw['kind']
    vis = 'protected' if raw.get('protected') else 'public'
    if kind == 'nested':
        return raw.get('declaration') or ('%s %s' % (vis, raw['name']))
    if kind == 'constructor':
        return '%s %s(%s)' % (vis, simple, params)
    if kind == 'field':
        parts = [vis, 'static' if raw.get('static') else '', 'final' if raw.get('final') else '',
                 tidy_type(raw.get('returns')), raw['name']]
        return ' '.join(p for p in parts if p)
    parts = [vis, 'static' if raw.get('static') else '',
             'abstract' if raw.get('abstract') else '',
             'final' if raw.get('final') else '',
             tidy_type(raw.get('returns') or 'void'), raw['name']]
    return '%s(%s)' % (' '.join(p for p in parts if p), params)


def build_members(info, text, class_since, home=JDK8_HOME):
    """反射成员 + javadoc 事实 -> 成员表（键是 slug，一族重载共用一条页）"""
    docs = docs_from_source(text)
    titles = [(m['name'], m.get('params') or '') for m in info['members']]
    slug_list = slugs(titles)
    used = set()
    members = {}
    for raw, slug in zip(info['members'], slug_list):
        name = raw['name']
        params = raw.get('params') or ''
        kind = raw['kind']
        # 嵌套类型与成员同名、只差大小写（ProcessHandle.Info vs info()）：在 macOS/Windows
        # 这类大小写不敏感的文件系统上会撞进同一个目录。给嵌套类型加 -nested 后缀避开。
        if kind == 'nested' and any(
                o is not raw and o['name'].lower() == name.lower() for o in info['members']):
            slug = slug + '-nested'
        if kind == 'field':
            doc_text = find_field_doc(text, name)
        elif kind == 'nested':
            doc_text = find_type_doc(text, name)  # 嵌套类型用自身声明的 javadoc 取 @since
        else:
            i, doc = find_doc(docs, used, name, reflect_key(params))
            if i >= 0:
                used.add(i)
            doc_text = doc
        body = doc_text or ''
        entry = {
            'kind': kind,
            'name': name,
            'slug': slug,
            'params': params.replace('$', '.'),
            'signature': signature_of(info['simple'], raw),
            'returns_type': tidy_type(raw.get('returns')),
            'static': bool(raw.get('static')),
            'summary_en': summary_en(body) if body else '',
            'since': None,
            'since_inherited': False,
            'param_docs': [],
            'returns': None,
            'throws': [],
        }
        if raw.get('deprecated'):
            entry['deprecated'] = True
        if raw.get('final'):
            entry['final'] = True
        if raw.get('abstract'):
            entry['abstract'] = True
        if raw.get('protected'):
            entry['protected'] = True
        if raw.get('varargs'):
            entry['varargs'] = True
        if raw.get('declaration'):
            entry['declaration'] = raw['declaration']
        if raw.get('declaredIn'):
            entry['declared_in'] = raw['declaredIn']
        if not body:
            # 连 javadoc 都没有（JDK 的源码里重写方法常常只写 @Override），
            # 那就只能靠父类型：类版本与父类型版本取更晚的那个
            sup = raw.get('declaredIn')
            sup_since = method_since(sup, name, params, home=home) if sup else None
            entry['since'] = later(class_since, sup_since)
            entry['since_inherited'] = True
            if sup_since:
                entry['since_from'] = sup
            members[slug] = entry
            continue
        for tag in split_tags(body)[1]:
            mm = re.match(r'@param\s+(\S+)\s*(.*)', tag)
            if mm:
                entry['param_docs'].append({'name': mm.group(1), 'doc': plain(mm.group(2))})
                continue
            mm = re.match(r'@return\s+(.*)', tag)
            if mm:
                entry['returns'] = plain(mm.group(1))
                continue
            mm = re.match(r'@throws?\s+(\S+)\s*(.*)', tag)
            if mm:
                entry['throws'].append({'type': mm.group(1), 'doc': plain(mm.group(2))})
                continue
            mm = re.match(r'@since\s+(?:JDK\s*)?([\d.]+)', tag)
            if mm:
                entry['since'] = mm.group(1)
        if entry['since'] is None:
            # javadoc 的惯例：成员没写 @since 就是随类一起出来的。但重写的方法例外——
            # ArrayList.forEach 的 @since 写在 Iterable 上，只按类推断会得出「1.2 就有」这种错话。
            # 所以去父类型找一遍，取「类版本」与「父类型版本」里更晚的那个（成员不可能早于它所在的类）。
            sup = raw.get('declaredIn')
            sup_since = method_since(sup, name, params, home=home) if sup else None
            entry['since'] = later(class_since, sup_since)
            entry['since_inherited'] = True
            if sup_since:
                entry['since_from'] = sup
        members[slug] = entry
    return members

def _parse_imports(text):
    """源码里的 import：返回 (简单名 -> 全限定名, 通配包列表)。"""
    explicit, wildcards = {}, []
    for m in re.finditer(r'^\s*import\s+(static\s+)?([\w.]+(?:\.\*)?)\s*;', text, re.M):
        if m.group(1):
            continue
        name = m.group(2)
        if name.endswith('.*'):
            wildcards.append(name[:-2])
        else:
            explicit[name.rsplit('.', 1)[-1]] = name
    return explicit, wildcards


def _resolve_type(name, cls, home=JDK8_HOME, imports=None):
    name = re.sub(r'<.*', '', name).strip()
    if not name:
        return None
    explicit, wildcards = imports or ({}, [])
    if '.' in name:
        # 可能是全限定名，也可能是 `Outer.Inner`：先按 import 解析外层类
        if source_of(name, home):
            return name
        head, _, rest = name.partition('.')
        if head in explicit:
            candidate = f'{explicit[head]}.{rest}'
            if source_of(candidate, home):
                return candidate
        return name
    if name in explicit:
        return explicit[name]
    pkg = cls.rsplit('.', 1)[0] if '.' in cls else ''
    for candidate in ([f'{pkg}.{name}'] if pkg else []) + [f'java.lang.{name}'] + [
            f'{prefix}.{name}' for prefix in wildcards]:
        if source_of(candidate, home):
            return candidate
    return None


def direct_parents(cls, home=JDK8_HOME):
    """顶层的 extends / implements 类型（按 JDK 源码声明解析，不靠人工表）。"""
    text = source_of(cls, home)
    if not text:
        return []
    imports = _parse_imports(text)
    cleaned = re.sub(r'/\*.*?\*/|//[^\n]*', ' ', text, flags=re.S)
    m = re.search(r'\b(?:class|interface)\s+\w+(?:\s*<[^>{}]*>)?\s+([^{]*)\{', cleaned, re.S)
    if not m:
        return []
    out = []
    for part in re.split(r'\bextends\b|\bimplements\b', m.group(1)):
        for item in part.split(','):
            resolved = _resolve_type(item, cls, home, imports)
            if resolved and resolved != cls and resolved not in out:
                out.append(resolved)
    return out


def find_inherited_doc(cls, name, params, home=JDK8_HOME):
    seen, queue = {cls}, [cls]
    fallback = None
    want = reflect_key(params or '')
    while queue:
        cur = queue.pop(0)
        text = source_of(cur, home)
        if text:
            for n, k, body in docs_from_source(text):
                if n != name:
                    continue
                if k == want or not want:
                    main, _tags = split_tags(body)
                    cleaned = re.sub(r'\{@inheritDoc\}|@inheritDoc\b', '', main).strip()
                    if re.sub(r'<[^>]+>', '', cleaned).strip():
                        return body
                    fallback = fallback or body
        for parent in direct_parents(cur, home):
            if parent not in seen:
                seen.add(parent)
                queue.append(parent)
    return fallback


def inherit_member_docs(fqcn, members, home=JDK8_HOME):
    """给没有自己 javadoc 的重写方法补上父类型/接口文档；不改 @since 推断。"""
    for entry in members.values():
        if entry.get('kind') != 'method' or not fqcn:
            continue
        if (entry.get('summary_en') or '').strip():
            continue
        body = find_inherited_doc(fqcn, entry['name'], entry.get('params') or '', home=home)
        if not body:
            continue
        main, tags = split_tags(body)
        entry['summary_en'] = plain(main)
        have_params = {p['name'] for p in entry['param_docs']}
        have_throws = {(t['type'], t['doc']) for t in entry['throws']}
        for tag in tags:
            mm = re.match(r'@param\s+(\S+)\s*(.*)', tag)
            if mm:
                if mm.group(1) not in have_params:
                    entry['param_docs'].append({'name': mm.group(1), 'doc': plain(mm.group(2))})
                    have_params.add(mm.group(1))
                continue
            mm = re.match(r'@return\s+(.*)', tag)
            if mm:
                if not entry.get('returns'):
                    entry['returns'] = plain(mm.group(1))
                continue
            mm = re.match(r'@throws?\s+(\S+)\s*(.*)', tag)
            if mm:
                item = {'type': mm.group(1), 'doc': plain(mm.group(2))}
                if (item['type'], item['doc']) not in have_throws:
                    entry['throws'].append(item)
                    have_throws.add((item['type'], item['doc']))
    return members

