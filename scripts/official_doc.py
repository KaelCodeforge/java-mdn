#!/usr/bin/env python3
"""Print the official JDK javadoc text for a class or member page (English source).

This is a read-only helper for translators/reviewers: given a compat key like
`java.util.Formatter` or `java.util.HashMap#compute`, it prints the official
javadoc body and tags from the local JDK 8 src.zip. Members that inherit their
documentation are resolved through `declared_in` (and, if needed, by scanning
all documented types from data/*-members.json).

Usage:
  python3 scripts/official_doc.py java.lang.String
  python3 scripts/official_doc.py java.util.HashMap#compute
  python3 scripts/official_doc.py content/java/util/HashMap/compute/index.md
  python3 scripts/official_doc.py --raw java.util.Collection#clear
"""
import argparse
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(Path(__file__).resolve().parent))
from lib import javadoc  # noqa: E402

DATA_FILES = ('lang-members', 'util-members', 'function-members',
              'stream-members', 'lang-later-members')

_SOURCE_HOMES = None


def _source_homes():
    """JDK 8 src.zip 里没有的 JDK 9+ 类型，回退到本机更高版本 JDK 的 src.zip。"""
    global _SOURCE_HOMES
    if _SOURCE_HOMES is None:
        homes = []
        try:
            sys.path.insert(0, str(Path(__file__).resolve().parent))
            import gen_lang
            homes = sorted(gen_lang.jdk_homes(), key=gen_lang.major, reverse=True)
        except Exception:
            pass
        _SOURCE_HOMES = homes
    return _SOURCE_HOMES


def source_of(cls):
    text = javadoc.source_of(cls)
    if text:
        return text
    for home in _source_homes():
        text = javadoc.source_of(cls, home=home)
        if text:
            return text
    return ''


def load_data():
    detail = {}
    for name in DATA_FILES:
        p = ROOT / 'data' / f'{name}.json'
        if not p.exists():
            continue
        data = json.loads(p.read_text(encoding='utf-8'))
        if not isinstance(data, dict):
            continue
        for cls, t in data.items():
            if isinstance(t, dict) and isinstance(t.get('members'), dict):
                for key, m in t['members'].items():
                    if isinstance(m, dict):
                        detail[(cls, m.get('slug') or key)] = m
    return detail


def compat_key_from_arg(arg):
    if not arg.endswith('.md'):
        return arg
    p = Path(arg)
    if not p.is_absolute():
        p = ROOT / p
    text = p.read_text(encoding='utf-8')
    m = re.search(r'^compat:\s*(\S+)', text, re.M)
    if not m:
        raise SystemExit(f'{arg} 没有 compat 外键')
    return m.group(1).strip().strip('"\'')


def find_source_doc(cls, name, params, seen=None):
    """Find the javadoc body for a method in cls, climbing declared_in if needed."""
    seen = seen or set()
    if not cls or cls in seen:
        return None
    seen.add(cls)
    text = source_of(cls)
    if not text:
        return None
    want = javadoc.reflect_key(params or '')
    cands = [(n, k, body) for n, k, body in javadoc.docs_from_source(text) if n == name]
    exact = [b for k, b in ((k, b) for _n, k, b in cands) if k == want]
    if exact:
        return max(exact, key=len)
    if len(cands) == 1:
        return cands[0][2]
    return None


def _data_classes():
    classes = []
    for name in DATA_FILES:
        p = ROOT / 'data' / f'{name}.json'
        if not p.exists():
            continue
        data = json.loads(p.read_text(encoding='utf-8'))
        if isinstance(data, dict):
            classes.extend(cls for cls, t in data.items()
                           if isinstance(t, dict) and isinstance(t.get('members'), dict))
    return classes


def _resolve_type(name, cls, known):
    name = name.strip()
    if not name:
        return None
    name = re.sub(r'<.*', '', name).strip()
    if '.' in name:
        return name
    pkg = cls.rsplit('.', 1)[0] if '.' in cls else ''
    local = f'{pkg}.{name}' if pkg else name
    if source_of(local):
        return local
    lang = f'java.lang.{name}'
    if source_of(lang):
        return lang
    matches = [c for c in known if c.rsplit('.', 1)[-1] == name]
    if matches:
        return sorted(matches, key=len)[0]
    return None


def _parents_of(cls, known):
    """Direct superclass/interfaces parsed from the JDK 8 source declaration."""
    text = source_of(cls)
    if not text:
        return []
    head = re.sub(r'/\*.*?\*/|//[^\n]*', ' ', text, flags=re.S)
    m = re.search(r'\b(?:class|interface)\s+\w+(?:\s*<[^>{}]*>)?\s+([^{]*)\{', head, re.S)
    if not m:
        return []
    tail = m.group(1)
    out = []
    for part in re.split(r'\bextends\b|\bimplements\b', tail):
        for item in part.split(','):
            r = _resolve_type(item, cls, known)
            if r and r != cls and r not in out:
                out.append(r)
    return out


def find_inherited_doc(cls, name, params, known):
    """BFS over the real superclass/interface declaration chain."""
    seen, queue = {cls}, [cls]
    fallback = None
    while queue:
        cur = queue.pop(0)
        doc = find_source_doc(cur, name, params)
        if doc:
            main, _tags = javadoc.split_tags(doc)
            cleaned = re.sub(r'\{@inheritDoc\}|@inheritDoc\b', '', main).strip()
            if re.sub(r'<[^>]+>', '', cleaned).strip():
                return doc
            fallback = fallback or doc
        for parent in _parents_of(cur, known):
            if parent not in seen:
                seen.add(parent)
                queue.append(parent)
    return fallback


def print_doc(label, body, raw=False):
    if not body:
        print(f'[{label}] (no official javadoc found)')
        return
    print(f'===== {label} =====')
    if raw:
        print(body)
        return
    main, tags = javadoc.split_tags(body)
    print('\n'.join(ln.strip() for ln in main.split('\n')).strip())
    for tag in tags:
        print(tag)


def print_class(cls, raw=False):
    text = source_of(cls)
    if text:
        doc = javadoc.class_doc(text)
        if doc:
            print_doc(cls, javadoc.strip_tags(doc), raw=raw)
            return
    # Fall back to recorded facts (useful for JDK 9+ types absent from JDK 8 src.zip)
    for p in (ROOT / 'data').glob('*-members.json'):
        data = json.loads(p.read_text(encoding='utf-8'))
        if isinstance(data, dict) and isinstance(data.get(cls), dict):
            en = data[cls].get('summary_en') or ''
            if en:
                print_doc(cls, en, raw=True)
                return
    print(f'[{cls}] (no official javadoc found)')


def print_member(cls, anchor, detail, raw=False):
    compat = json.loads((ROOT / 'data' / 'compat.json').read_text(encoding='utf-8'))
    entry = compat.get(cls, {})
    members = entry.get('members', {})
    slugs = [sl for sl, cm in members.items()
             if (cm.get('page') or cm.get('slug')) == anchor]
    if not slugs and anchor in members:
        slugs = [anchor]
    if not slugs:
        slugs = [anchor]
    if not slugs:
        print(f'[{cls}#{anchor}] (no compat member found)')
        return
    for sl in slugs:
        cm = members.get(sl, {})
        m = detail.get((cls, sl)) or {}
        name = m.get('name') or cm.get('name') or anchor
        params = m.get('params') if m.get('params') is not None else cm.get('params', '')
        kind = m.get('kind') or cm.get('kind')
        label = f'{cls}#{sl}'
        doc = None
        # Prefer the full source javadoc (keeps @implSpec / @implNote and everything
        # split_tags would otherwise drop). Fall back to recorded facts for later-JDK
        # types without a local source archive.
        if kind == 'field':
            text = source_of(cls)
            if text:
                doc = javadoc.find_field_doc(text, name)
        elif kind == 'nested':
            text = source_of(cls)
            if text:
                doc = javadoc.find_type_doc(text, name)
        else:
            def substantial(body):
                if not body:
                    return False
                main, _tags = javadoc.split_tags(body)
                cleaned = re.sub(r'\{@inheritDoc\}|@inheritDoc\b', '', main).strip()
                return bool(re.sub(r'<[^>]+>', '', cleaned).strip())
            candidates = [cls]
            if m.get('declared_in'):
                candidates.append(m.get('declared_in'))
            for c in candidates:
                cand = find_source_doc(c, name, params)
                if substantial(cand):
                    doc = cand
                    break
                if doc is None and cand:
                    doc = cand
            if not doc or not substantial(doc):
                inherited = find_inherited_doc(cls, name, params, _data_classes())
                if substantial(inherited):
                    doc = inherited
                elif doc is None and inherited:
                    doc = inherited
        if not doc and m.get('summary_en'):
            parts = [m.get('summary_en') or '']
            for pd in (m.get('param_docs') or []):
                if pd.get('doc'):
                    parts.append(f"@param {pd.get('name')} {pd.get('doc')}")
            if m.get('returns'):
                parts.append(f"@return {m.get('returns')}")
            for th in (m.get('throws') or []):
                parts.append(f"@throws {th.get('type')} {th.get('doc')}" if th.get('doc')
                             else f"@throws {th.get('type')}")
            doc = '\n'.join(parts)
        print_doc(label, doc, raw=raw)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('key', help='compat key or page path')
    ap.add_argument('--raw', action='store_true', help='保留 javadoc HTML 标签')
    args = ap.parse_args()
    key = compat_key_from_arg(args.key)
    detail = load_data()
    if '#' in key:
        cls, anchor = key.split('#', 1)
        print_member(cls, anchor, detail, raw=args.raw)
    else:
        print_class(key, raw=args.raw)


if __name__ == '__main__':
    main()
