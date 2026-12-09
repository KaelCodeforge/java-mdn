import DefaultTheme from 'vitepress/theme'
import type { Theme } from 'vitepress'
import './custom.css'

/** 给正文块加滚动入场动画；尊重系统「减少动态效果」设置 */
function initReveal(): void {
  if (typeof window === 'undefined') return
  if (window.matchMedia('(prefers-reduced-motion: reduce)').matches) return

  const targets = Array.from(
    document.querySelectorAll<HTMLElement>(
      '.vp-doc h1, .vp-doc h2, .vp-doc .crumbs, .vp-doc p, .vp-doc li, ' +
        '.vp-doc div[class*="language-"], .vp-doc table, .vp-doc blockquote, ' +
        '.vp-doc .custom-block, .vp-doc .api-list dt, .vp-doc .api-list dd, ' +
        '.vp-doc .compat-scroll, .home-stats, .VPFeature'
    )
  )

  // 首屏已经能看到的元素不做动画，直接显示：既避免闪一下，也保证不依赖滚动
  const items = targets.filter(
    (el) => !el.classList.contains('jr-reveal') && el.getBoundingClientRect().top > window.innerHeight * 0.9
  )
  if (items.length === 0) return

  for (const el of items) el.classList.add('jr-reveal')

  const io = new IntersectionObserver(
    (entries) => {
      let delay = 0
      for (const entry of entries) {
        if (!entry.isIntersecting) continue
        const el = entry.target as HTMLElement
        // 同一屏内逐个错开，营造 stagger 效果
        window.setTimeout(() => el.classList.add('jr-in'), delay)
        delay += 45
        io.unobserve(el)
      }
    },
    { rootMargin: '0px 0px -8% 0px', threshold: 0.06 }
  )

  for (const el of items) io.observe(el)
}

function setupPage(): void {
  initReveal()
}

export default {
  extends: DefaultTheme,
  enhanceApp({ router }) {
    if (typeof window === 'undefined') return
    if (document.readyState === 'loading') {
      document.addEventListener('DOMContentLoaded', setupPage, { once: true })
    } else {
      setupPage()
    }
    router.onAfterRouteChanged = () => {
      window.requestAnimationFrame(setupPage)
    }
  },
} satisfies Theme
