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
  klass as compatClass,
  label,
  memberUrl,
  simpleName,
} from './lib/compat'

/** GitHub Pages 部署时用 BASE_PATH / SITE_URL 环境变量注入，本地默认根路径 */
const base = process.env.BASE_PATH || '/'

/** 已删除的成员页地址 -> 类页内的锚点（一个类一页之后，旧链接靠它跳转到新位置） */
const REDIRECTS_FILE = path.join(process.cwd(), 'data', 'redirects.json')
const redirects: Record<string, string> = fs.existsSync(REDIRECTS_FILE)
  ? JSON.parse(fs.readFileSync(REDIRECTS_FILE, 'utf8'))
  : {}

/** 左栏里的成员分组：已有正文的成员逐个列出（指向类页里的锚点）；一个成员都没写的组
 *  降级成「成员一览」里的分组锚点，这样每个类都有和 String 一样的四段。
 *  分组顺序、显示名、页面归并全在 lib/compat.ts，与页内 {{Members}} 共用。 */
function memberGroups(cls: string) {
  const base = classBase(cls)
  const groups: Array<{ text: string; collapsed?: boolean; link?: string; items?: any[] }> = []
  for (const [kind, text, id] of KIND_GROUPS) {
    const all = groupsOf(cls, kind)
    if (!all.length) continue
    const items = all
      .filter(({ primary }) => hasPage(cls, primary))
      .map(({ primary }) => ({ text: label(primary, cls), link: memberUrl(cls, primary) }))
    groups.push(
      items.length
        ? { text, collapsed: true, items }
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

/** 左栏 = 当前面包屑所在那一层的「目录」，不是全站树：
 *  - 包页（/java/lang/）列这个包的类型，类页（/java/lang/String/）列这个类的成员；
 *  - 首页、/java/ 包索引页、/java8 速记页本身就是索引，不给菜单（没匹配就什么都不渲染）。 */
const sidebar: Record<string, any[]> = {
  '/java/lang/': packageDirectory('java.lang'),
}
for (const cls of classNames()) sidebar[classBase(cls)] = classDirectory(cls)

/** content/java/lang/Object/index.md -> java.lang.Object；不是已知类页就返回 null */
function classOfContentFile(file: string): string | null {
  const rel = path.relative(CONTENT_DIR, file)
  if (rel.startsWith('..') || !rel.endsWith('index.md')) return null
  const segs = rel.split(path.sep).slice(0, -1)
  if (!segs.length) return null
  const cls = segs.join('.')
  return compat()[cls] ? cls : null
}

/** 左栏里这个类节点的“形状”：哪些分组已经有成员正文。只有它变了（新写一个成员小节）
 *  才需要重启 dev 服务器，否则清掉锚点缓存就够了。 */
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
    '以 Java 8 为基线的 Java 标准库中文参考：每个语法一页，示例与运行输出都由 JDK 8 真实执行。',
  srcDir: 'content',
  cleanUrls: true,
  // String 是「一个类一页」的样板页：96 个成员全在一页，客户端 chunk 有 2MB+。
  // 默认的 prefetch 会让每个访客在空闲时把它拖下来，所以关掉全站预取，改成点开时按需加载。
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
  // 旧成员页地址（/java/lang/String/isBlank）-> 类页锚点：
  // 构建时生成目录索引页（GitHub Pages 对无扩展名路径会回落到 <路径>/index.html），
  // 本地 dev 时用中间件直接 302，两边都不留死链。
  buildEnd(siteConfig) {
    const outDir = path.resolve(siteConfig.outDir)
    for (const [from, to] of Object.entries(redirects)) {
      const segs = from.split('/').filter(Boolean)
      const dir = path.join(outDir, ...segs)
      const target = base + segs.slice(0, -1).join('/') + '/' + to
      fs.mkdirSync(dir, { recursive: true })
      fs.writeFileSync(
        path.join(dir, 'index.html'),
        `<!doctype html>
<html lang="zh-CN">
<head>
<meta charset="utf-8">
<title>已并入类页</title>
<link rel="canonical" href="${target}">
<meta http-equiv="refresh" content="0; url=${target}">
<meta name="robots" content="noindex">
</head>
<body><p>这一节已并入类页：<a href="${target}">${target}</a></p></body>
</html>
`,
        'utf8'
      )
    }
  },
  vite: {
    plugins: [
      {
        name: 'java-mdn-legacy-redirect',
        configureServer(server) {
          server.middlewares.use((req, res, next) => {
            const url = (req.url || '').split('?')[0].replace(/\/$/, '')
            const to = redirects[url]
            if (!to) return next()
            // 旧地址 /java/lang/String/isBlank -> 类页 /java/lang/String/ 的 #isBlank
            res.writeHead(302, { Location: url.slice(0, url.lastIndexOf('/') + 1) + to })
            res.end()
          })

          // 类页的成员锚点变了（骨架页写成成品页、新增/删除成员小节）之后：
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
