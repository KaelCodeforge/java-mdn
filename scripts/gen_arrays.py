#!/usr/bin/env python3
"""生成 data/arrays-members.json：java.util.Arrays 的「结构 + javadoc 事实」。

数据来源，全部可复核：
1. 成员清单（重载、签名、返回值、是否废弃）—— scripts/java/DumpLang.java 用 JDK 8 反射出来；
2. 每个方法的摘要、@param / @return / @throws、@since —— 从 JDK 8 自带 src.zip 的
   java/util/Arrays.java 里读文档注释，不做任何推测；
3. 方法没有写 @since 时继承类的 @since（javadoc 的惯例），用 since_inherited 标出来。

用法：python3 scripts/gen_arrays.py
"""
import json
import re
import subprocess
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / 'data' / 'arrays-members.json'
WORK = ROOT / 'build' / 'dumplang'
TARGET = 'java.util.Arrays'
JDK8_HOME = '/Library/Java/JavaVirtualMachines/jdk1.8.0_201.jdk/Contents/Home'

DOC_RE = re.compile(r'/\*\*(?:[^*]|\*(?!/))*\*/')
SIG_RE = re.compile(r'(\w+)\s*\(([^)]*)\)\s*(?:throws [\w,\s.]+)?\s*\{', re.S)


def dump(home: Path):
    """用 JDK 8 反射出成员清单"""
    WORK.mkdir(parents=True, exist_ok=True)
    lst = WORK / 'arrays.txt'
    lst.write_text(TARGET + '\n', encoding='utf-8')
    subprocess.run([str(home / 'bin' / 'javac'), '-d', str(WORK),
                    str(ROOT / 'scripts' / 'java' / 'DumpLang.java')],
                   check=True, capture_output=True, text=True)
    res = subprocess.run([str(home / 'bin' / 'java'), '-cp', str(WORK), 'DumpLang', str(lst)],
                         check=True, capture_output=True, text=True)
    return json.loads(res.stdout)[TARGET]


def source_text(home: Path) -> str:
    src = home / 'src.zip' if (home / 'src.zip').exists() else home / 'lib' / 'src.zip'
    with zipfile.ZipFile(src) as z:
        return z.read('java/util/Arrays.java').decode('utf-8', 'replace')


def strip_tags(doc: str) -> str:
    """去掉 /** */ 与每行行首的 * ，留下正文与标签"""
    body = doc[3:-2]
    lines = [re.sub(r'^\s*\*\s?', '', ln).rstrip() for ln in body.split('\n')]
    return '\n'.join(lines).strip()


def split_tags(text: str):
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


def param_brief(sig_params: str):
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
        p = re.sub(r'\s+\w+$', '', p).strip()
        p = re.sub(r'\s*\.\.\.\s*', '[]', p)
        out.append(p)
    return out


def type_key(t: str) -> str:
    """类型比对用的键：去包名、去泛型、保数组维度，类型变量统一成 T"""
    t = re.sub(r'<[^<>]*>', '', t).replace(' ', '')
    dims = ''
    while t.endswith('[]'):
        dims += '[]'
        t = t[:-2]
    t = t.split('.')[-1]
    if len(t) == 1 and t.isupper():
        t = 'T'
    return t + dims


def reflect_key(params: str):
    if not params.strip():
        return []
    return [type_key(p) for p in params.split(',')]


def docs_from_source(text: str):
    """[(name, [type...], doc)]：方法名 + 参数类型键 + 文档注释"""
    out = []
    for m in DOC_RE.finditer(text):
        tail = text[m.end():m.end() + 800]
        sig = SIG_RE.search(tail)
        if not sig:
            continue
        name, params = sig.group(1), sig.group(2)
        if name in ('if', 'for', 'while', 'switch'):
            continue
        out.append((name, [type_key(p) for p in param_brief(params)], strip_tags(m.group(0))))
    return out


def slug_of(name: str, params: str) -> str:
    """binarySearch-Object-int-int-Object：方法名 + 参数类型（数组去掉 []）"""
    keys = [k.replace('[]', '') for k in reflect_key(params)]
    return '-'.join([name] + keys) if keys else name


def main():
    home = Path(JDK8_HOME)
    if not (home / 'bin' / 'javac').exists():
        raise SystemExit(f'找不到 JDK 8：{home}')

    info = dump(home)
    text = source_text(home)
    class_since = '1.2'
    m = re.search(r'@since\s+(?:JDK\s*)?([\d.]+)', DOC_RE.search(text).group(0))
    if m:
        class_since = m.group(1)

    docs = docs_from_source(text)
    counts = {}
    for raw in info['members']:
        counts[raw['name']] = counts.get(raw['name'], 0) + 1
    used = set()
    members = {}
    for raw in info['members']:
        name, params = raw['name'], raw.get('params') or ''
        key = reflect_key(params)
        hit, hit_i = None, -1
        for i, (n, k, doc) in enumerate(docs):
            if n != name or k != key or i in used:
                continue
            hit, hit_i = doc, i
            break
        if hit is None:
            # 类型变量名不一致（U vs T）时退一步只比参数个数
            for i, (n, k, doc) in enumerate(docs):
                if n == name and len(k) == len(key) and i not in used:
                    hit, hit_i = doc, i
                    break
        if hit is None:
            print(f'⚠️  没有对上 javadoc：{name}({params})', file=sys.stderr)
            continue
        used.add(hit_i)
        main_text, tags = split_tags(hit)
        entry = {
            'name': name,
            # 只有一个重载的方法族，slug 就是方法名（目录 /java/util/Arrays/asList/）
            'slug': name if counts[name] == 1 else slug_of(name, params),
            'params': params,
            'signature': 'public static %s %s(%s)' % (
                raw.get('returns', 'void'), name, params),
            'returns_type': raw.get('returns'),
            'summary': main_text.split('\n')[0].strip(),
            'since': None,
            'since_inherited': False,
            'param_docs': [],
            'returns': None,
            'throws': [],
        }
        for tag in tags:
            mm = re.match(r'@param\s+(\S+)\s*(.*)', tag)
            if mm:
                entry['param_docs'].append({'name': mm.group(1), 'doc': mm.group(2).strip()})
            mm = re.match(r'@return\s+(.*)', tag)
            if mm:
                entry['returns'] = mm.group(1).strip()
            mm = re.match(r'@throws?\s+(\S+)\s*(.*)', tag)
            if mm:
                entry['throws'].append({'type': mm.group(1), 'doc': mm.group(2).strip()})
            mm = re.match(r'@since\s+(?:JDK\s*)?([\d.]+)', tag)
            if mm:
                entry['since'] = mm.group(1)
        if entry['since'] is None:
            entry['since'] = class_since
            entry['since_inherited'] = True
        members[entry['slug']] = entry

    data = {
        TARGET: {
            'declaration': info['declaration'],
            'simple': 'Arrays',
            'kind': 'class',
            'since': class_since,
            'java8': True,
            'summary': '数组的工具类：排序、查找、复制、填充、比较、转字符串',
            'members': members,
        }
    }
    OUT.write_text(json.dumps(data, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
    fams = sorted({entry['name'] for entry in members.values()})
    print(f'{TARGET}: {len(members)} 个重载 / {len(fams)} 个方法族 -> {OUT.relative_to(ROOT)}')
    print('方法族：', ', '.join(fams))
    late = [e['slug'] for e in members.values() if e['since'] != class_since]
    print(f'since 非 {class_since} 的成员 {len(late)} 个：', ', '.join(late[:12]),
          '…' if len(late) > 12 else '')


if __name__ == '__main__':
    main()
