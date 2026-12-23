#!/usr/bin/env python3
"""给四个已完成包里 JDK 9 之后新增的类型生成「结构 + javadoc 事实」数据。

数据来源与 gen_pkg.py 相同（反射 + 源码 javadoc），只是 JDK 8 的 rt.jar 里没有这些类型，
改用本机最高版本 JDK（当前需要 JDK 25：java.lang.IO 与预览 API java.lang.StableValue 都在里面）
反射和它的 src.zip。预览 API 需要给 JVM 加 --enable-preview 才能加载，这里统一加上。

输出按所属数据文件分组：
- data/lang-later-members.json    java.lang 的 JDK 9+ 类型（兼容 gen_lang_later.py 的旧文件名）
- data/util-later-members.json    java.util 的 JDK 9+ 类型
- data/stream-later-members.json  java.util.stream 的 JDK 9+ 类型
"""
import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from lib import javadoc  # noqa: E402
import gen_lang  # noqa: E402

ROOT = Path(__file__).resolve().parent.parent
DATA = ROOT / 'data'

GROUPS = {
    'lang-later-members.json': [
        'java.lang.IllegalCallerException',
        'java.lang.IO',
        'java.lang.LayerInstantiationException',
        'java.lang.MatchException',
        'java.lang.Module',
        'java.lang.ModuleLayer',
        'java.lang.ProcessHandle',
        'java.lang.Record',
        'java.lang.ScopedValue',
        'java.lang.StableValue',
        'java.lang.StackWalker',
        'java.lang.WrongThreadException',
    ],
    'util-later-members.json': [
        'java.util.HexFormat',
        'java.util.SequencedCollection',
        'java.util.SequencedMap',
        'java.util.SequencedSet',
    ],
    'stream-later-members.json': [
        'java.util.stream.Gatherer',
        'java.util.stream.Gatherers',
    ],
}

LATER_SINCE = {
    'java.lang.IO': '25',
    'java.lang.StableValue': '25',
    'java.util.HexFormat': '17',
    'java.util.SequencedCollection': '21',
    'java.util.SequencedMap': '21',
    'java.util.SequencedSet': '21',
    'java.util.stream.Gatherer': '24',
    'java.util.stream.Gatherers': '24',
}


def main():
    home = gen_lang.pick(9, highest=True)
    if gen_lang.major(home) < 25:
        raise SystemExit(f'需要 JDK 25（最高找到的是 {home}），才能反射 IO / StableValue')
    # 已有条目一律保留：JDK 小版本更新会改写同一类型的 javadoc 文本（ScopedValue 定稿后
    # 整段换过），重算会让已发布页面的数据跟着漂。这里只补数据文件里还没有的类型。
    pending = {}
    for filename, classes in GROUPS.items():
        out = DATA / filename
        existing = json.loads(out.read_text(encoding='utf-8')) if out.exists() else {}
        todo = [fqcn for fqcn in classes if fqcn not in existing]
        if todo:
            pending[filename] = (out, existing, todo)
    if not pending:
        print('✅ 所有 later 类型都已有数据，无需更新')
        return
    names = [fqcn for _out, _existing, todo in pending.values() for fqcn in todo]
    info = javadoc.dump_types(names, home=home, preview=True)
    for filename, (out, existing, todo) in pending.items():
        data = dict(existing)
        for fqcn in todo:
            text = javadoc.source_of(fqcn, home=home)
            t = info[fqcn]
            since = LATER_SINCE.get(fqcn) or (javadoc.since_of(text) if text else None)
            data[fqcn] = {
                'simple': t['simple'],
                'kind': t['kind'],
                'declaration': t['declaration'].replace(' extends Object', ''),
                'since': since,
                'java8': False,
                'summary_en': javadoc.summary_en(javadoc.strip_tags(javadoc.class_doc(text)))
                if text else '',
                'members': javadoc.inherit_member_docs(
                    fqcn, javadoc.build_members(t, text, since, home=home) if text else {},
                    home=home),
            }
        out.write_text(json.dumps(dict(sorted(data.items())), ensure_ascii=False, indent=2) + '\n',
                       encoding='utf-8')
        n = sum(len(v['members']) for v in data.values())
        print(f'✅ {out.relative_to(ROOT)}：{len(data)} 个类型 / {n} 个成员族（本次新增 {len(todo)} 个）')


if __name__ == '__main__':
    main()
