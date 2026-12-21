#!/usr/bin/env python3
"""给任意 java 包生成「结构 + javadoc 事实」数据：data/<包名尾段>-members.json。

做的事：
1. 类型名单：scripts/java/ListTypes.java 扫 rt.jar，只留 public 顶层类型（不靠人肉抄包页）；
2. 成员清单：scripts/java/DumpLang.java 用真实 JDK 8 反射；
3. 每个成员的 @param / @return / @throws / @since：从 JDK 8 自带 src.zip 读 javadoc，不做推测；
4. 成员没写 @since 时继承类级 @since（javadoc 的惯例），但重写的方法要去父类型找：
   ArrayList.forEach 的 @since 写在 Iterable 上，只看本类会得出「1.2 就有」这种错话，
   所以取「类版本」与「父类型版本」里更晚的那个，用 since_inherited / since_from 标出来。

中间留两个洞，都是人工的活：
- 中文说明（summary）留空，由 data/<包名尾段>-zh.json 提供（{"Type": "…", "Type#slug": "…"}）；
- 页面正文与示例不生成，那是 scripts/draft_members.py 起草、人写的事。

用法：
  python3 scripts/gen_pkg.py java.util                      # 整包
  python3 scripts/gen_pkg.py java.util --only Objects,BitSet
  python3 scripts/gen_pkg.py java.util.function             # 子包
  python3 scripts/gen_pkg.py java.util --list               # 只列类型，不落盘
"""
import argparse
import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from lib import javadoc  # noqa: E402

ROOT = Path(__file__).resolve().parent.parent
DATA = ROOT / 'data'


def out_path(pkg):
    return DATA / (pkg.rsplit('.', 1)[-1] + '-members.json')


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('pkg', help='包名，如 java.util')
    ap.add_argument('--only', help='只处理这些类型（逗号分隔的简单名）')
    ap.add_argument('--list', action='store_true', help='只列类型名单')
    ap.add_argument('--fresh', action='store_true', help='丢弃已有数据，只保留本次结果')
    args = ap.parse_args()

    types = javadoc.list_types([args.pkg])
    if args.only:
        want = {x.strip() for x in args.only.split(',') if x.strip()}
        types = [t for t in types if t.rsplit('.', 1)[-1] in want]
        missing = want - {t.rsplit('.', 1)[-1] for t in types}
        if missing:
            raise SystemExit(f'包里没有这些类型：{", ".join(sorted(missing))}')
    if not types:
        raise SystemExit(f'{args.pkg} 里没有公开顶层类型')
    if args.list:
        print('\n'.join(types))
        print(f'共 {len(types)} 个', file=sys.stderr)
        return

    info = javadoc.dump_types(types)
    data = {}
    no_doc = []
    for fqcn in types:
        text = javadoc.source_of(fqcn)
        t = info[fqcn]
        if not text:
            no_doc.append(fqcn)
        since = javadoc.since_of(text) if text else None
        members = javadoc.build_members(t, text, since) if text else {}
        javadoc.inherit_member_docs(fqcn, members)
        data[fqcn] = {
            'simple': t['simple'],
            'kind': t['kind'],
            'declaration': t['declaration'].replace(' extends Object', ''),
            'since': since,
            'java8': True,
            'summary_en': javadoc.summary_en(javadoc.strip_tags(javadoc.class_doc(text)))
            if text else '',
            'members': members,
        }

    path = out_path(args.pkg)
    if not args.fresh and path.exists():
        old = json.loads(path.read_text(encoding='utf-8'))
        old.update(data)
        data = old
    path.write_text(json.dumps(dict(sorted(data.items())), ensure_ascii=False, indent=2) + '\n',
                    encoding='utf-8')

    n_members = sum(len(v['members']) for v in data.values())
    print(f'✅ {path.relative_to(ROOT)}：{len(data)} 个类型 / {n_members} 个成员族')
    bad_since = [k for k, v in data.items() if not v['since']]
    if bad_since:
        print(f'   ⚠️ 拿不到 @since 的类型 {len(bad_since)} 个：{", ".join(bad_since[:8])}')
    if no_doc:
        print(f'   ⚠️ src.zip 里没有源码的类型 {len(no_doc)} 个：{", ".join(no_doc[:8])}')


if __name__ == '__main__':
    main()
