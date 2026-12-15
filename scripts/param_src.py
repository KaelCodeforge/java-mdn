#!/usr/bin/env python3
"""从 JDK 8 的 src.zip 里抽真实的参数名，补上 javadoc 没写 @param 的那批成员。

`data/*-members.json` 里有一批成员（StringBuilder、Stream、TreeMap 的不少重载）
javadoc 根本没给 @param，param_docs 是空的。签名里就只剩类型，参数名只能靠猜。
JDK 源码里的参数名是作者写的原话（`start`/`end`/`capacityIncrement`），比猜准。

用法：
  python3 scripts/param_src.py            # 写 data/param-names.json
  python3 scripts/param_src.py --dry      # 只打印
  python3 scripts/param_src.py --zip /path/to/src.zip
"""
import argparse
import glob
import json
import os
import re
import sys
import zipfile
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import gen_members as G
import paramnames as PN

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / 'data' / 'param-names.json'

MODIFIERS = {'public', 'protected', 'private', 'static', 'final', 'abstract',
             'synchronized', 'native', 'strictfp', 'default', 'transient', 'volatile'}
NOT_A_TYPE = MODIFIERS | {'return', 'throw', 'new', 'else', 'case', 'assert', 'yield', 'do'}


def strip_java(src):
    """去掉注释和字符串/字符字面量，免得把里面的括号当代码"""
    out, i, n = [], 0, len(src)
    while i < n:
        c = src[i]
        if c == '/' and i + 1 < n and src[i + 1] == '*':
            j = src.find('*/', i + 2)
            i = n if j < 0 else j + 2
        elif c == '/' and i + 1 < n and src[i + 1] == '/':
            j = src.find('\n', i)
            i = n if j < 0 else j
        elif c == '"':
            i += 1
            while i < n and src[i] != '"':
                i += 2 if src[i] == '\\' else 1
            i += 1
            out.append('""')
        elif c == "'":
            i += 1
            while i < n and src[i] != "'":
                i += 2 if src[i] == '\\' else 1
            i += 1
            out.append("''")
        else:
            out.append(c)
            i += 1
    return ''.join(out)


def split_top(s):
    """按顶层逗号切（泛型里的逗号不算）"""
    out, depth, cur = [], 0, ''
    for ch in s:
        if ch == '<':
            depth += 1
        elif ch == '>':
            depth -= 1
        elif ch == ',' and depth == 0:
            out.append(cur)
            cur = ''
            continue
        cur += ch
    if cur.strip():
        out.append(cur)
    return out


def parse_param(p):
    """`final T[] a` -> ('T[]', 'a')；解析不出来返回 None"""
    p = re.sub(r'@\w+(\([^)]*\))?', ' ', p).strip()
    p = re.sub(r'\bfinal\b', ' ', p).strip()
    m = re.match(r'^(.*?[\w\]>])\s+([A-Za-z_$][\w$]*)$', p, re.S)
    if not m:
        return None
    return m.group(1).strip(), m.group(2)


def depth_at(src):
    """每个位置的花括号深度：顶层类型体里是 1，内部类/方法体里更浅或更深"""
    depths = [0] * (len(src) + 1)
    d = 0
    for i, ch in enumerate(src):
        if ch == '{':
            d += 1
        elif ch == '}':
            d -= 1
        depths[i + 1] = d
    return depths


def declarations(src, wanted, simple_cls):
    """从源码里找 wanted 里这些方法/构造器的声明，返回 [(名, [(类型, 名), ...])]

    只要顶层类型里的声明：内部类里的同名覆写（AbstractList 的 SubList）会撞车。
    """
    res = []
    depths = depth_at(src)
    for m in re.finditer(r'\b([A-Za-z_$][\w$]*)\s*\(', src):
        nm = m.group(1)
        if nm not in wanted or depths[m.start()] != 1:
            continue
        before = src[max(0, m.start() - 160):m.start()].rstrip()
        prev_word = re.search(r'([A-Za-z_$][\w$]*)$', before)
        as_ctor = nm == simple_cls
        if as_ctor:
            if not (prev_word is None or prev_word.group(1) in MODIFIERS):
                if not (before.endswith('{') or before.endswith('}') or before.endswith(';')):
                    continue
        else:
            if before.endswith(('.', '(', ',', '=', '!', '&', '|', '+', '-', '*')):
                continue
            if prev_word and prev_word.group(1) in NOT_A_TYPE:
                continue
            if not (prev_word or before.endswith(('>', ']'))):
                continue
        i = m.end() - 1
        depth, j = 0, i
        while j < len(src):
            if src[j] == '(':
                depth += 1
            elif src[j] == ')':
                depth -= 1
                if depth == 0:
                    break
            j += 1
        inner = src[i + 1:j]
        rest = src[j + 1:j + 80].lstrip()
        if not as_ctor and not (rest.startswith('{') or rest.startswith('throws') or rest.startswith(';')):
            continue
        if as_ctor and not (rest.startswith('{') or rest.startswith('throws')):
            continue
        if not inner.strip():
            continue
        params = [parse_param(x) for x in split_top(inner)]
        if any(p is None for p in params):
            continue
        res.append((nm, params))
    return res


def norm_type(t):
    """比对用的类型：去注解、去泛型、去包名、去空格"""
    t = re.sub(r'@\w+(\([^)]*\))?', ' ', t or '').strip()
    t = t.replace('...', '[]')
    out, depth = [], 0
    for ch in t:
        if ch == '<':
            depth += 1
        elif ch == '>':
            depth -= 1
        elif depth == 0:
            out.append(ch)
    t = ''.join(out)
    t = re.sub(r'\b(?:[a-z_][\w$]*\.)+', '', t)
    return re.sub(r'\s+', '', t)


def find_src_zip(explicit):
    cands = [explicit] if explicit else []
    cands += glob.glob('/Library/Java/JavaVirtualMachines/jdk1.8*/Contents/Home/src.zip')
    cands += glob.glob('/usr/lib/jvm/*/src.zip')
    for c in cands:
        if c and os.path.exists(c):
            return c
    return None


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--zip', default='')
    ap.add_argument('--dry', action='store_true')
    args = ap.parse_args()

    zpath = find_src_zip(args.zip)
    if not zpath:
        sys.exit('找不到 src.zip，用 --zip 指定')

    need = {}
    for cls, t in G.detailed_types().items():
        for slug, m in t['members'].items():
            if m.get('kind') not in ('method', 'constructor'):
                continue
            types = [PN.type_of(x) for x in PN.sig_parts(m.get('signature') or '')]
            if types and len(PN.docs_list(m)) != len(types):
                need.setdefault(cls, []).append(m)

    got, miss = {}, 0
    with zipfile.ZipFile(zpath) as z:
        names = set(z.namelist())
        for cls, members in sorted(need.items()):
            entry = cls.replace('.', '/') + '.java'
            if entry not in names:
                miss += len(members)
                continue
            src = strip_java(z.read(entry).decode('utf-8', 'replace'))
            simple = cls.rsplit('.', 1)[-1]
            wanted = {m['name'] for m in members}
            decls = declarations(src, wanted, simple)
            for m in members:
                types = [PN.type_of(x) for x in PN.sig_parts(m.get('signature') or '')]
                want = [norm_type(t) for t in types]
                cands = [p for nm, p in decls if nm == m['name'] and len(p) == len(want)]
                exact = [p for p in cands if [norm_type(x[0]) for x in p] == want]
                # 同签名撞车时取文件里靠前的：公有类写在前面，包级私有辅助类（AbstractList 的 SubList）在后
                pick = exact[:1] if exact else (cands[:1] if len(cands) == 1 else [])
                if not pick:
                    miss += 1
                    continue
                got[f'{cls}|{m["signature"]}'] = [x[1] for x in pick[0]]

    print(f'补上 {len(got)} 个成员，没找到 {miss} 个')
    if args.dry:
        for k, v in list(got.items())[:25]:
            print(' ', k, '->', v)
        return
    OUT.write_text(json.dumps(got, ensure_ascii=False, indent=1, sort_keys=True) + '\n',
                   encoding='utf-8')


if __name__ == '__main__':
    main()
