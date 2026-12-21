#!/usr/bin/env python3
"""把 examples/**.java 的真实运行结果注入 content/**.md。

用法：
    python3 scripts/doctest.py            # 写入文档
    python3 scripts/doctest.py --check    # 只校验，输出与文档不一致时退出码 1（CI 用）

标记格式（content/*.md 里）：

    <!-- doctest java/lang/String/Equals.java#basic -->
    ...由本脚本填充...
    <!-- /doctest -->

源文件约定：
- `section("名字");` 打印 `@@@ 名字` 作为分隔线，本脚本按它切分输出；
- 首行 `// @require-jdk 11` 表示需要更高版本 JDK（默认用 JDK 8 编译运行）。
"""
import glob
import os
import re
import subprocess
import sys
import textwrap
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
EXAMPLES = ROOT / 'examples'
CONTENT = ROOT / 'content'
BUILD = ROOT / 'build'
_versions: dict = {}

BLOCK = re.compile(
    r'(?P<open><!-- doctest (?P<ref>[^\s>]+)(?P<meta>[^>]*) -->\n)(?P<body>.*?)(?P<close><!-- /doctest -->)',
    re.S,
)
SECTION_CALL = re.compile(r'section\("([^"]+)"\);')
PRINT = re.compile(r'System\.out\.print(?:ln|f)?\(')
REQUIRE = re.compile(r'^\s*//\s*@require-jdk\s+(\d+)', re.M)
PREVIEW = re.compile(r'^\s*//\s*@enable-preview', re.M)

MAC_CANDIDATES = [
    '/Library/Java/JavaVirtualMachines/jdk1.8.0_201.jdk/Contents/Home',
    '/usr/lib/jvm/temurin-8-jdk-amd64',
    '/opt/homebrew/opt/openjdk@8',
]


def version_num(home: str) -> int:
    """JDK 主版本号：1.8.0_201 -> 8，17.0.19 -> 17，24 -> 24"""
    if home in _versions:
        return _versions[home]
    txt = ''
    rel = Path(home, 'release')
    if rel.exists():
        txt = rel.read_text(encoding='utf-8', errors='ignore')
    m = re.search(r'JAVA_VERSION="?([^"\n]+)', txt)
    raw = m.group(1) if m else version_of(home)
    parts = raw.split('.')
    if parts[0] == '1' and len(parts) > 1:
        num = int(re.sub(r'\D', '', parts[1]) or 0)
    else:
        num = int(re.sub(r'\D', '', parts[0]) or 0)
    _versions[home] = num
    return num


def homes() -> list:
    """本机上所有带 javac 的 JDK（去重）。环境变量优先，其次 Homebrew / 系统目录。"""
    cands = [os.environ.get(k, '') for k in (
        'JAVA8_HOME', 'JAVA_HOME_8_X64', 'JAVA_LATEST_HOME',
        'JAVA_HOME_17_X64', 'JAVA_HOME_21_X64', 'JAVA_HOME_24_X64',
        'JAVA_HOME_25_X64', 'JAVA_HOME')]
    cands += MAC_CANDIDATES
    cands += sorted(glob.glob('/opt/homebrew/opt/openjdk@*'))
    cands += ['/opt/homebrew/opt/openjdk']
    cands += sorted(glob.glob('/Library/Java/JavaVirtualMachines/*/Contents/Home'))
    cands += sorted(glob.glob('/usr/lib/jvm/*'))
    out = []
    for c in cands:
        if c and Path(c, 'bin', 'javac').exists():
            real = str(Path(c).resolve())
            if real not in out:
                out.append(real)
    return out


def jdk_home_for(need: int) -> str:
    """选能满足要求的最低版本 JDK（文档输出才稳定），找不到就用最新的。"""
    ok = sorted((version_num(h), h) for h in homes())
    fit = [x for x in ok if x[0] >= need]
    if fit:
        if need <= 8 and fit[0][0] != 8:
            print(f'⚠️  没找到 JDK 8，退而用 JDK {fit[0][0]} 编译 Java 8 示例', file=sys.stderr)
        return fit[0][1]
    return ok[-1][1] if ok else ''            # 退回 PATH 上的 java


def java_bin(home: str, tool: str) -> str:
    return str(Path(home, 'bin', tool)) if home else tool


_cache: dict = {}


def run_example(ref_file: str) -> dict:
    """编译并运行一个示例文件，返回 {section: 输出文本}"""
    if ref_file in _cache:
        return _cache[ref_file]

    src = EXAMPLES / ref_file
    if not src.exists():
        raise SystemExit(f'❌ 示例文件不存在：{ref_file}')

    text = src.read_text(encoding='utf-8')
    need = REQUIRE.search(text)
    need_num = int(need.group(1)) if need else 8
    home = jdk_home_for(need_num)

    out_dir = BUILD / ('classes-jdk%d' % version_num(home))
    out_dir.mkdir(parents=True, exist_ok=True)
    cls = src.stem

    preview = bool(PREVIEW.search(text))
    javac_cmd = [java_bin(home, 'javac'), '-encoding', 'UTF-8']
    java_cmd = [java_bin(home, 'java'), '-Dfile.encoding=UTF-8']
    if preview:
        javac_cmd += ['--enable-preview', '--release', str(version_num(home))]
        java_cmd.append('--enable-preview')
    javac = subprocess.run(javac_cmd + ['-d', str(out_dir), str(src)],
                           capture_output=True, text=True)
    if javac.returncode != 0:
        raise SystemExit(f'❌ 编译失败：{ref_file}\n{javac.stderr.strip()}')

    run = subprocess.run(java_cmd + ['-cp', str(out_dir), cls],
                         capture_output=True, text=True)
    if run.returncode != 0:
        raise SystemExit(f'❌ 运行失败：{ref_file}\n{run.stderr.strip()}')

    sections, current = {}, None
    for line in run.stdout.splitlines():
        if line.startswith('@@@ '):
            current = line[4:].strip()
            sections[current] = []
        elif current:
            sections[current].append(line)
    _cache[ref_file] = {'sections': {k: '\n'.join(v) for k, v in sections.items()},
                        'source': text, 'jdk': version_of(home)}
    return _cache[ref_file]


def version_of(home: str) -> str:
    out = subprocess.run([java_bin(home, 'java'), '-version'],
                         capture_output=True, text=True).stderr
    m = re.search(r'version "([^"]+)"', out)
    return m.group(1) if m else 'unknown'


def code_of(result: dict, name: str) -> str:
    lines = result['source'].splitlines()
    start = None
    for i, line in enumerate(lines):
        m = SECTION_CALL.search(line)
        if m and m.group(1) == name:
            start = i
            break
    if start is None:
        raise SystemExit(f'❌ 找不到 section("{name}")')
    end = len(lines)
    for j in range(start + 1, len(lines)):
        if SECTION_CALL.search(lines[j]) or re.match(r'^\s{4}\}\s*$', lines[j]):
            end = j
            break
    body = lines[start + 1:end]                      # 去掉 section(...) 那一行
    return textwrap.dedent('\n'.join(body)).strip('\n')


def render(ref_file: str, name: str) -> str:
    """把输出写成代码块里的行内注释（// => 结果），不另开一个输出块。"""
    result = run_example(ref_file)
    if name not in result['sections']:
        raise SystemExit(f'❌ {ref_file} 没有输出小节：{name}')
    code = code_of(result, name)
    out = result['sections'][name]
    return '```java\n' + inline_output(code, out) + '\n```\n'


def strip_literals(line: str) -> str:
    """去掉字符串 / 字符字面量和行注释，只留下括号结构（字符串里可能有 `(` `)`）。"""
    out, i, n = [], 0, len(line)
    while i < n:
        c = line[i]
        if c == '/' and i + 1 < n and line[i + 1] == '/':
            break
        if c in '"\'':
            quote = c
            i += 1
            while i < n and line[i] != quote:
                i += 2 if line[i] == '\\' else 1
            i += 1
            out.append('""')
            continue
        out.append(c)
        i += 1
    return ''.join(out)


def statement_end(lines: list, start: int) -> int:
    """从 start 行开始找这条语句的最后一行：括号配平且以 `;` 收尾。"""
    depth = 0
    for j in range(start, len(lines)):
        s = strip_literals(lines[j])
        depth += s.count('(') - s.count(')')
        if depth <= 0 and s.rstrip().endswith(';'):
            return j
    return start


def inline_output(code: str, out: str) -> str:
    """把输出写成打印语句下一行的注释；一次打印多行的（循环、流）继续往下排。

    注释必须落在**整条语句之后**：`println` 的参数经常跨行，写在起始行后面会把
    代码劈成两半（`// =>` 夹在字符串拼接中间，既不能读也不能复制粘贴）。
    """
    outs = out.split('\n') if out else []
    if not outs:
        return code

    lines, rendered, oi, last = code.split('\n'), [], 0, None
    i = 0
    while i < len(lines):
        rendered.append(lines[i])
        if PRINT.search(lines[i]) and oi < len(outs):
            end = statement_end(lines, i)
            rendered.extend(lines[i + 1:end + 1])
            rendered.append('// => ' + outs[oi] if outs[oi] else '//')
            last = len(rendered) - 1
            oi += 1
            i = end + 1
            continue
        i += 1

    rest = ['// => ' + x if x else '//' for x in outs[oi:]]
    if rest:
        if last is None:
            rendered += [''] + rest
        else:
            rendered[last + 1:last + 1] = rest
    return '\n'.join(rendered)


def main() -> int:
    check = '--check' in sys.argv
    args = [a for a in sys.argv[1:] if a != '--check']
    targets = []
    for a in args:
        p = Path(a)
        p = p if p.is_absolute() else ROOT / p
        if p.is_dir():
            targets += sorted(p.rglob('*.md'))
        elif p.is_file():
            targets.append(p)
        else:
            raise SystemExit(f'❌ 路径不存在：{a}')
    md_files = sorted(set(targets)) if targets else sorted(CONTENT.rglob('*.md'))
    changed, total = [], 0
    jdk_used = set()

    for md in md_files:
        text = md.read_text(encoding='utf-8')

        def repl(m):
            nonlocal total
            total += 1
            ref_file, _, name = m.group('ref').partition('#')
            if not name:
                raise SystemExit(f'❌ 标记缺少 #小节：{m.group("ref")}')
            run_example(ref_file)
            jdk = _cache[ref_file]['jdk']
            jdk_used.add(jdk)
            body = render(ref_file, name)
            # 标记统一成一种写法，--check 时才能逐字比对
            open_marker = f'<!-- doctest {m.group("ref")} -->\n'
            if open_marker + body != m.group('open') + m.group('body'):
                changed.append((md, m.group('ref')))
            return open_marker + body + m.group('close')

        new = BLOCK.sub(repl, text)
        if new != text and not check:
            md.write_text(new, encoding='utf-8')

    where = 'JDK ' + ' / '.join(sorted(jdk_used)) if jdk_used else '未编译'
    if check:
        if changed:
            print(f'❌ {len(changed)} 处输出与文档不一致（{where}）：')
            for f, ref in changed[:20]:
                print('   -', f.relative_to(ROOT), ref)
            print('   执行 `npm run doctest` 重新生成后提交。')
            return 1
        print(f'✅ doctest 通过：{total} 个代码块，输出与 {where} 实跑一致')
        return 0

    print(f'✅ doctest 写入完成：{total} 个代码块，{len(changed)} 处更新，{where}')
    return 0


if __name__ == '__main__':
    sys.exit(main())
