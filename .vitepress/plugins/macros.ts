import fs from 'node:fs'
import path from 'node:path'
import type MarkdownIt from 'markdown-it'

/**
 * 构建期宏，版式对齐 MDN 的参考页：
 *  - {{Compat key}}    兼容性表格（MDN 的「浏览器兼容性」，这里换成 JDK 版本，列出全部的版本）
 *  - {{Members cls}}   类页的成员列表，MDN 用定义列表（名称 + 一句说明）
 *  - {{Jref key}}      行内跳转到某个语法页
 *  - {{Java8Gaps}}     Java 8 项目里写不了的语法总表
 *
 * 正文里只有占位符，真实 HTML 在**构建时**生成，产物零运行时依赖。
 */

const ROOT = process.cwd()
const COMPAT_FILE = path.join(ROOT, 'data', 'compat.json')
const CONTENT_DIR = path.join(ROOT, 'content')
// JDK 所有正式发行版，兼容表逐列列出（1.8 之后官方改用 8/9/… 编号，所以从 8 起不再带 1.）
const VERSIONS = [
  '1.0', '1.1', '1.2', '1.3', '1.4', '1.5', '1.6', '1.7',
  '8', '9', '10', '11', '12', '13', '14', '15', '16', '17', '18', '19', '20',
  '21', '22', '23', '24', '25',
]

export interface CompatEntry {
  title: string
  name: string
  slug: string
  kind: string
  params: string
  since: string | null
  java8: boolean
  deprecated: boolean
  summary: string
  /** 合并页：多个重载共用一个页面时的目标页面 slug */
  page?: string
  pageTitle?: string
  /** 合并页一行一条时，代表整组的摘要 */
  pageSummary?: string
}

let cache: any = null

function compat() {
  if (!cache) cache = JSON.parse(fs.readFileSync(COMPAT_FILE, 'utf8'))
  return cache
}

function pageExists(cls: string, slug: string) {
  return fs.existsSync(path.join(CONTENT_DIR, ...cls.split('.'), slug + '.md'))
}

function pageUrl(cls: string, slug: string) {
  return '/' + cls.split('.').join('/') + '/' + slug
}

/** 成员实际所在的页面：合并页（多个重载共用一个页面）用 page 字段，定位到页内锚点 */
function memberUrl(cls: string, m: CompatEntry) {
  const base = pageUrl(cls, m.page || m.slug)
  return m.page ? `${base}#${m.slug}` : base
}

function hasPage(cls: string, m: CompatEntry) {
  return pageExists(cls, m.page || m.slug)
}

function lookup(key: string): CompatEntry & { cls: string } {
  const [cls, member] = key.trim().split('#')
  const klass = compat()[cls]
  if (!klass) throw new Error(`[macro] compat.json 里没有类：${cls}`)
  if (!member) return { ...klass, cls }
  let m = klass.members[member]
  if (!m) {
    // 重载方法的键带参数后缀（如 replace-char-char），正文里只写方法名时取第一个可用的重载
    const sameName = (Object.values<CompatEntry>(klass.members) as CompatEntry[]).filter(
      (e) => e.name === member
    )
    if (!sameName.length) throw new Error(`[macro] ${cls} 没有成员：${member}`)
    m = sameName.find((e) => e.java8) || sameName[0]
  }
  return { ...m, cls }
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

/** 表头里单独加重的长期支持版本：读者主要按这几个版本判断能不能用 */
const LTS = new Set(['8', '11', '17', '21', '25'])

/** 显示名：方法一律带括号，构造器原本就带 */
function label(e: CompatEntry) {
  if (e.title.includes('(')) return e.title
  return e.kind === 'method' ? e.title + '()' : e.title
}

/** 列表 / 行内引用里的短名：不写参数，方法就是 name() */
function shortLabel(e: CompatEntry) {
  if (e.kind === 'constructor') return 'String(...)'
  if (e.kind === 'field') return e.name
  return e.name + '()'
}

/** 合并页取“参数最少的那个重载”代表这一组 */
function primaryOf(group: CompatEntry[]) {
  return group
    .slice()
    .sort((a, b) => {
      const pa = a.params ? a.params.split(',').filter(Boolean).length : 0
      const pb = b.params ? b.params.split(',').filter(Boolean).length : 0
      return pa - pb || a.title.length - b.title.length
    })[0]
}

function esc(s: string) {
  return s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;')
}

/** 兼容表：逐列列出每个 JDK 版本的支持情况 */
function renderCompat(arg: string) {
  const entries = arg.split(',').map((k) => lookup(k)).filter(Boolean) as CompatEntry[]

  const rows = entries
    .map((e) => {
      let started = false
      // 每个版本一格，渲染成一小段灯带：可用是实心渐变，不可用是浅色轨道
      const cells = VERSIONS.map((v) => {
        const state = supported(e.since, v)
        if (state === 'yes') {
          const first = !started
          started = true
          return `<td class="on${first ? ' fst' : ''}"><i></i></td>`
        }
        return state === 'no' ? '<td><i></i></td>' : '<td class="unk"><i></i></td>'
      }).join('')
      const dep = e.deprecated ? '<span class="badge badge--danger">已废弃</span>' : ''
      const since = e.since ? `<span class="cbt-since">${esc(e.since)}+</span>` : ''
      return `<tr><td class="cbt-name"><code>${esc(label(e))}</code>${since}${dep}</td>${cells}</tr>`
    })
    .join('')

  const note = entries.length === 1 && entries[0]?.since
    ? ` &nbsp;·&nbsp; 首次提供：JDK ${entries[0].since}`
    : ''

  const head = VERSIONS
    .map((v) => `<th${LTS.has(v) ? ' class="cbt-lts"' : ''}>${v}</th>`)
    .join('')

  return `
<div class="compat-scroll">
<table class="compat-table">
<thead><tr><th class="cbt-ver">成员</th>${head}</tr></thead>
<tbody>${rows}</tbody>
</table>
</div>
<p class="compat-legend"><span class="cbt-key cbt-key--on"></span>该版本可用<span class="cbt-key"></span>尚未提供 &nbsp;·&nbsp; 表头加重的是 LTS 版本 &nbsp;·&nbsp; 共 ${VERSIONS.length} 个版本，表格可横向滚动${note}</p>
`
}

const KIND_ORDER = [
  ['constructor', '构造函数'],
  ['field', '字段'],
  ['method', '实例方法'],
] as const

/** 类页的成员列表：MDN 用「名称 + 一句说明」的定义列表；合并页（重载）只占一行 */
function renderMembers(cls: string) {
  const klass = compat()[cls]
  if (!klass) throw new Error(`[macro] compat.json 里没有类：${cls}`)
  const out: string[] = []
  for (const [kind, groupLabel] of KIND_ORDER) {
    const items = (Object.values<CompatEntry>(klass.members) as CompatEntry[])
      .filter((m) => m.kind === kind)
    if (!items.length) continue
    // 按页面归组：同名重载共用一个页面，列表里也就只有一行
    const pages = new Map<string, CompatEntry[]>()
    for (const m of items) {
      const key = m.page || m.slug
      pages.set(key, [...(pages.get(key) || []), m])
    }
    const rows = [...pages.values()]
      .map((group) => ({ group, primary: primaryOf(group) }))
      .sort((a, b) => shortLabel(a.primary).toLowerCase()
        .localeCompare(shortLabel(b.primary).toLowerCase()))
    out.push(`\n<h2 class="api-group">${groupLabel}</h2>\n<dl class="api-list">`)
    for (const { group, primary } of rows) {
      const allDeprecated = group.every((g) => g.deprecated)
      const noneJava8 = group.every((g) => !g.java8)
      const badge = allDeprecated
        ? ' <span class="badge badge--danger">已废弃</span>'
        : noneJava8
          ? ` <span class="badge badge--warn">Java ${group[0].since} 起</span>`
          : ''
      const dt = hasPage(cls, primary)
        ? `<dt><a href="${memberUrl(cls, primary)}"><code>${esc(shortLabel(primary))}</code></a>${badge}</dt>`
        : `<dt><code>${esc(shortLabel(primary))}</code>${badge} <span class="badge badge--todo">待写</span></dt>`
      out.push(`${dt}\n<dd>${esc(primary.pageSummary || primary.summary)}</dd>`)
    }
    out.push('</dl>\n')
  }
  return out.join('\n')
}

function renderJava8Gaps() {
  const rows: string[] = []
  for (const [cls, klass] of Object.entries<any>(compat())) {
    for (const m of Object.values<CompatEntry>(klass.members)) {
      if (m.java8) continue
      const link = hasPage(cls, m)
        ? `[${m.title}](${memberUrl(cls, m)})`
        : m.title
      rows.push(`| \`${m.title}\` | ${link} | Java ${m.since} |`)
    }
  }
  return `
| 语法 | 页面 | 起始版本 |
|---|---|---|
${rows.join('\n')}
`
}

function renderJref(key: string) {
  const e = lookup(key)
  const shown = shortLabel(e)
  return hasPage(e.cls, e)
    ? `<a href="${memberUrl(e.cls, e)}"><code>${esc(shown)}</code></a>`
    : `<code>${esc(shown)}</code> <span class="badge badge--todo">待写</span>`
}

/** MDN 参考页顶部的面包屑：参考 / java.lang / String / equals */
function breadcrumbs(relPath: string) {
  const parts = relPath.replace(/\.md$/, '').split('/')
  const isIndex = parts[parts.length - 1] === 'index'
  if (isIndex) parts.pop()
  // 约定：java/<包路径>/<类>[/<成员>].md
  if (parts[0] !== 'java' || parts.length < 3) return ''
  const classParts = isIndex ? parts : parts.slice(0, -1)
  const pkg = classParts.slice(0, -1).join('.')
  const cls = classParts[classParts.length - 1]
  const classUrl = '/' + classParts.join('/') + '/'
  const crumbs = [
    '<a href="/">参考</a>',
    `<span>${pkg}</span>`,
    isIndex ? `<span>${cls}</span>` : `<a href="${classUrl}">${cls}</a>`,
  ]
  if (!isIndex) crumbs.push(`<span>${parts[parts.length - 1]}</span>`)
  return `<nav class="crumbs">${crumbs.join(' / ')}</nav>\n\n`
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
      /\{\{\s*(Compat|Members|Jref|Java8Gaps)\s*([^}]*?)\s*\}\}/g,
      (_all, name: string, arg: string) => {
        switch (name) {
          case 'Compat':
            return '\n' + renderCompat(arg) + '\n'
          case 'Members':
            return '\n' + renderMembers(arg) + '\n'
          case 'Java8Gaps':
            return '\n' + renderJava8Gaps() + '\n'
          case 'Jref':
            return renderJref(arg)
          default:
            return _all
        }
      }
    )
    return true
  })
}
