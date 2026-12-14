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
  indexAnchor,
  kindLabel,
  klass as compatClass,
  label,
  memberUrl,
  simpleName,
  slugify,
} from './lib/compat'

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
      .map(({ primary }) => ({ text: label(primary, cls), link: memberUrl(cls, primary) }))
    groups.push(
      items.length
        ? { text, items }
        : { text: `${text}（${all.length}）`, link: `${base}#${indexAnchor(id)}` }
    )
  }
  return groups
}

/** 类页的左栏：概述 + 成员分组。只列本页的目录，不摆其他类——跨类走面包屑。 */
function classDirectory(cls: string) {
  return [{ text: '概述', link: classBase(cls) }, ...memberGroups(cls)]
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
      .filter((cls) => cls.startsWith(prefix) && compatClass(cls).kind === kind)
      .map((cls) => ({ text: simpleName(cls), link: classBase(cls) }))
    if (items.length) nodes.push({ text: `${text}（${items.length}）`, collapsed: true, items })
  }
  return nodes
}

/** 索引页（`/java/` 包清单）的左栏：按页面自己的 h2 / h3 生成目录。
 *  锚点必须和 VitePress 渲染出来的一致，所以用 lib/compat.ts 的 slugify（照抄 markdown-it-anchor 的规则）。
 *  `flat` 把那层 h2 壳去掉、h3 直接顶到一层（包索引页要的就是一行一个功能域，不要多一层折叠）；
 *  `skip` 里的小节整条不进菜单（「参见」这种收尾小节不值得占一栏）。 */
function pageDirectory(
  file: string,
  url: string,
  opts: { flat?: boolean; skip?: string[] } = {}
) {
  const src = fs.readFileSync(path.join(CONTENT_DIR, file), 'utf8')
  const nodes: any[] = []
  let fence = false
  let group: any = null
  for (const line of src.split('\n')) {
    if (/^\s*```/.test(line)) {
      fence = !fence
      continue
    }
    if (fence) continue
    const h = /^(##|###)\s+(.+?)\s*$/.exec(line)
    if (!h) continue
    const text = h[2].replace(/`/g, '')
    const link = `${url}#${slugify(h[2])}`
    if (h[1] === '##') {
      group = { text, link, items: [] as any[] }
      nodes.push(group)
    } else if (group) {
      group.items.push({ text, link })
    }
  }
  const skip = new Set(opts.skip ?? [])
  const menu: any[] = []
  for (const n of nodes) {
    if (skip.has(n.text)) continue
    if (!n.items.length) menu.push({ text: n.text, link: n.link })
    else if (opts.flat) menu.push(...n.items)
    else menu.push({ text: n.text, collapsed: false, items: n.items })
  }
  return menu
}

/** 左栏 = 当前面包屑所在那一层的「目录」，不是全站树：
 *  - `/java/` 包索引页：列它自己的功能域小节（这一层就是全部 java.* 包）；
 *  - 包页（/java/lang/）列这个包的类型，类页（/java/lang/String/）列这个类的成员；
 *  - 首页本身就是入口，不给菜单（没匹配就什么都不渲染）。 */
const sidebar: Record<string, any[]> = {
  '/java/': pageDirectory('java/index.md', '/java/', { flat: true, skip: ['参见'] }),
  '/java/lang/': packageDirectory('java.lang'),
  '/java/util/': packageDirectory('java.util'),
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
      .map(({ primary }) => label(primary, cls))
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
    'Java 标准库中文参考：每个语法一页，示例与运行输出由真实 JDK 编译运行后注入，版本兼容表一目了然。',
  srcDir: 'content',
  cleanUrls: true,
  // 成员已拆成独立页，每页只装一个语法，客户端 chunk 回到正常体量；
  // 但左栏一屏就有几十个成员链接，空闲预取仍然不划算，保持点开时按需加载。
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
    // MDN 右侧是「在本页」，只看 h2：成员在类页里是 h3，靠左栏和成员一览导航
    outline: { label: '在本页', level: [2, 2] },
    docFooter: { prev: '上一节', next: '下一节' },
    sidebar,
    search: {
      provider: 'local',
      options: {
        translations: {
          button: { buttonText: '搜索语法', buttonAriaLabel: '搜索语法' },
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
