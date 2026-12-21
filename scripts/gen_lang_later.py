#!/usr/bin/env python3
"""给 java.lang 里 JDK 9 之后新增的类型生成「结构 + javadoc 事实」数据：
data/lang-later-members.json。

数据来源与 gen_pkg.py 相同（反射 + 源码 javadoc），只是 JDK 8 的 rt.jar 里没有这些类型，
改用本机最新 JDK 反射和它的 src.zip。
"""
import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from lib import javadoc  # noqa: E402
import gen_lang  # noqa: E402

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / 'data' / 'lang-later-members.json'

LATER = [
    'java.lang.IllegalCallerException',
    'java.lang.LayerInstantiationException',
    'java.lang.MatchException',
    'java.lang.Module',
    'java.lang.ModuleLayer',
    'java.lang.ProcessHandle',
    'java.lang.Record',
    'java.lang.ScopedValue',
    'java.lang.StackWalker',
    'java.lang.WrongThreadException',
]


def main():
    home = gen_lang.pick(9, highest=True)
    info = javadoc.dump_types(LATER, home=home)
    data = {}
    for fqcn in LATER:
        text = javadoc.source_of(fqcn, home=home)
        t = info[fqcn]
        since = gen_lang.LATER_SINCE.get(fqcn) or (javadoc.since_of(text) if text else None)
        data[fqcn] = {
            'simple': t['simple'],
            'kind': t['kind'],
            'declaration': t['declaration'].replace(' extends Object', ''),
            'since': since,
            'java8': False,
            'summary_en': javadoc.summary_en(javadoc.strip_tags(javadoc.class_doc(text)))
            if text else '',
            'members': javadoc.inherit_member_docs(
                fqcn, javadoc.build_members(t, text, since, home=home) if text else {}, home=home),
        }
    OUT.write_text(json.dumps(dict(sorted(data.items())), ensure_ascii=False, indent=2) + '\n',
                   encoding='utf-8')
    n = sum(len(v['members']) for v in data.values())
    print(f'✅ {OUT.relative_to(ROOT)}：{len(data)} 个类型 / {n} 个成员族')


if __name__ == '__main__':
    main()
