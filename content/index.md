---
layout: home

hero:
  name: Java 参考
  text: 读得懂的 API，信得过的示例
  tagline: 以 Java 8 为基线 · JDK 1.0 – 25 版本兼容一目了然 · 每个示例都由真实 JDK 编译运行后注入文档
  image:
    src: /hero-code.svg
    alt: 一段 Java 代码与其真实运行输出
  actions:
    - theme: brand
      text: 浏览 java.lang.String
      link: /java/lang/String/
    - theme: alt
      text: Java 8 里没有的语法
      link: /java8

features:
  - icon: '01'
    title: 以 Java 8 为基线
    details: 每个语法都标明从哪个版本开始可用，Java 8 用不了的单独列出，一眼能认出来。
  - icon: '02'
    title: 示例不是手写的
    details: examples/**.java 里的代码由 scripts/doctest.py 用真实 JDK 编译运行，输出原样注入文档，CI 里逐块校验。
  - icon: '03'
    title: 兼容数据集中管理
    details: 类似 MDN 的 browser-compat-data：data/compat.json 是唯一事实来源，页面用 {{Compat}}、{{Members}} 宏自动生成表格。
---

<div class="home-stats">
  <div><b>96</b><span>已收录成员</span></div>
  <div><b>58</b><span>参考页面</span></div>
  <div><b>210+</b><span>真实运行示例</span></div>
  <div><b>26</b><span>版本兼容列</span></div>
</div>
