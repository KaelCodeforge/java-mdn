import fs from 'node:fs'
import path from 'node:path'
import { defineConfig } from 'vitepress'
import { macros } from './plugins/macros'

/** 从左栏目录直接读兼容数据，和页面里的 {{Members}} 用同一份事实来源 */
const ROOT = process.cwd()
const compat = JSON.parse(fs.readFileSync(path.join(ROOT, 'data', 'compat.json'), 'utf8'))

/** GitHub Pages 部署时用 BASE_PATH / SITE_URL 环境变量注入，本地默认根路径 */
const base = process.env.BASE_PATH || '/'

function pageExists(cls: string, slug: string) {
  return fs.existsSync(path.join(ROOT, 'content', ...cls.split('.'), slug + '.md'))
}

/** 只把已经写好的成员挂到左栏，避免点进去 404（MDN 左栏同样只列已存在的页面）
 *  合并页（多个重载共用一个页面）在左栏只占一条。 */
function memberGroups(cls: string) {
  const kinds: Array<[string, string]> = [
    ['field', '字段'],
    ['constructor', '构造函数'],
    ['method', '实例方法'],
  ]
  const base = '/' + cls.split('.').join('/') + '/'
  // 左栏只写名字，不带参数：方法 name()、字段 name、构造器「String 构造器」
  const text = (m: any) => m.pageTitle
    || (m.kind === 'method' ? m.name + '()' : m.kind === 'field' ? m.name : m.title)
  return kinds
    .map(([kind, label]) => {
      const seen = new Set<string>()
      const items: Array<{ text: string; link: string }> = []
      const members = (Object.values<any>(compat[cls].members) as any[])
        .filter((m) => m.kind === kind)
        .sort((a, b) => text(a).toLowerCase().localeCompare(text(b).toLowerCase()))
      for (const m of members) {
        const page = m.page || m.slug
        if (seen.has(page) || !pageExists(cls, page)) continue
        seen.add(page)
        items.push({ text: text(m), link: base + page })
      }
      return { text: label, collapsed: false, items }
    })
    .filter((g) => g.items.length > 0)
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
    // MDN 右侧是「在本页」，章节层级只到 h3
    outline: { label: '在本页', level: [2, 3] },
    docFooter: { prev: '上一节', next: '下一节' },
    sidebar: {
      '/java/': [
        { text: 'java.lang', items: [{ text: 'String', link: '/java/lang/String/' }] },
        {
          text: 'String',
          items: [{ text: '概述', link: '/java/lang/String/' }, ...memberGroups('java.lang.String')],
        },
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
})
