#!/usr/bin/env python3
"""把页面里的事实跟数据对一遍——草稿和已发布页面都适用。

查的都是「人写的时候容易写错、机器一查就知道」的东西：

- 签名块里的每一行，必须真的是这一族的某个重载（数据来自 JDK 8 反射）；
- 参数表的参数名必须来自 javadoc 的 `@param`，漏了某个参数要报；
- 成员页要有「## 返回值」章节；没有返回值的构造器/纯 void 方法只写「没有返回值。」；
- `{{Compat}}` 引用的 slug 必须存在，而且必须把这一族的所有重载体都列全；
- `{{Jref}}` 引用的成员必须能解析（与构建期宏同一套规则）；
- doctest 块必须成对且非空；
- 正文不许出现版本话术（版本事实只走兼容表）；
- 草稿里的「待写」与 javadoc 注释残留：跑 content/ 时报错，跑 drafts/ 时数出来还剩多少。

用法：
  python3 scripts/audit.py                 # 查 content/ 下已发布的 API 页
  python3 scripts/audit.py --drafts        # 查 drafts/ 下还没写的草稿
  python3 scripts/audit.py --drafts drafts/java/util/ArrayList   # 只查一个类
"""
import argparse
import json
import re
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import paramnames as PN

ROOT = Path(__file__).resolve().parent.parent
CONTENT = ROOT / 'content'
DRAFTS = ROOT / 'drafts'
COMPAT = json.loads((ROOT / 'data' / 'compat.json').read_text(encoding='utf-8'))

FENCE_RE = re.compile(r'```.*?```', re.S)
SIG_RE = re.compile(r'```java\n(.*?)\n```', re.S)
DT_RE = re.compile(r'<dt><code>([^<]+)</code></dt>')
COMPAT_RE = re.compile(r'\{\{Compat\s+([^}]+)\}\}')
JREF_RE = re.compile(r'\{\{Jref\s+([^}]+)\}\}')
SINGLE_MACRO_RE = re.compile(r'(?<!\{)\{(?:Compat|MemberCompat|Members|Jref|Stats)\b[^}]*\}')
VERSION_PROSE_RE = re.compile(r'(?:Java|JDK)\s*\d+(?:\.\d+)*')
DOCTEST_RE = re.compile(r'<!--\s*doctest\s+([^\s>]+)\s*-->(.*?)<!--\s*/doctest\s*-->', re.S)
LEFTOVER = ('待写', '<!-- javadoc(', 'draft: true')


def detailed_members():
    """data/*-members.json 里的成员结构（与 gen_compat.py 同一口径）"""
    out = {}
    for p in sorted((ROOT / 'data').glob('*-members.json')):
        data = json.loads(p.read_text(encoding='utf-8'))
        if not isinstance(data, dict):
            continue
        for fqcn, t in data.items():
            if isinstance(t, dict) and isinstance(t.get('members'), dict):
                out.setdefault(fqcn, t['members'])
    return out


DETAIL = detailed_members()


MODIFIERS = {'public', 'protected', 'private', 'static', 'final', 'abstract',
             'synchronized', 'native', 'default', 'strictfp'}


def norm(sig):
    """签名归一：压缩空白、去掉行尾分号与注释，以及 `@Deprecated` 这类注解"""
    sig = sig.split('//')[0].strip().rstrip(';').strip()
    sig = re.sub(r'@[\w.]+(?:\([^)]*\))?\s*', '', sig).strip()
    return re.sub(r'\s+', ' ', sig)


def split_params(params):
    """按逗号切参数，但别切在泛型/括号里面（Map<K, V> 不能切成两半）"""
    out, depth, cur = [], 0, ''
    for ch in params:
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


def sig_key(sig):
    """签名的结构指纹：`public static <T> List<T> asList(T... a)`
    -> `asList(T[]) -> List<T>`。人写页面会补参数名、把 `T[]` 写成 `T... a`，
    反射数据里则一个参数名都没有——比结构才公平，比字面只会吵架。"""
    s = norm(sig)
    toks = s.split(' ')
    while toks and toks[0] in MODIFIERS:
        toks.pop(0)
    s = ' '.join(toks)
    s = re.sub(r'^<[^>]*>\s*', '', s)          # 类型参数声明不算结构
    i = s.find('(')
    if i < 0:
        return s                                 # 字段
    head, params = s[:i].strip(), s[i + 1:s.rfind(')')]
    parts = head.rsplit(' ', 1)
    ret, name = (parts[0], parts[1]) if len(parts) == 2 else ('', parts[0])

    def clean(x):
        return re.sub(r'\b(?:java|javax)\.(?:\w+\.)*', '', x).strip()

    def param_key(p):
        p = clean(p)
        if ' ' in p:
            t, last = p.rsplit(' ', 1)
            if re.fullmatch(r'[A-Za-z_$][\w$]*', last):
                p = t                            # 去掉参数名
        return p.replace('...', '[]')

    return f'{name}({", ".join(param_key(p) for p in split_params(params))}) -> {clean(ret)}'


def frontmatter(text):
    m = re.match(r'^---\n(.*?)\n---\n', text, re.S)
    if not m:
        return {}
    out = {}
    for line in m.group(1).split('\n'):
        k, _, v = line.partition(':')
        out[k.strip()] = v.strip()
    return out


def resolve(entry, member):
    """与宏 lookup() 同一套规则：先精确 slug，再按方法名取第一个可用重载"""
    if member in entry['members']:
        return entry['members'][member]
    same = [m for m in entry['members'].values() if m['name'] == member]
    if not same:
        return None
    return next((m for m in same if m.get('java8')), same[0])


def family_slugs(entry, anchor):
    return [s for s, m in entry['members'].items() if (m.get('page') or m['slug']) == anchor]


def check_jrefs(text, rel, issues):
    """{{Jref}} 必须能被 compat.json 解析（与构建期宏同一套规则）。"""
    for ref in JREF_RE.findall(text):
        ref = ref.strip()
        if '#' not in ref:
            continue
        c, m = ref.split('#', 1)
        if c not in COMPAT:
            issues.append((rel, 'error', f'{{{{Jref}}}} 指向不存在的类：{c}'))
        elif not resolve(COMPAT[c], m):
            issues.append((rel, 'error', f'{{{{Jref}}}} 指向不存在的成员：{ref}'))


def check_page(path, rel, is_draft, issues, stats):
    text = path.read_text(encoding='utf-8')
    fm = frontmatter(text)
    key = fm.get('compat', '')
    if not key:
        return
    if '#' not in key:
        stats['class'] += 1
        # 类页的正文结构由 flaws.py 管；但 {{Jref}} 解析不了会在构建期直接报错，必须在这拦
        check_jrefs(text, rel, issues)
        return
    cls, anchor = key.split('#', 1)
    entry = COMPAT.get(cls)
    if not entry:
        issues.append((rel, 'error', f'compat 外键指向不存在的类：{cls}'))
        return
    slugs = family_slugs(entry, anchor)
    if not slugs:
        issues.append((rel, 'error', f'{cls} 里没有成员族 {anchor}'))
        return
    stats['member'] += 1
    kind = entry['members'][slugs[0]]['kind']

    # 1) 签名块必须真的存在
    sig = SIG_RE.search(text)
    if not sig:
        issues.append((rel, 'error', '没有 ```java 签名块'))
        sig_lines = []
    else:
        sig_lines = [norm(x) for x in sig.group(1).split('\n') if norm(x)]

    mem = DETAIL.get(cls, {})
    known = {sig_key(mem[s]['signature']) for s in slugs if s in mem}

    # 人工词条/后续版本新增的成员可能只有 compat 的 title（没有 returns 的反射签名），
    # 用 name(params) 做一次兜底结构比对；但只对反射数据里没有的 slug 生效，
    # 已有反射签名的成员仍然要完整比对返回类型。
    def head_key(k):
        return k.split(' -> ', 1)[0] if ' -> ' in k else k
    compat_only_heads = {
        head_key(sig_key(entry['members'][s]['title']))
        for s in slugs
        if s not in mem and s in entry.get('members', {})
        and entry['members'][s].get('title')
    }
    for line in sig_lines:
        key_line = sig_key(line)
        if not key_line:
            continue
        if known and key_line not in known and head_key(key_line) not in compat_only_heads:
            issues.append((rel, 'error', f'签名跟数据对不上：{line}（{key_line}）'))

    # 2) 参数表：按 paramnames 规范化的名字查（单字母/val 会换成 value 这种可读名）
    if kind not in ('field', 'nested'):
        want = []
        for s in slugs:
            m = mem.get(s)
            if not m:
                continue
            for n in PN.names_for(m, cls):
                if n not in want:
                    want.append(n)
        for n in want:
            if f'<code>{n}</code>' not in text:
                issues.append((rel, 'error', f'参数表漏了参数：{n}'))

    # 2b) 返回值章节：保留标题；构造器和纯 void 方法只写「没有返回值。」
    if kind not in ('field', 'nested'):
        ret_head = re.search(r'^## 返回值\s*\n(.*?)(?=\n## |\Z)', text, re.M | re.S)
        ret_body = ret_head.group(1).strip() if ret_head else ''
        ret_sigs = ([mem[s]['signature'] for s in slugs]
                    if mem and all(s in mem for s in slugs) else sig_lines)
        all_void = bool(ret_sigs) and all(re.search(r'\bvoid\s+\w+\s*\(', x) for x in ret_sigs)
        any_void = any(re.search(r'\bvoid\s+\w+\s*\(', x) for x in ret_sigs)
        if not ret_head:
            issues.append((rel, 'error', '缺「## 返回值」章节'))
        elif kind == 'constructor' or all_void:
            if ret_body != '没有返回值。':
                issues.append((rel, 'error',
                               '没有返回值时「## 返回值」只写「没有返回值。」，不要展开描述'))
        elif any_void and '没有返回值' not in ret_body:
            issues.append((rel, 'error',
                           '混合重载里有 void 重载，返回值章节要写明「没有返回值」'))

    # 3) 版本表：slug 必须存在，且这一族要列全
    refs = []
    for blob in COMPAT_RE.findall(text):
        refs += [x.strip() for x in blob.split(',') if x.strip()]
    if not refs:
        issues.append((rel, 'error', '缺 {{Compat}} 版本表'))
    for ref in refs:
        if '#' not in ref:
            issues.append((rel, 'error', f'{{{{Compat}}}} 引用缺类名：{ref}'))
            continue
        c, s = ref.split('#', 1)
        if c not in COMPAT or s not in COMPAT[c]['members']:
            issues.append((rel, 'error', f'{{{{Compat}}}} 引用了不存在的成员：{ref}'))
    if refs and len(set(refs)) < len(slugs):
        miss = sorted(set(slugs) - set(refs))
        issues.append((rel, 'error', f'版本表少列了重载：{", ".join(miss)}'))

    # 3b) 宏必须写成双花括号，单花括号会被原样渲染成文本
    for m in SINGLE_MACRO_RE.finditer(FENCE_RE.sub('', text)):
        issues.append((rel, 'error', f'宏少了一层花括号：{m.group(0)}'))

    # 4) Jref 必须能解析
    check_jrefs(text, rel, issues)

    # 5) doctest：成对、非空、section 名字带族锚点
    #    流水线生成的页面（generated: true）还没有手写示例，显式标了「示例待补」就放行
    blocks = DOCTEST_RE.findall(text)
    generated = re.search(r'^generated: true$', text, re.M) is not None
    if not blocks and not generated:
        issues.append((rel, 'error', '没有 doctest 示例块'))
    if not blocks and generated and '<!-- 示例待补 -->' not in text:
        issues.append((rel, 'error', '生成的页面要写 <!-- 示例待补 -->'))
    for name, body in blocks:
        code = body.strip()
        if not code or re.fullmatch(r'```(?:java|text)?\s*```', code):
            if is_draft:
                stats['todo'] += 1       # 草稿空示例是常态，别当错误
            else:
                issues.append((rel, 'error', f'doctest 块是空的：{name}'))
        if '#' not in name:
            issues.append((rel, 'error', f'doctest 没写 section 名（形如 路径#名字）：{name}'))

    # 6) 正文不许有版本话术（代码块外）
    body = FENCE_RE.sub('', text)
    hit = VERSION_PROSE_RE.search(body)
    if hit:
        issues.append((rel, 'error', f'正文出现版本话术：{hit.group(0)}'))

    # 7) 草稿残留：发布页面里出现就是没写完
    left = [w for w in LEFTOVER if w in text]
    if left:
        if is_draft:
            stats['todo'] += 1
        else:
            issues.append((rel, 'error', f'还没写完就发布了：{", ".join(left)}'))

    # 8) 破折号不能夹在两个标识符中间：`Object[]`——`int[][]` 会被读成"或"
    prose = FENCE_RE.sub('', text)
    for dash in re.finditer('——', prose):
        left = prose[dash.start() - 1] if dash.start() else ' '
        right = prose[dash.end()] if dash.end() < len(prose) else ' '
        left_code = left in '`]>):' or (left.isascii() and left.isalnum())
        right_code = right == '`' or right in '[<(' or (right.isascii() and right.isalnum())
        if left_code and right_code:
            line = prose[:dash.start()].count('\n') + 1
            issues.append((rel, 'error',
                           f'第 {line} 行的破折号夹在两个标识符中间，会被读成"或"：'
                           '换成冒号、逗号或句号断句'))

    # 9) 示例要跟本页方法有关：一整段既没调本页方法、也没出现本类名的代码，
    #    多半是从别的页面搬过来的（曾经有过：copyOfRange 页里讲 System.arraycopy 删元素）
    member_name = entry['members'][slugs[0]]['name']
    simple = cls.rsplit('.', 1)[-1]
    for block in FENCE_RE.finditer(text):
        code = block.group(0)
        if len(code) < 150 or member_name in code or simple in code:
            continue
        line = text[:block.start()].count('\n') + 1
        issues.append((rel, 'error',
                       f'第 {line} 行的示例跟本页的 {member_name} 没关系'
                       f'（既没调用它、也没出现 {simple}），像是从别的页面搬过来的'))


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--drafts', action='store_true', help='查 drafts/ 而不是 content/')
    ap.add_argument('paths', nargs='*')
    args = ap.parse_args()

    root = DRAFTS if args.drafts else CONTENT
    if args.drafts and not args.paths and not DRAFTS.exists():
        print('drafts/ 不存在（还没有用 draft_members.py 起草的页面），没什么可查的')
        return 0
    targets = [Path(p) for p in args.paths] or [root]
    files = []
    for t in targets:
        t = t if t.is_absolute() else ROOT / t
        files += sorted(t.rglob('index.md')) if t.is_dir() else [t]

    issues, stats = [], {'member': 0, 'class': 0, 'todo': 0}
    for f in files:
        check_page(f, f.relative_to(ROOT).as_posix(), args.drafts, issues, stats)

    print(f'成员页 {stats["member"]} 篇（类页 {stats["class"]} 篇只做计数）'
          + (f' | 还带「待写」{stats["todo"]} 篇' if args.drafts else ''))
    print(f'问题 {len(issues)} 条')
    for f, level, msg in issues:
        print(f'  [{level}] {f}: {msg}')
    return 1 if issues else 0


if __name__ == '__main__':
    sys.exit(main())
