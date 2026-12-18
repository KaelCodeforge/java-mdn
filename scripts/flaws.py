#!/usr/bin/env python3
"""构建期质量检查，等价于 MDN 的「flaws」：把每页缺什么列出来，并写进 flaws.json。

页面粒度是「每个语法一页」，所以有三类页面，各有各的门槛：
- 成品类页：## 描述 / {{Members}} / {{Compat}} + doctest；不能再有成员小节；
- 成员页（<类>/<slug>/index.md）：h1 / ## 描述 / 定义段 / doctest，方法还要把返回值说清楚；
- 骨架页（stub: true）：声明块 / {{Members}} / {{Compat}}，且不允许出现 doctest（正文还没写）。

四类结构守卫：
- 孤儿页：成员页的目录名对不上 compat.json 里的任何成员；
- 孤儿小节：类页里又长出了 `### 名字 {#锚点}`（成员应该各占一页）；
- JDK 8 反射里有、人工清单里缺的成员：真缺口；
- 人工清单标了 java8=true、JDK 8 反射里却没有的成员：版本标注错了。
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
CONTENT = ROOT / 'content'
COMPAT = json.loads((ROOT / 'data' / 'compat.json').read_text(encoding='utf-8'))
LANG = ROOT / 'data' / 'lang-types.json'

CLASS_REQUIRED = ['## 描述', '{{Members', '{{Compat']
STUB_REQUIRED = ['## 语法', '{{Members', '{{Compat']

# 承诺「全部类型都有页面」的包（一个包写完才加进来）：这里的类型缺页就是丢页，报 error；
# 其余包的数据已经齐了、页面还在排队，只报一条汇总，别把真正的错淹掉。
COMPLETE_PACKAGES = {'java.lang', 'java.util', 'java.util.function', 'java.util.stream'}

# 成员小节标题：`### isBlank() {#isBlank}`——拆页之后类页里不该再出现
SECTION_RE = re.compile(r'^### .+? \{#([A-Za-z0-9_\-]+)\}\s*$', re.M)
# 成员页的 h1
H1_RE = re.compile(r'^# (.+)$', re.M)


def frontmatter(text: str) -> dict:
    m = re.match(r'^---\n(.*?)\n---\n', text, re.S)
    if not m:
        return {}
    data = {}
    for line in m.group(1).splitlines():
        if ':' in line:
            k, _, v = line.partition(':')
            data[k.strip()] = v.strip().strip('\'"')
    return data


def resolve(key: str):
    cls, _, member = key.partition('#')
    klass = COMPAT.get(cls)
    if not klass:
        return None
    if not member:
        return klass
    # members 的键是具体重载的 slug（String-char），成员页用的是归并后的目录名
    # （constructors）——找不到时按 page 字段反查
    return klass['members'].get(member) or next(
        (m for m in klass['members'].values() if m.get('page') == member), None)


def class_dir(cls: str) -> Path:
    """java.lang.String -> content/java/lang/String"""
    return CONTENT.joinpath(*cls.split('.'))


def anchor_of(m: dict) -> str:
    """成员在类页里的锚点：合并页（一组重载共用一个页面）用页面 slug"""
    return m.get('page') or m['slug']


def member_dir(cls: str, slug: str) -> Path:
    """java.lang.String + charAt -> content/java/lang/String/charAt"""
    return class_dir(cls) / slug


FENCE_RE = re.compile(r'```.*?```', re.S)
# 版本事实只有一个出口：{{Compat}} 生成的兼容表。正文一提到「Java 8 里没有」「JDK 21 起」
# 就会和表重复、迟早对不上（chars 曾写成「Java 8 起才有」），也不再单独介绍版本差异。
VERSION_PROSE_RE = re.compile(r'(?:Java|JDK)\s*\d+(?:\.\d+)*')


def check_version_prose(rel, text, issues):
    """正文（代码块以外）不许出现版本话术，兼容性交给兼容表表达。"""
    body = FENCE_RE.sub('', text)
    hit = VERSION_PROSE_RE.search(body)
    if hit:
        line = body[:hit.start()].count('\n') + 1
        issues.append((rel, 'error',
                       f'正文别写版本话术（{hit.group(0)}，第 {line} 行）：'
                       '版本事实只由「## 版本兼容性」的兼容表表达'))


def check_section(rel, title, text, issues, generated=False):
    """一个成员页：要有定义段、真实跑过的示例，还要把返回值说清楚"""
    prose = [ln for ln in text.split('\n')
             if ln.strip() and not ln.startswith('```') and not ln.startswith('<!--')]
    if not prose:
        issues.append((rel, 'error', '成员页没有定义段'))
    if '## 描述' not in text:
        issues.append((rel, 'error', '成员页缺「## 描述」：定义和说明要归入描述，不能和返回值混写'))
    # 返回值口径：方法是「返回值」，字段是「字段值」——两套词不能串用
    sig = re.search(r'```java\n(.*?)\n```', text, re.S)
    sig = sig.group(1) if sig else ''
    is_ctor = title.endswith('(...)')
    is_field = not title.endswith(')')
    # 字段用严格口径（出现「返回值」就是串词）；方法用宽松口径（「**返回**：…」也算写了）
    has_ret = '## 返回值' in text or '**返回值**' in text
    said_ret = has_ret or '## 返回' in text or '**返回' in text
    is_void = bool(re.search(r'\bvoid\s+\w+\s*\(', sig))
    if is_field and has_ret:
        issues.append((rel, 'error', '字段没有返回值：这段要写「字段值」或直接描述，别用「返回值」'))
    elif not is_field and not is_ctor and not is_void and sig and not said_ret:
        issues.append((rel, 'error', '方法页没写返回值：加一节「## 返回值」，把边界和是否返回原对象说清楚'))
    # 流水线生成的页面（generated: true）还没有手写示例，但必须显式标出来；
    # 手写页照样要求一个真跑过的示例（generated 由调用方从完整 frontmatter 传进来）
    if '<!-- doctest' not in text:
        if not generated:
            issues.append((rel, 'error', '成员页没有 doctest 代码块'))
        elif '<!-- 示例待补 -->' not in text:
            issues.append((rel, 'error', '生成的成员页要写 <!-- 示例待补 -->，别让人以为漏了示例'))
    elif re.search(r'<!-- doctest [^>]+-->\s*```(java|text)\s*```', text):
        issues.append((rel, 'error', 'doctest 块是空的，先跑 npm run doctest'))

    if '## 版本兼容性' not in text or '{{Compat' not in text:
        issues.append((rel, 'error', '成员页缺版本表：加一节「## 版本兼容性」+ {{Compat 类#成员}}'))


def check_member_page(rel, text, issues):
    """成员页除了正文，还要有一个不带参数列表的 h1（面包屑和左栏靠它对齐）"""
    m = H1_RE.search(text)
    if not m:
        issues.append((rel, 'error', '成员页没有 h1 标题'))
        return
    title = m.group(1).strip()
    if '(' in title and not title.endswith('()') and not title.endswith('(...)'):
        issues.append((rel, 'error', f'h1 不能带参数列表：{title}'))
    check_version_prose(rel, text[m.end():], issues)
    check_section(rel, title, text[m.end():], issues,
                  frontmatter(text).get('generated') == 'true')


def check_class_page(rel, text, stub, cls, issues):
    if stub:
        for need in STUB_REQUIRED:
            if need not in text:
                issues.append((rel, 'error', f'骨架页缺少「{need}」'))
        if '```java' not in text:
            issues.append((rel, 'error', '骨架页缺少类型声明代码块'))
        if '<!-- doctest' in text:
            issues.append((rel, 'error', '骨架页不该有 doctest：要么补正文并去掉 stub，要么别放示例'))
        check_version_prose(rel, text, issues)
        return 0

    for need in CLASS_REQUIRED:
        if need not in text:
            issues.append((rel, 'error', f'类页缺少「{need}」'))
    check_version_prose(rel, text, issues)
    # 类页不再强制 doctest：示例跟着成员走，那才是读者真正要抄的代码
    if re.search(r'<!-- doctest [^>]+-->\s*```(java|text)\s*```', text):
        issues.append((rel, 'error', 'doctest 块是空的，先跑 npm run doctest'))

    # 成员已经各占一页；类页里再长出成员小节，就等于同一个语法有两个地址
    for m in SECTION_RE.finditer(text):
        issues.append((f'{rel}#{m.group(1)}', 'error',
                       '类页里还有成员小节：成员应该各占一页（<类>/<slug>/index.md）'))


def check_orphans(issues):
    """类目录下的每个成员子目录都要对得上 compat.json，否则左栏和成员一览都链不到它。"""
    java = CONTENT / 'java'
    if not java.is_dir():
        return
    # 散落的 .md（不是任何页的 index.md）一律当孤儿
    for md in sorted(java.rglob('*.md')):
        if md.name != 'index.md':
            issues.append((md.relative_to(CONTENT).as_posix(), 'error',
                           '孤儿页：页面统一用 <目录>/index.md，这样 URL 才带尾斜杠'))
    for cls, klass in COMPAT.items():
        d = class_dir(cls)
        if not d.is_dir():
            continue
        known = {anchor_of(m) for m in klass['members'].values()}
        for sub in sorted(p for p in d.iterdir() if p.is_dir()):
            if not (sub / 'index.md').exists():
                continue
            if sub.name in known:
                continue
            issues.append(((sub / 'index.md').relative_to(CONTENT).as_posix(), 'error',
                           f'孤儿页：compat.json 的 {cls} 里没有 {sub.name} 这个成员'))


def check_reflection(warnings, issues):
    """人工清单与 JDK 8 反射互校：缺口要报错，版本标注也要对得上。"""
    if not LANG.exists():
        warnings.append('data/lang-types.json 缺失，跳过反射交叉校验（先跑 npm run lang）')
        return
    types = json.loads(LANG.read_text(encoding='utf-8'))
    for cls, klass in COMPAT.items():
        refl_type = types.get(cls)
        if not refl_type:
            continue
        declared = {m['name'] for m in refl_type['members']}
        # 可用性：声明在类上的 + 从父类型继承来的（default 方法在 declare 里看不见，
        # 例如 String.chars() 是 CharSequence 的 default 方法）
        # protected 清单单独给出：Object.clone/finalize 这类「给子类覆写的契约」
        # 不在 public 成员里，但文档要写，不能当成标注错
        visible = (set(refl_type.get('visible') or [])
                   | set(refl_type.get('protected') or [])
                   | declared)
        hand = {m['name'] for m in klass['members'].values()}
        for name in sorted(declared - hand):
            issues.append((cls, 'error', f'JDK 8 反射有这个成员、人工清单里没有：{name}'))
        for name in sorted(hand - visible):
            wrong = [s for s, m in klass['members'].items() if m['name'] == name and m['java8']]
            if wrong:
                issues.append((f'{cls}#{wrong[0]}', 'error',
                               f'{name} 在 JDK 8 里不存在，却标成了 java8=true'))


def main() -> int:
    issues, warnings = [], []
    hand, stub = [], []
    written: dict[str, tuple[int, int]] = {}

    for md in sorted(CONTENT.rglob('*.md')):
        text = md.read_text(encoding='utf-8')
        fm = frontmatter(text)
        rel = md.relative_to(CONTENT).as_posix()
        key = fm.get('compat')
        if not key:
            continue                       # 非 API 页（首页、包索引、版本页）不查

        # 全部页面都用 <目录>/index.md；带 # 的是成员页，不带的是类页
        if md.name != 'index.md':
            continue                       # 由 check_orphans 统一报
        if not resolve(key):
            issues.append((rel, 'error', f'compat 外键无法解析：{key}'))
            continue
        if '#' in key:
            check_member_page(rel, text, issues)
            continue
        is_stub = bool(fm.get('stub'))
        (stub if is_stub else hand).append(key)
        check_class_page(rel, text, is_stub, key, issues)
        # 覆盖按成员算：合并页的多个重载共用一个目录，目录在就等于这一组写完了
        covered = sum(1 for m in COMPAT[key]['members'].values()
                      if (member_dir(key, anchor_of(m)) / 'index.md').exists())
        written[key] = (covered, len(COMPAT[key]['members']))

    # 类型覆盖：已完成包的类缺页就是丢页；未完成的包按包汇总一句
    types_missing = [cls for cls in COMPAT if not (class_dir(cls) / 'index.md').exists()]
    pending = {}
    for cls in types_missing:
        pkg = cls.rsplit('.', 1)[0]
        if pkg in COMPLETE_PACKAGES:
            issues.append((cls, 'error', 'compat.json 里有这个类，但没有 content/<类>/index.md'))
        else:
            pending[pkg] = pending.get(pkg, 0) + 1
    for pkg, n in sorted(pending.items()):
        warnings.append(f'{pkg}：数据已齐，还差 {n} 个类型的页面')

    check_orphans(issues)
    check_reflection(warnings, issues)

    report = {
        'classPages': {'handwritten': len(hand), 'stub': len(stub)},
        'types': {'pages': len(COMPAT) - len(types_missing), 'total': len(COMPAT)},
        'memberSections': {cls: {'written': w, 'total': t}
                           for cls, (w, t) in written.items() if w or t},
        'issues': [{'file': f, 'level': l, 'message': m} for f, l, m in issues],
        'warnings': warnings,
    }
    (ROOT / 'flaws.json').write_text(json.dumps(report, ensure_ascii=False, indent=2) + '\n',
                                     encoding='utf-8')

    done = sum(w for w, _ in written.values())
    total = sum(t for _, t in written.values())
    started = [f'{cls.split(".")[-1]} {w}/{t}' for cls, (w, t) in written.items() if w]
    print(f'类页 {len(hand) + len(stub)} 篇（手写 {len(hand)} / 骨架 {len(stub)}）'
          f' | 类型覆盖 {len(COMPAT) - len(types_missing)}/{len(COMPAT)}'
          f' | 成员正文 {done}/{total}'
          + (f'（{"、".join(started)}）' if started else ''))
    print(f'问题 {len(issues)} 条' + (f'，提醒 {len(warnings)} 条' if warnings else ''))
    for f, level, msg in issues:
        print(f'  [{level}] {f}: {msg}')
    for w in warnings:
        print(f'  [warn] {w}')

    return 1 if any(l == 'error' for _, l, _ in issues) else 0


if __name__ == '__main__':
    sys.exit(main())
