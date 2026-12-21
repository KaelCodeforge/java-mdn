import fs from 'node:fs'
import path from 'node:path'
import type MarkdownIt from 'markdown-it'
import {
  CONTENT_DIR,
  KIND_GROUPS,
  ROOT,
  classBase,
  compat,
  groupsOf,
  hasClassPage,
  hasPage,
  indexAnchor,
  kindLabel,
  klass as compatClass,
  label,
  memberUrl,
  membersOf,
  signature,
  simpleName,
  type CompatEntry,
} from '../lib/compat'

/**
 * 构建期宏，版式对齐 MDN 的参考页：
 *  - {{Compat key}}       兼容性表格（MDN 的「浏览器兼容性」，这里换成 JDK 版本，列出全部的版本）
 *  - {{MemberCompat cls}} 整个类的全部成员一行一条的版本表（类页上的一屏总览）
 *  - {{Members cls}}      类页的成员一览，MDN 用定义列表（名称 + 一句说明）
 *  - {{Jref key}}         行内跳转到某个成员小节
 *
 * 正文里只有占位符，真实 HTML 在**构建时**生成，产物零运行时依赖。
 * 数据与「显示名规则」都在 .vitepress/lib/compat.ts，和左栏共用同一份。
 */

// 宏产出的是原始 HTML，VitePress 只会给 markdown 链接补 base，所以这里自己拼
const BASE = (process.env.BASE_PATH || '/').replace(/\/?$/, '/')
const href = (p: string) => BASE + p.replace(/^\//, '')
// JDK 所有正式发行版，兼容表逐列列出（1.8 之后官方改用 8/9/… 编号，所以从 8 起不再带 1.）
const VERSIONS = [
  '1.0', '1.1', '1.2', '1.3', '1.4', '1.5', '1.6', '1.7',
  '8', '9', '10', '11', '12', '13', '14', '15', '16', '17', '18', '19', '20',
  '21', '22', '23', '24', '25',
]

function lookup(key: string): CompatEntry & { cls: string } {
  const [cls, member] = key.trim().split('#')
  const klass = compat()[cls]
  if (!klass) throw new Error(`[macro] compat.json 里没有类：${cls}`)
  if (!member) return { ...klass, cls }
  // 必须用 hasOwn：成员名叫 toString / constructor 时，普通下标会命中 Object.prototype
  // 上的同名函数（真值），绕过下面的重载回退，最后 spread 出 slug/page 全空的假条目
  let m = Object.hasOwn(klass.members, member) ? klass.members[member] : undefined
  if (!m) {
    // 重载方法的键带参数后缀（如 replace-char-char），正文里只写方法名时取第一个可用的重载
    const sameName = (Object.values<CompatEntry>(klass.members) as CompatEntry[]).filter(
      (e) => e.name === member
    )
    if (!sameName.length) throw new Error(`[macro] ${cls} 没有成员：${member}`)
    m = sameName.find((e) => e.java8) || sameName[0]
  }
  // 整个类被移除或标为废弃时，成员自然也跟着不可用 / 过时（SecurityManager 下的方法都标「已废弃」）
  return {
    ...m,
    removed: !!m.removed || !!klass.removed,
    deprecated: !!m.deprecated || !!klass.deprecated,
    cls,
  }
}

/** 版本号比较用：[1, 8] / [21, 0] */
function vtuple(v: string): [number, number] {
  const parts = v.split('.')
  return parts.length > 1 ? [Number(parts[0]), Number(parts[1])] : [Number(parts[0]), 0]
}

function supported(since: string | null, version: string) {
  if (!since) return 'unknown'
  const [a1, a2] = vtuple(since)
  const [b1, b2] = vtuple(version)
  return a1 < b1 || (a1 === b1 && a2 <= b2) ? 'yes' : 'no'
}


function esc(s: string) {
  return s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;')
}

/** 兼容表：逐列列出每个 JDK 版本的支持情况 */
function renderCompat(arg: string) {
  const keys = arg.split(',').map((k) => k.trim()).filter(Boolean)
  if (!keys.length) return ''      // 没有成员的标记注解：空的 MemberCompat 不渲染任何表格
  const entries = keys.map((k) => lookup(k)).filter(Boolean) as CompatEntry[]

  const CELL: Record<string, string> = {
    yes: '<td class="yes">✓</td>',
    no: '<td class="no">—</td>',
    unknown: '<td class="unk">?</td>',
  }

  const rows = entries
    .map((e) => {
      const cells = VERSIONS.map((v) => CELL[supported(e.since, v)]).join('')
      const status = e.removed
        ? '<span class="badge badge--removed">已删除</span>'
        : e.deprecated
          ? '<span class="badge badge--deprecated">已废弃</span>'
          : ''
      return `<tr><td><code>${esc(signature(e))}</code>${status}</td>${cells}</tr>`
    })
    .join('')

  const note = entries.length === 1 && entries[0]?.since
    ? ` &nbsp;·&nbsp; 首次提供：JDK ${entries[0].since}`
    : ''

  const head = VERSIONS.map((v) => `<th>${v}</th>`).join('')

  return `
<div class="compat-scroll">
<table class="compat-table">
<thead><tr><th>成员</th>${head}</tr></thead>
<tbody>${rows}</tbody>
</table>
</div>
<p class="compat-legend">✓ 可用 &nbsp;·&nbsp; — 尚未提供${note}</p>
`
}

/** 类页的成员一览：MDN 用「名称 + 一句说明」的定义列表；合并页（重载）只占一行。
 *  分组标题用 h3，右侧「在本页」只到 h2，不会被 96 个成员撞满。 */
function renderMembers(cls: string) {
  const out: string[] = []
  for (const [kind, , groupId] of KIND_GROUPS) {
    const rows = groupsOf(cls, kind)
    if (!rows.length) continue
    const groupLabel = kindLabel(cls, kind)
    if (!out.length) out.push('\n<h2 class="api-index" id="api-index">成员一览</h2>')
    out.push(`\n<h3 class="api-group" id="${indexAnchor(groupId)}">${groupLabel}</h3>\n<dl class="api-list">`)
    for (const { group, primary } of rows) {
      const classRemoved = !!compat()[cls].removed
      const classDeprecated = !!compat()[cls].deprecated
      const removedFlags = group.map((g) => !!g.removed || classRemoved)
      const deprecatedFlags = group.map((g) => !!g.deprecated || classDeprecated)
      const allRemoved = removedFlags.every(Boolean)
      const allDeprecated = deprecatedFlags.every(Boolean)
      const noneJava8 = group.every((g) => !g.java8)
      const onlyProtected = group.every((g) => g.protected)
      const since = group.find((g) => g.since)?.since
      const badges: string[] = []
      // protected 先说：它决定了「谁能调」，比版本信息更靠前
      if (onlyProtected) badges.push(' <span class="badge badge--warn">protected</span>')
      // 只有整组状态一致时才打徽标；部分重载废弃/删除的情况在成员页正文中写明
      if (allRemoved) badges.push(' <span class="badge badge--removed">已删除</span>')
      else if (allDeprecated) badges.push(' <span class="badge badge--deprecated">已废弃</span>')
      if (noneJava8) {
        badges.push(` <span class="badge badge--warn">${since ? `Java ${since} 起` : 'Java 8 不可用'}</span>`)
      }
      const badge = badges.join('')
      const dt = hasPage(cls, primary)
        ? `<dt><a href="${href(memberUrl(cls, primary))}"><code>${esc(label(primary, cls))}</code></a>${badge}</dt>`
        : `<dt><code>${esc(label(primary, cls))}</code>${badge} <span class="badge badge--todo">待写</span></dt>`
      // 自动生成的类型只有签名没有中文说明。合并页列出全部完整签名（说明合并了哪些重载），
      // 单条成员只在带参数时补上签名（零参方法 dt 已经写全，不再重复一行）。
      const desc = primary.pageSummary || primary.summary
      let note = ''
      if (desc) {
        note = esc(desc)
      } else if (group.length > 1) {
        note = group.map((g) => `<code>${esc(g.title)}</code>`).join('、')
      } else if (primary.params) {
        note = `<code>${esc(primary.title)}</code>`
      }
      out.push(note ? `${dt}\n<dd>${note}</dd>` : dt)
    }
    out.push('</dl>\n')
  }
  return out.join('\n')
}

/** 首页的四个数字：全部按文件数在构建时数出来，省得手写一串会漂的常量。
 *  「类型页面」= 已有类页的类型数；「已写成员」= 已有成员页的成员族数；
 *  「真实运行示例」= 正文里的 doctest 块数（每块都是一段编译运行过的代码）。 */
function renderStats() {
  let types = 0
  let written = 0
  for (const cls of Object.keys(compat())) {
    if (!hasClassPage(cls)) continue
    types += 1
    const seen = new Set<string>()
    for (const m of Object.values(compat()[cls].members)) {
      const anchor = m.page || m.slug
      if (seen.has(anchor)) continue
      seen.add(anchor)
      if (hasPage(cls, m)) written += 1
    }
  }
  let snippets = 0
  const walk = (dir: string) => {
    for (const e of fs.readdirSync(dir, { withFileTypes: true })) {
      const full = path.join(dir, e.name)
      if (e.isDirectory()) walk(full)
      else if (e.name.endsWith('.md')) {
        snippets += (fs.readFileSync(full, 'utf8').match(/<!--\s*doctest\s/g) || []).length
      }
    }
  }
  walk(CONTENT_DIR)
  return [
    '<div class="home-stats">',
    `  <div><b>${types}</b><span>类型页面</span></div>`,
    `  <div><b>${written}</b><span>已写成员</span></div>`,
    `  <div><b>${snippets}</b><span>真实运行示例</span></div>`,
    '  <div><b>26</b><span>版本兼容列</span></div>',
    '</div>',
  ].join('\n')
}

/** 首页的覆盖进度：数据来自 scripts/scope.py 对真实 JDK 25 的盘点（data/scope.json）。
 *  只摆事实——已覆盖几个包、基线里共多少类型、还差哪些——不做「即将上线」之类的承诺。 */
function renderScope() {
  const scope = JSON.parse(fs.readFileSync(path.join(ROOT, 'data', 'scope.json'), 'utf8'))
  const s = scope.summary
  const rows: string[] = []
  for (const [pkg, info] of Object.entries<any>(scope.packages)) {
    if (!info.covered) continue
    const missing = info.missing.length
      ? info.missing
          .map((t: string) => `<code>${esc(simpleName(t))}</code>`)
          .join('、') + `（${info.missing.length}）`
      : '无'
    const legacy = info.legacy ? `<span class="scope-legacy">另有 ${info.legacy} 个已在后续版本移除</span>` : ''
    rows.push(
      `<tr><td><a href="${href('/' + pkg.split('.').join('/') + '/')}"><code>${esc(pkg)}</code></a></td>` +
        `<td>${info.covered}</td><td>${info.total}</td><td>${missing}</td><td>${legacy}</td></tr>`
    )
  }
  const rest = s.packages - s.packages_covered
  return [
    '<div class="scope">',
    `  <p class="scope-summary">基线 <b>JDK ${scope.baseline}</b>：标准库共 <b>${s.packages}</b> 个包、<b>${s.types_total}</b> 个公开类型；` +
      `本站已覆盖 <b>${s.packages_covered}</b> 个包、<b>${s.types_covered}</b> 个类型，` +
      `其余 ${rest} 个包尚未开始，已覆盖包内还差 <b>${s.types_missing_in_covered}</b> 个 JDK 9 之后新增的类型。</p>`,
    '  <table class="scope-table">',
    '    <thead><tr><th>包</th><th>已收录</th><th>基线类型数</th><th>基线里待补</th><th>备注</th></tr></thead>',
    '    <tbody>',
    ...rows.map((r) => '      ' + r),
    '    </tbody>',
    '  </table>',
    '</div>',
  ].join('\n')
}

/** 类页的成员版本总表：成员各自成页后每页有自己的 {{Compat}}，这一张是类页上的总览，
 *  一行一个重载，按分组顺序（合并页的多个重载也分行列出） */
function renderMemberCompat(cls: string) {
  const keys: string[] = []
  for (const [kind] of KIND_GROUPS) {
    for (const m of membersOf(cls, kind)) keys.push(`${cls}#${m.slug}`)
  }
  return renderCompat(keys.join(','))
}

function renderJref(key: string) {
  const e = lookup(key)
  // 不带 #成员 时引用的是类型本身：链到类页，别走成员页的 slug 逻辑
  if (!e.slug) {
    const simple = simpleName(e.cls)
    return hasClassPage(e.cls)
      ? `<a href="${href(classBase(e.cls))}"><code>${esc(simple)}</code></a>`
      : `<code>${esc(simple)}</code>`
  }
  const shown = label(e, e.cls)
  return hasPage(e.cls, e)
    ? `<a href="${href(memberUrl(e.cls, e))}"><code>${esc(shown)}</code></a>`
    : `<code>${esc(shown)}</code> <span class="badge badge--todo">待写</span>`
}

/** 目录下是否已有 index.md：java/lang → content/java/lang/index.md */
function hasIndexPage(parts: string[]) {
  return fs.existsSync(path.join(CONTENT_DIR, ...parts, 'index.md'))
}

/**
 * MDN 参考页顶部的面包屑，一级目录一格：参考 / java / lang / String / equals
 * 每一格都是上一级页面，父页面存在才做成链接，最后一格（当前页）永远是纯文本。
 */
function breadcrumbs(relPath: string) {
  const parts = relPath.replace(/\.md$/, '').split('/')
  if (parts[parts.length - 1] === 'index') parts.pop()
  // 只有文档树的 java/ 下才加面包屑，首页等不参与
  if (parts[0] !== 'java' || parts.length === 0) return ''

  const sep = '<span class="sep">/</span>'
  const crumbs = [`<a href="${href('/')}">参考</a>`]
  parts.forEach((seg, i) => {
    const dirs = parts.slice(0, i + 1)
    const isCurrent = i === parts.length - 1
    // -nested 是目录里为避开大小写冲突加的内部后缀，面包屑显示回原始类型名
    const shown = seg.endsWith('-nested') ? seg.slice(0, -'-nested'.length) : seg
    crumbs.push(
      !isCurrent && hasIndexPage(dirs)
        ? `<a href="${href(dirs.join('/') + '/')}">${shown}</a>`
        : `<span>${shown}</span>`
    )
  })
  return `<nav class="crumbs">${crumbs.join(sep)}</nav>\n\n`
}

/** 包 → 所在的 JDK 模块，拼官方文档 URL 用；不认识的按 java.base 处理 */
const MODULE_OF: ReadonlyArray<readonly [string, string]> = [
  ['java.sql', 'java.sql'],
  ['java.rmi', 'java.rmi'],
  ['java.awt', 'java.desktop'],
  ['java.applet', 'java.desktop'],
  ['java.beans', 'java.desktop'],
  ['java.management', 'java.management'],
  ['java.naming', 'java.naming'],
  ['java.instrument', 'java.instrument'],
  ['java.logging', 'java.logging'],
  ['java.prefs', 'java.prefs'],
  ['java.xml', 'java.xml'],
]

/** 官方 javadoc 的类页地址：已在后续版本移除的类（Compiler 等）回落到 JDK 8 文档 */
function officialDocUrl(cls: string): string {
  const pkg = cls.slice(0, cls.lastIndexOf('.'))
  const rel = cls.split('.').join('/') + '.html'
  if (compatClass(cls).removed) return `https://docs.oracle.com/javase/8/docs/api/${rel}`
  const module = MODULE_OF.find(([p]) => cls === p || cls.startsWith(p + '.'))?.[1] ?? 'java.base'
  return `https://docs.oracle.com/en/java/javase/25/docs/api/${module}/${rel}`
}

/** content 相对路径 → 所属类型（取能对上 compat.json 的最长前缀，和左栏同一口径） */
function classOfRel(rel: string): string | null {
  const segs = rel.replace(/\.md$/, '').split('/')
  if (segs[segs.length - 1] === 'index') segs.pop()
  if (segs[0] !== 'java') return null
  for (let n = segs.length; n >= 2; n--) {
    const cls = segs.slice(0, n).join('.')
    if (compat()[cls]) return cls
  }
  return null
}

const ISSUE_URL = 'https://github.com/KaelCodeforge/java-mdn/issues/new'

/** 页尾的来源与纠错行：任何一页都能一键回到官方 javadoc 原文，也能带页面路径去提 issue */
function sourceNote(rel: string, cls: string): string {
  const simple = simpleName(cls)
  const member = rel.includes(`/${simple}/`) ? rel.split(`/${simple}/`)[1]?.replace(/\/index\.md$/, '') : ''
  const label = member ? `${cls}#${member}` : cls
  const title = encodeURIComponent(`[内容问题] ${label}`)
  const body = encodeURIComponent(`页面：${rel}\n\n问题描述：\n`)
  return [
    '<p class="src-note">',
    `原文依据：<a href="${officialDocUrl(cls)}" target="_blank" rel="noopener">OpenJDK 官方 javadoc · ${esc(cls)}</a>`,
    `<span class="sep">·</span><a href="${ISSUE_URL}?title=${title}&body=${body}" target="_blank" rel="noopener">发现错误？报告问题</a>`,
    '</p>',
  ].join('')
}

export function macros(md: MarkdownIt) {
  md.core.ruler.before('normalize', 'java_mdn_crumbs', (state) => {
    const rel = (state.env as any)?.relativePath as string | undefined
    if (!rel || !rel.startsWith('java/')) return true
    const nav = breadcrumbs(rel)
    if (nav && /^#\s/m.test(state.src)) {
      state.src = state.src.replace(/^#\s/m, nav + '# ')
    }
    return true
  })

  md.core.ruler.before('normalize', 'java_mdn_macros', (state) => {
    state.src = state.src.replace(
      /\{\{\s*(Compat|MemberCompat|Members|Jref|Stats|Scope)\s*([^}]*?)\s*\}\}/g,
      (_all, name: string, arg: string) => {
        switch (name) {
          case 'Compat':
            return '\n' + renderCompat(arg) + '\n'
          case 'MemberCompat':
            return '\n' + renderMemberCompat(arg) + '\n'
          case 'Members':
            return '\n' + renderMembers(arg) + '\n'
          case 'Jref':
            return renderJref(arg)
          case 'Stats':
            return '\n' + renderStats() + '\n'
          case 'Scope':
            return '\n' + renderScope() + '\n'
          default:
            return _all
        }
      }
    )
    return true
  })

  // 类型页与成员页的末尾追加「原文依据 + 报告问题」，首页、关于页和 AI 专题不掺和
  md.core.ruler.before('normalize', 'java_mdn_source_note', (state) => {
    const rel = (state.env as any)?.relativePath as string | undefined
    if (!rel || !rel.startsWith('java/')) return true
    const cls = classOfRel(rel)
    if (!cls || !hasClassPage(cls)) return true
    state.src = state.src.replace(/\s*$/, '\n\n') + sourceNote(rel, cls) + '\n'
    return true
  })
}
