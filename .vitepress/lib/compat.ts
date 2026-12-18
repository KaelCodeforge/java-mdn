import fs from 'node:fs'
import path from 'node:path'

/**
 * 兼容数据的唯一入口：config.ts（左栏）和 plugins/macros.ts（页内渲染）
 * 都从这里取数据和「显示名规则」，避免同一个成员在两处被叫成两个名字。
 */

export interface CompatEntry {
  title: string
  name: string
  slug: string
  kind: string
  params: string
  since: string | null
  java8: boolean
  deprecated: boolean
  /** 后续 JDK 已移除（例如 Thread.destroy、Runtime.traceInstructions） */
  removed?: boolean
  summary: string
  /** 受保护方法：只能被子类调用（Object.clone / Object.finalize） */
  protected?: boolean
  /** 静态方法（Arrays 这类工具类的全部成员）：不影响分组，只影响分组标题 */
  static?: boolean
  /** 合并页：多个重载共用一个页面时的目标页面 slug */
  page?: string
  pageTitle?: string
  /** 合并页一行一条时，代表整组的摘要 */
  pageSummary?: string
}

export interface CompatClass {
  title: string
  kind: string
  since: string | null
  java8: boolean
  /** 类级 @Deprecated（例如 SecurityManager、Observable） */
  deprecated?: boolean
  /** 后续 JDK 已移除整个类（例如 Compiler） */
  removed?: boolean
  members: Record<string, CompatEntry>
}

export type Compat = Record<string, CompatClass>

export const ROOT = process.cwd()
export const CONTENT_DIR = path.join(ROOT, 'content')

/** 成员分组顺序：构造函数 / 字段 / 实例方法 / 嵌套类型。
 *  索引区的锚点带 `api-` 前缀（骨架页左栏跳这里），正文分组的锚点是 `group-` 前缀，
 *  成员小节自己的锚点就是 slug —— 三者不能撞名。 */
export const KIND_GROUPS: ReadonlyArray<readonly [string, string, string]> = [
  ['constructor', '构造函数', 'constructors'],
  ['field', '字段', 'fields'],
  ['method', '实例方法', 'methods'],
  ['nested', '嵌套类型', 'nested'],
]

/** 成员一览里某个分组的锚点 */
export function indexAnchor(groupId: string): string {
  return 'api-' + groupId
}

/** 正文分组的锚点（一个类一页时手写在 `## 构造函数 {#group-constructors}`） */
export function bodyAnchor(groupId: string): string {
  return 'group-' + groupId
}

let cache: Compat | null = null

export function compat(): Compat {
  if (!cache) {
    cache = JSON.parse(fs.readFileSync(path.join(ROOT, 'data', 'compat.json'), 'utf8'))
  }
  return cache as Compat
}

export function klass(fqcn: string): CompatClass {
  const k = compat()[fqcn]
  if (!k) throw new Error(`[compat] data/compat.json 里没有类：${fqcn}`)
  return k
}

/** 已收录的全部类（全限定名），按简单名排序 */
export function classNames(): string[] {
  return Object.keys(compat()).sort((a, b) => simpleName(a).localeCompare(simpleName(b)))
}

export function simpleName(cls: string): string {
  return cls.split('.').pop() as string
}

/** 类页的站内路径，带尾斜杠：java.lang.String -> /java/lang/String/ */
export function classBase(cls: string): string {
  return '/' + cls.split('.').join('/') + '/'
}

/** 分组的显示名：一个类的方法全是静态时叫「静态方法」（java.util.Arrays 就是这样） */
export function kindLabel(cls: string, kind: string): string {
  const text = KIND_GROUPS.find(([k]) => k === kind)?.[1] ?? kind
  if (kind !== 'method') return text
  const all = membersOf(cls, kind)
  return all.length && all.every((m) => m.static) ? '静态方法' : text
}

/** 成员页的站内路径，带尾斜杠：java.lang.String + charAt -> /java/lang/String/charAt/ */
export function memberBase(cls: string, slug: string): string {
  return classBase(cls) + slug + '/'
}

export function pageUrl(cls: string, slug: string): string {
  return memberBase(cls, slug)
}

/** 成员页的页面 slug（合并页的重载共用一个页面）：group 里首个成员的 page / slug */
export function anchorOf(m: CompatEntry): string {
  return m.page || m.slug
}

/** 成员页文件：java.lang.String + charAt -> content/java/lang/String/charAt/index.md */
export function memberFile(cls: string, slug: string): string {
  return path.join(CONTENT_DIR, ...cls.split('.'), slug, 'index.md')
}

/** 成员是否已经有独立页面，按类 + slug 缓存（dev 里新写一页后靠 forgetAnchors 失效） */
const pageCache = new Map<string, boolean>()

/** 丢掉某个类（或缺省 = 全部）的成员页缓存。写完成员页后由 .vitepress/config.ts
 *  的 dev 插件调用——否则新拆出来的成员页在本次 dev 会话里还会一直显示「待写」。 */
export function forgetAnchors(cls?: string) {
  if (!cls) {
    pageCache.clear()
    return
  }
  const prefix = cls + '#'
  for (const key of [...pageCache.keys()]) {
    if (key.startsWith(prefix)) pageCache.delete(key)
  }
}

/** 类页文件：java.util.ArrayList -> content/java/util/ArrayList/index.md */
export function classFile(cls: string): string {
  return path.join(CONTENT_DIR, ...cls.split('.'), 'index.md')
}

const typeCache = new Map<string, boolean>()

/** 这个类是否已经有类页。包页左栏靠它决定做成链接还是只显示名字（死链会让构建失败） */
export function hasClassPage(cls: string): boolean {
  const hit = typeCache.get(cls)
  if (hit !== undefined) return hit
  const ok = fs.existsSync(classFile(cls))
  typeCache.set(cls, ok)
  return ok
}

/** 这个成员是否已经有正文（对应路径下存在 index.md） */
export function hasPage(cls: string, m: CompatEntry): boolean {
  const slug = anchorOf(m)
  const key = cls + '#' + slug
  const hit = pageCache.get(key)
  if (hit !== undefined) return hit
  const ok = fs.existsSync(memberFile(cls, slug))
  pageCache.set(key, ok)
  return ok
}

/** 成员页地址：/java/lang/String/charAt/ */
export function memberUrl(cls: string, m: CompatEntry): string {
  return memberBase(cls, anchorOf(m))
}

/** 完整签名，带参数：indexOf(String,int)，只用于兼容表第一列 */
export function signature(m: CompatEntry): string {
  return m.title
}

/**
 * 显示名：全站唯一规则，左栏 / 成员列表 / 行内引用都用它。
 * 方法 name()，字段与嵌套类型 name，构造器「类名(...)」——不写参数列表。
 */
export function label(m: CompatEntry, cls: string): string {
  if (m.kind === 'constructor') return `${simpleName(cls)}(...)`
  if (m.kind === 'field' || m.kind === 'nested') return m.name
  return m.name + '()'
}

/** 合并页取「参数最少、标题最短」的那个重载代表整组 */
export function primaryOf(group: CompatEntry[]): CompatEntry {
  return group
    .slice()
    .sort((a, b) => {
      const pa = a.params ? a.params.split(',').filter(Boolean).length : 0
      const pb = b.params ? b.params.split(',').filter(Boolean).length : 0
      return pa - pb || a.title.length - b.title.length
    })[0]
}

/** 某个类的某类成员，已按显示名排序 */
export function membersOf(cls: string, kind: string): CompatEntry[] {
  return Object.values(klass(cls).members)
    .filter((m) => m.kind === kind)
    .sort((a, b) => label(a, cls).toLowerCase().localeCompare(label(b, cls).toLowerCase()))
}

/** 按页面归并的重载组：成员按锚点聚成组，组间顺序沿用 membersOf 的字母序 */
export function groupsOf(
  cls: string,
  kind: string
): Array<{ primary: CompatEntry; group: CompatEntry[] }> {
  const byPage = new Map<string, CompatEntry[]>()
  for (const m of membersOf(cls, kind)) {
    const page = anchorOf(m)
    const list = byPage.get(page)
    if (list) list.push(m)
    else byPage.set(page, [m])
  }
  return [...byPage.values()].map((group) => ({ group, primary: primaryOf(group) }))
}
