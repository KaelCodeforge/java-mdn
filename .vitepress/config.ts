import fs from 'node:fs'
import path from 'node:path'
import { defineConfig } from 'vitepress'
import { macros } from './plugins/macros'
import {
  CONTENT_DIR,
  KIND_GROUPS,
  classBase,
  classNames,
  compat,
  forgetAnchors,
  groupsOf,
  hasPage,
  hasClassPage,
  indexAnchor,
  kindLabel,
  klass as compatClass,
  label,
  memberUrl,
  simpleName,
} from './lib/compat'

function escapeHtml(s: string): string {
  return s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;')
}

/** 左栏里状态徽标直接拼进 SidebarItem.text（VPSidebarItem 对 text 用 v-html） */
const STATUS_BADGE = {
  removed: '<span class="badge badge--removed">已删除</span>',
  deprecated: '<span class="badge badge--deprecated">已废弃</span>',
}

function classStatusBadges(cls: string): string {
  const k = compatClass(cls)
  if (k.removed) return STATUS_BADGE.removed
  if (k.deprecated) return STATUS_BADGE.deprecated
  return ''
}

/** AI 专题的菜单项：页面还没写的题目标「待写」、link 留空。
 *  VitePress 遇到空 link 会渲染成 <span> 而不是 <a>，天然不可点击；
 *  灰色禁用样式在 custom.css 的 `.VPMenu .VPLink:not(.link)`。 */
const plannedNavItem = (text: string) => ({
  text: `${escapeHtml(text)}<span class="badge badge--todo">待写</span>`,
  link: '',
})

/** 顶部「AI」下拉的分组。写好的题目把 plannedNavItem 换成 `{ text, link }` 即可点亮。 */
const AI_TOPIC_GROUPS = [
  {
    text: '工具链',
    items: [plannedNavItem('CLI'), plannedNavItem('MCP'), plannedNavItem('工具调用')],
  },
  {
    text: '概念',
    items: [plannedNavItem('Agent'), plannedNavItem('上下文工程'), plannedNavItem('RAG')],
  },
  {
    text: '实践',
    items: [plannedNavItem('Claude Code'), plannedNavItem('Copilot'), plannedNavItem('Cursor')],
  },
]

/** 重载共页时只在整组状态一致时显示徽标；部分重载已废弃或已删除时，
 *  不在左栏写模糊的「含…」，而是在成员页正文中逐项写明。 */
function memberStatusBadges(
  cls: string,
  group: ReadonlyArray<{ removed?: boolean; deprecated?: boolean }>
): string {
  const classRemoved = !!compatClass(cls).removed
  const classDeprecated = !!compatClass(cls).deprecated
  const removed = group.map((m) => !!m.removed || classRemoved)
  const deprecated = group.map((m) => !!m.deprecated || classDeprecated)
  const allRemoved = removed.every(Boolean)
  if (allRemoved) return STATUS_BADGE.removed
  return deprecated.every(Boolean) ? STATUS_BADGE.deprecated : ''
}

/** GitHub Pages 部署时用 BASE_PATH / SITE_URL 环境变量注入，本地默认根路径 */
const base = process.env.BASE_PATH || '/'

/** 左栏里的成员分组：成员已拆成独立页，写了正文的逐个列出；一个成员都没写的组
 *  降级成「成员一览」里的分组锚点，这样每个类都有和 String 一样的四段。
 *  分组顺序、显示名、页面归并全在 lib/compat.ts，与页内 {{Members}} 共用。 */
function memberGroups(cls: string) {
  const base = classBase(cls)
  const groups: Array<{ text: string; collapsed?: boolean; link?: string; items?: any[] }> = []
  for (const [kind, , id] of KIND_GROUPS) {
    const all = groupsOf(cls, kind)
    if (!all.length) continue
    const text = kindLabel(cls, kind)
    const items = all
      .filter(({ primary }) => hasPage(cls, primary))
      .map(({ primary, group }) => ({
        text: escapeHtml(label(primary, cls)) + memberStatusBadges(cls, group),
        link: memberUrl(cls, primary),
      }))
    groups.push(
      items.length
        ? { text, items }
        : { text: `${text}（${all.length}）`, link: `${base}#${indexAnchor(id)}` }
    )
  }
  // 写得多的类（ArrayList 26 个成员族这种）左栏会撑到一屏之外，大分组默认折起来，
  // 点开才展开；小组（构造器往往只有一页）和小类（String 现在这个样子）保持默认展开
  const total = groups.reduce((n, g) => n + (g.items?.length || 0), 0)
  if (total > 20) for (const g of groups) if ((g.items?.length || 0) > 8) g.collapsed = true
  return groups
}

/** 类页的左栏：概述 + 成员分组。只列本页的目录，不摆其他类——跨类走面包屑。 */
function classDirectory(cls: string) {
  return [{ text: '概述' + classStatusBadges(cls), link: classBase(cls) }, ...memberGroups(cls)]
}

/** 包页的左栏：这个包的全部类型，按 类 / 接口 / 注解 分组 */
const TYPE_GROUPS: ReadonlyArray<readonly [string, string]> = [
  ['class', '类'],
  ['interface', '接口'],
  ['annotation', '注解'],
]

function packageDirectory(pkg: string) {
  const prefix = pkg + '.'
  const nodes: any[] = []
  for (const [kind, text] of TYPE_GROUPS) {
    const items = classNames()
      // 只看本包的直接成员，别把 java.util.function / stream 这些子包的类型混进来
      .filter((cls) => cls.startsWith(prefix) && cls.indexOf('.', prefix.length) < 0 && compatClass(cls).kind === kind)
      // 数据齐了但页面还没开的类型只显示名字，不做成链接（否则是死链）
      .map((cls) => {
        const text = escapeHtml(simpleName(cls)) + classStatusBadges(cls)
        return hasClassPage(cls) ? { text, link: classBase(cls) } : { text }
      })
    if (items.length) nodes.push({ text: `${text}（${items.length}）`, collapsed: true, items })
  }
  return nodes
}

/** `/java/` 包索引页的左栏：页面「## 包清单」里的每个三级小节就是一个功能域，做成一组，
 *  组里是这个域的包（表格第一列），包名掐掉 `java.` 前缀——「IO 与文件」下面是 io、nio、nio.file…
 *  本站已有页面的包带链接，没写页面的只显示名字。页面上的「描述」「参见」这类小节不进菜单。 */
function packageDomains(file: string, base: string) {
  const skipSection = new Set(['描述', '示例', '参见'])
  const menu: any[] = []
  let fence = false
  let group: any = null
  for (const line of fs.readFileSync(path.join(CONTENT_DIR, file), 'utf8').split('\n')) {
    if (/^\s*```/.test(line)) {
      fence = !fence
      continue
    }
    if (fence) continue
    const h = /^(##|###)\s+(.+?)\s*$/.exec(line)
    if (h) {
      const text = h[2].replace(/`/g, '')
      group = h[1] === '###' && !skipSection.has(text) ? { text, collapsed: false, items: [] } : null
      if (group) menu.push(group)
      continue
    }
    // 表格行：| [`java.lang`](./lang/index.md) | … | 或 | `java.io` | … |
    const row = group ? /^\|\s*(?:\[`([\w.]+)`\]\(([^)]+)\)|`([\w.]+)`)\s*\|/.exec(line) : null
    if (!row) continue
    const text = (row[1] || row[3]).replace(/^java\./, '')
    group.items.push(row[2] ? { text, link: pageUrl(base, row[2]) } : { text })
  }
  return menu.filter((g) => g.items.length)
}

/** 表格里的相对链接（./lang/index.md）换成左栏用的绝对路径（/java/lang/） */
function pageUrl(base: string, rel: string) {
  return `${base}${rel.replace(/^\.\//, '').replace(/(^|\/)index\.md$/, '$1')}`
}

/** 左栏 = 当前面包屑所在那一层的「目录」，不是全站树：
 *  - `/java/` 包索引页：列它自己的功能域小节（这一层就是全部 java.* 包）；
 *  - 包页（/java/lang/）列这个包的类型，类页（/java/lang/String/）列这个类的成员；
 *  - 首页本身就是入口，不给菜单（没匹配就什么都不渲染）。 */
const sidebar: Record<string, any[]> = {
  '/java/': packageDomains('java/index.md', '/java/'),
  '/java/lang/': packageDirectory('java.lang'),
  '/java/util/': packageDirectory('java.util'),
  '/java/util/function/': packageDirectory('java.util.function'),
  '/java/util/stream/': packageDirectory('java.util.stream'),
}
for (const cls of classNames()) sidebar[classBase(cls)] = classDirectory(cls)

/** content/java/lang/Object/index.md -> java.lang.Object；
 *  content/java/lang/String/charAt/index.md -> java.lang.String（成员页归属于所在的类） */
function classOfContentFile(file: string): string | null {
  const rel = path.relative(CONTENT_DIR, file)
  if (rel.startsWith('..') || !rel.endsWith('index.md')) return null
  const segs = rel.split(path.sep).slice(0, -1)
  if (!segs.length) return null
  // 从深到浅找第一个能对上 compat.json 的前缀：类页 3 段、成员页 4 段
  for (let n = segs.length; n >= 2; n--) {
    const cls = segs.slice(0, n).join('.')
    if (compat()[cls]) return cls
  }
  return null
}

/** 左栏里这个类节点的“形状”：哪些分组已经有成员页。只有它变了（新拆出一个成员页）
 *  才需要重启 dev 服务器，否则清掉成员页缓存就够了。 */
function sidebarKey(cls: string): string {
  return KIND_GROUPS.map(([kind]) =>
    groupsOf(cls, kind)
      .filter(({ primary }) => hasPage(cls, primary))
      .map(({ primary, group }) => label(primary, cls) + memberStatusBadges(cls, group))
      .join('|')
  ).join(';')
}

/** 让 VitePress 重建左栏：它只监听 config 文件，所以“碰”一下 mtime，走官方重启路径。
 *  （Vite 自己的 server.restart() 在 VitePress 下会重建失败，不能用） */
function touchConfig() {
  const file = path.join(process.cwd(), '.vitepress', 'config.ts')
  const now = new Date()
  fs.utimesSync(file, now, now)
}

export default defineConfig({
  // GitHub Pages 部署时用 BASE_PATH / SITE_URL 环境变量注入，本地默认根路径
  base,
  site: process.env.SITE_URL || 'https://example.github.io/java-mdn/',
  lang: 'zh-CN',
  title: 'Java API 中文文档',
  description:
    'Java 标准库 API 中文参考：每个类型、每个成员各占一页，事实取自 OpenJDK 源码与反射，示例与运行输出由真实 JDK 编译运行后注入，版本兼容表一目了然。',
  srcDir: 'content',
  cleanUrls: true,
  // 成员已拆成独立页，每页只装一个 API 成员，客户端 chunk 回到正常体量；
  // 但左栏一屏就有几十个成员链接，空闲预取仍然不划算，保持点开时按需加载。
  // 多个 dev server 并行时会抢同一个 .temp；需要独立构建时用 VP_CACHE_DIR 指个别处
  cacheDir: process.env.VP_CACHE_DIR,
  router: { prefetchLinks: false },
  head: [
    ['meta', { name: 'theme-color', content: '#f5f7fc', media: '(prefers-color-scheme: light)' }],
    ['meta', { name: 'theme-color', content: '#05070e', media: '(prefers-color-scheme: dark)' }],
    // 主题 logo 会自动拼 base，head 里的绝对路径不会，得手动带上
    ['link', { rel: 'icon', type: 'image/svg+xml', href: base + 'logo.svg' }],
  ],
  // 跟随系统配色，右上角提供深/浅色开关
  appearance: true,
  themeConfig: {
    logo: '/logo.svg',
    // 顶部只放知识域入口：Java 已上线，AI 专题是规划中的下拉菜单，
    // 还没写的题目标「待写」且不可点击（link 留空 → 渲染成 <span>，见 custom.css）
    nav: [
      { text: 'JAVA', link: '/java/' },
      {
        text: 'AI',
        items: [
          { text: 'AI 专题首页', link: '/ai/' },
          ...AI_TOPIC_GROUPS,
        ],
      },
      { text: '关于本站', link: '/about' },
    ],
    // 权威性靠可回查：每页都能一键回到 GitHub 上的原文，也能按路径汇报错误
    editLink: {
      pattern: 'https://github.com/KaelCodeforge/java-mdn/edit/main/content/:path',
      text: '在 GitHub 上编辑此页',
    },
    // 页脚常驻来源与许可，任何一页都能看到内容依据
    footer: {
      message: '事实来源：OpenJDK 源码 javadoc、JDK 反射与真实运行结果 · 来源与许可说明见「关于本站」',
      copyright:
        '正文译自 OpenJDK javadoc（GPL v2 with Classpath Exception），为社区中文翻译，非 Oracle 官方文档',
    },
    // MDN 右侧是「在本页」，只看 h2：成员在类页里是 h3，靠左栏和成员一览导航
    outline: { label: '在本页', level: [2, 2] },
    docFooter: { prev: '上一节', next: '下一节' },
    sidebar,
    search: {
      provider: 'local',
      options: {
        translations: {
          button: { buttonText: '搜索类、方法、字段', buttonAriaLabel: '搜索类、方法、字段' },
          modal: {
            noResultsText: '没有找到结果',
            resetButtonTitle: '清除',
            footer: { selectText: '选择', navigateText: '切换', closeText: '关闭' },
          },
        },
      },
    },
  },
  markdown: {
    // MDN 的代码块不带行号；代码高亮深浅模式各用一套主题
    lineNumbers: false,
    theme: { light: 'vitesse-light', dark: 'vitesse-dark' },
    config: (md) => {
      md.use(macros)
    },
  },
  vite: {
    plugins: [
      {
        name: 'java-mdn-sidebar-sync',
        configureServer(server) {
          // 成员页增删（拆出新页、删掉页）之后：
          // 「已写成员」的判定是按类缓存的，而左栏 sidebar 是启动时算好的快照。
          // 先清缓存让页内 {{Members}} 立刻正确；只有左栏形状真的变了才让它重启一次。
          const timers = new Map<string, NodeJS.Timeout>()
          const onContentChange = (file: string) => {
            const cls = classOfContentFile(file)
            if (!cls) return
            clearTimeout(timers.get(cls))
            timers.set(
              cls,
              setTimeout(() => {
                timers.delete(cls)
                const before = sidebarKey(cls)
                forgetAnchors(cls)
                const after = sidebarKey(cls)
                if (before === after) return
                touchConfig()
              }, 80)
            )
          }
          for (const event of ['add', 'change', 'unlink'] as const) {
            server.watcher.on(event, onContentChange)
          }
        },
      },
    ],
  },
})
