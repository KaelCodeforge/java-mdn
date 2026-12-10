import fs from 'node:fs'
import path from 'node:path'
import { defineConfig } from 'vitepress'
import { macros } from './plugins/macros'
import {
  KIND_GROUPS,
  classBase,
  classNames,
  groupsOf,
  hasPage,
  indexAnchor,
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

/** 左栏的类节点：概述 + 成员分组，展开后与 String 的菜单同构 */
function classNode(cls: string) {
  const base = classBase(cls)
  return {
    text: simpleName(cls),
    link: base,
    collapsed: true,
    items: [{ text: '概述', link: base }, ...memberGroups(cls)],
  }
}

/** 一个包的左栏子树：包名作组标题，下面挂这个包的全部类（新增包只需再加一行） */
function packageNode(pkg: string) {
  return {
    text: pkg,
    link: '/' + pkg.split('.').join('/') + '/',
    collapsed: false,
    items: classNames()
      .filter((cls) => cls.startsWith(pkg + '.'))
      .map(classNode),
  }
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
    sidebar: {
      '/java/': [
        // 层级与面包屑一致：包索引 → java.lang → 类 → 成员分组
        { text: '包索引', link: '/java/' },
        packageNode('java.lang'),
      ],
    },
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
        },
      },
    ],
  },
})
