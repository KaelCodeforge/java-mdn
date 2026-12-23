#!/usr/bin/env python3
"""生成 data/lang-types.json：java.lang 下每个公开类型的「结构清单」。

数据来源，全部可复核，不写进去任何猜的东西：
1. 成员清单（修饰符、父类、接口、签名、是否废弃）—— scripts/java/DumpLang.java 用真实 JDK 反射出来；
   只在 JDK 8 里有的类型用 JDK 8 反射，JDK 9 之后新增的用本机最新的 JDK 反射。
2. 起始版本（since）—— 从 JDK 自带的 src.zip 里读 javadoc 的 `@since`；JDK 8 之后新增的类型
   按已知的发行版号填写。
3. 一句中文说明 —— 从 content/java/lang/index.md 的类型清单表里取，保证包页与类页说法一致。
4. 类型清单本身 —— 也是从包页读的，包页列了谁就生成谁，不多不少。

用法：python3 scripts/gen_lang.py
"""
import json
import re
import shutil
import subprocess
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
PKG_PAGE = ROOT / 'content' / 'java' / 'lang' / 'index.md'
OUT = ROOT / 'data' / 'lang-types.json'
WORK = ROOT / 'build' / 'dumplang'

# JDK 9 之后新增的类型：字节码里没有版本号，javadoc 才有，这里按发行版号写死（已核对）
LATER_SINCE = {
    'java.lang.Module': '9',
    'java.lang.ModuleLayer': '9',
    'java.lang.LayerInstantiationException': '9',
    'java.lang.ProcessHandle': '9',
    'java.lang.StackWalker': '9',
    'java.lang.IllegalCallerException': '9',
    'java.lang.WrongThreadException': '14',
    'java.lang.Record': '16',
    'java.lang.MatchException': '21',
    'java.lang.ScopedValue': '25',
}

JDK8_HOME = '/Library/Java/JavaVirtualMachines/jdk1.8.0_201.jdk/Contents/Home'


def jdk_homes():
    """本机所有 JDK，按版本升序"""
    found = []
    for root, pattern in [(Path('/'), 'Library/Java/JavaVirtualMachines/*/Contents/Home'),
                          (Path('/'), 'usr/lib/jvm/*'),
                          (Path('/'), 'opt/homebrew/opt/openjdk@*'),
                          (Path('/'), 'opt/homebrew/opt/openjdk'),
                          (Path.home(), '.jdks/**/Contents/Home'),
                          (Path.home(), '.jdks/*'),
                          (Path.home(), '.sdkman/candidates/java/*')]:
        for p in sorted(root.glob(pattern)):
            home = p
            if (p / 'libexec' / 'openjdk.jdk' / 'Contents' / 'Home').exists():
                home = p / 'libexec' / 'openjdk.jdk' / 'Contents' / 'Home'
            if (home / 'bin' / 'javac').exists() and home not in found:
                found.append(home)
    return found


def major(home):
    out = subprocess.run([str(home / 'bin' / 'java'), '-version'], capture_output=True, text=True)
    m = re.search(r'"(1\.)?(\d+)', out.stderr)
    return int(m.group(2)) if m else 0


def pick(min_major=0, highest=False):
    homes = [h for h in jdk_homes() if major(h) >= min_major]
    if not homes:
        raise SystemExit('找不到 JDK')
    homes.sort(key=major)
    return homes[-1] if highest else homes[0]


def types_from_page():
    """包页的类型清单表就是权威名单：| `Type` | 说明 |，JDK 9+ 那张是 | `Type` | JDK | 说明 |"""
    text = PKG_PAGE.read_text(encoding='utf-8')
    # 首列可能写成 [`String`](./String/index.md)，也可能只是 `Object`
    rows = re.findall(r'^\| (?:\[`([A-Za-z0-9_]+)`\](?:\([^)]*\))?|`([A-Za-z0-9_]+)`) \|(.+)\|\s*$',
                      text, re.M)
    out = {}
    for a, b, rest in rows:
        cells = [c.strip() for c in rest.split('|') if c.strip()]
        if not cells:
            continue
        # 三列的表里中间那列是 JDK 版本，说明永远在最后一格
        out['java.lang.' + (a or b)] = cells[-1]
    return out


def dump(type_names, home):
    """用指定 JDK 反射出成员清单"""
    WORK.mkdir(parents=True, exist_ok=True)
    lst = WORK / 'types.txt'
    lst.write_text('\n'.join(sorted(type_names)), encoding='utf-8')
    javac = home / 'bin' / 'javac'
    java = home / 'bin' / 'java'
    subprocess.run([str(javac), '-d', str(WORK), str(ROOT / 'scripts' / 'java' / 'DumpLang.java')],
                   check=True, capture_output=True, text=True)
    res = subprocess.run([str(java), '-cp', str(WORK), 'DumpLang', str(lst)],
                         check=True, capture_output=True, text=True)
    return json.loads(res.stdout)


def since_map(home):
    """从 src.zip 读每个类型的 javadoc @since"""
    src = home / 'src.zip' if (home / 'src.zip').exists() else home / 'lib' / 'src.zip'
    out = {}
    if not src.exists():
        return out
    with zipfile.ZipFile(src) as z:
        for name in z.namelist():
            if not name.startswith('java/lang/') or name.count('/') != 2:
                continue
            if not name.endswith('.java'):
                continue
            text = z.read(name).decode('utf-8', 'replace')
            simple = Path(name).stem
            # JDK 源码里修饰符常单独占一行（public\nclass Thread），所以用 \s+ 允许换行
            m = re.search(r'^[ \t]*(?:[a-z@][\w@]*\s+)*public\s+(?:[a-z@][\w@]*\s+)*'
                          r'(@interface|class|interface|enum)\s+%s\b'
                          % re.escape(simple), text, re.M)
            if not m:
                continue
            head = text[:m.start()]
            docs = list(re.finditer(r'/\*\*(?:[^*]|\*(?!/))*\*/', head))
            if not docs:
                continue
            doc = docs[-1].group(0)
            # 文档注释与声明之间只允许注解/修饰符，隔太远说明不是这个类型的注释
            if len(head) - docs[-1].end() > 300:
                continue
            # JDK 源码里的写法有 @since 1.5、@since JDK1.0、@since 9 三种
            tags = re.findall(r'@since\s+(?:JDK\s*)?(\d+(?:\.\d+)?)', doc)
            if tags:
                out[simple] = tags[-1]
    return out


def main():
    page = types_from_page()
    if len(page) != 107:
        print(f'⚠️  包页里读到 {len(page)} 个类型，预期 107', file=sys.stderr)

    jdk8 = pick(8)
    jdk_new = pick(9, highest=True)
    in8 = set()
    with zipfile.ZipFile(Path(jdk8) / 'jre' / 'lib' / 'rt.jar') as z:
        for name in z.namelist():
            m = re.fullmatch(r'java/lang/([A-Za-z0-9_]+)\.class', name)
            if m:
                in8.add('java.lang.' + m.group(1))

    base = {k: v for k, v in page.items() if k in in8}
    later = {k: v for k, v in page.items() if k not in in8}
    print(f'JDK 8 反射 {len(base)} 个类型，JDK {major(jdk_new)} 反射 {len(later)} 个：{", ".join(sorted(later))}')

    data = dump(base.keys(), jdk8)
    if later:
        data.update(dump(later.keys(), jdk_new))

    # 非 public 的父类（如 StringBuilder 的 AbstractStringBuilder）不进文档，
    # 按 javadoc 的做法上浮到最近一个公开父类，没写 extends 的就当 Object
    public_simple = {e['simple'] for e in data.values()} | {'Object'}
    for entry in data.values():
        sup = entry['super']
        if sup and sup.split('<')[0] not in public_simple:
            entry['declaration'] = entry['declaration'].replace(' extends ' + sup, '')
            entry['super'] = 'Object'
        if entry['super'] == 'Object':
            entry['declaration'] = entry['declaration'].replace(' extends Object', '')

    sinces = since_map(jdk8)
    for name, entry in data.items():
        simple = entry['simple']
        entry['since'] = LATER_SINCE.get(name) or sinces.get(simple)
        entry['summary'] = page[name]
        entry['java8'] = name in in8

    missing = [n for n, e in data.items() if not e['since']]
    n_members = sum(len(e['members']) for e in data.values())
    OUT.write_text(json.dumps(dict(sorted(data.items())), ensure_ascii=False, indent=1) + '\n',
                   encoding='utf-8')
    print(f'✅ {OUT.relative_to(ROOT)}：{len(data)} 个类型 / {n_members} 个成员')
    if missing:
        print(f'   since 待补 {len(missing)} 个：{", ".join(sorted(missing))}')


if __name__ == '__main__':
    main()
