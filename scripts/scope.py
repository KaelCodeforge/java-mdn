#!/usr/bin/env python3
"""以 JDK 25 LTS 为基线，盘一份「标准库类型宇宙 vs 本站已收录」的覆盖清单：
data/scope.json。

不靠人肉抄名单，全部来自真实 JDK：
1. 范围（有哪些包）—— content/java/index.md「## 包清单」表格里的 java.* 包；
2. 每个包的公开顶层类型 —— scripts/java/ListJrt.java 遍历 JDK 25 的 jrt 文件系统 + 反射；
3. 本站已收录的类型 —— data/compat.json 的键。

输出里每个包给出 total（基线里有多少个公开类型）、covered（本站已收录且在基线里）、
legacy（本站收录但基线里已经移除，例如 Compiler）、missing（基线里有、本站还没写的）。
首页的 {{Scope}} 宏读的就是这份文件，所以覆盖进度不会和事实脱节。

JDK 25 的定位顺序：环境变量 JAVA25_HOME → 本机各 JDK 里主版本号等于 25 的那个。
（只是生成数据时需要；CI 只校验 data/scope.json 与提交版本一致。）

用法：python3 scripts/scope.py
"""
import json
import os
import re
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / 'scripts'))
import gen_lang  # noqa: E402

BASELINE = 25
PAGE = ROOT / 'content' / 'java' / 'index.md'
OUT = ROOT / 'data' / 'scope.json'
LISTER = ROOT / 'scripts' / 'java' / 'ListJrt.java'


def listed_packages():
    """包索引页「## 包清单」里出现的全部 java.* 包（带不带链接都算），保持页面顺序。"""
    pkgs = []
    in_section = False
    for line in PAGE.read_text(encoding='utf-8').split('\n'):
        if re.match(r'^##\s+', line):
            in_section = line.strip() == '## 包清单'
            continue
        if not in_section:
            continue
        m = re.match(r'^\|\s*(?:\[`([\w.]+)`\]\([^)]+\)|`([\w.]+)`)\s*\|', line)
        if m:
            name = m.group(1) or m.group(2)
            if name.startswith('java.') and name not in pkgs:
                pkgs.append(name)
    return pkgs


def baseline_home():
    env = os.environ.get('JAVA25_HOME')
    if env and (Path(env) / 'bin' / 'java').exists():
        return Path(env)
    for home in gen_lang.jdk_homes():
        if gen_lang.major(home) == BASELINE:
            return home
    raise SystemExit(f'找不到 JDK {BASELINE}，请设置 JAVA25_HOME 指向 JDK {BASELINE} 的安装目录')


def baseline_types(home, pkgs):
    res = subprocess.run([str(home / 'bin' / 'java'), str(LISTER), ','.join(pkgs)],
                         capture_output=True, text=True)
    if res.returncode != 0:
        raise SystemExit('ListJrt 失败：\n' + res.stderr)
    return [line.strip() for line in res.stdout.splitlines() if line.strip()]


def main():
    pkgs = listed_packages()
    compat = json.load(open(ROOT / 'data' / 'compat.json', encoding='utf-8'))
    have = set(compat)
    jdk = set(baseline_types(baseline_home(), pkgs))

    packages = {}
    types_total = types_covered = types_legacy = 0
    pkg_covered = 0
    missing_all = []
    for pkg in pkgs:
        prefix = pkg + '.'
        # 只看本包的直接成员，别把子包（java.util.function / java.util.random）混进来
        base = sorted(t for t in jdk if t.startswith(prefix) and '.' not in t[len(prefix):])
        mine = sorted(t for t in have if t.startswith(prefix) and '.' not in t[len(prefix):])
        covered = [t for t in mine if t in jdk]
        legacy = [t for t in mine if t not in jdk]
        missing = [t for t in base if t not in have]
        entry = {
            'total': len(base),
            'covered': len(covered),
            'legacy': len(legacy),
            'missing': missing,
        }
        packages[pkg] = entry
        types_total += len(base)
        types_covered += len(covered)
        types_legacy += len(legacy)
        if covered:
            pkg_covered += 1
            missing_all += missing

    d = {
        'baseline': BASELINE,
        'generated_by': 'scripts/scope.py',
        'packages': packages,
        'summary': {
            'packages': len(pkgs),
            'packages_covered': pkg_covered,
            'types_total': types_total,
            'types_covered': types_covered,
            'types_legacy': types_legacy,
            'types_missing_in_covered': len(missing_all),
        },
    }
    OUT.write_text(json.dumps(d, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
    s = d['summary']
    print(f"✅ {OUT.relative_to(ROOT)}：基线 JDK {BASELINE}，{s['packages']} 个包 / {s['types_total']} 个公开类型；"
          f"已覆盖 {s['packages_covered']} 个包 / {s['types_covered']} 个类型"
          f"（另有 {s['types_legacy']} 个已在后续版本移除），已覆盖包内还差 {s['types_missing_in_covered']} 个")
    for t in missing_all:
        print('   待补:', t)


if __name__ == '__main__':
    main()
