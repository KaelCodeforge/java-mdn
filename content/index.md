---
layout: home

hero:
  name: "Java 参考"
  text: "MDN 风格的中文 Java 文档"
  tagline: 以 Java 8 为基线 · 版本兼容性集中管理 · 每个示例都经过真实编译运行
  actions:
    - theme: brand
      text: 浏览 java.lang.String
      link: /java/lang/String/
    - theme: alt
      text: Java 8 里没有的语法
      link: /java8

features:
  - title: 以 Java 8 为基线
    details: 我们项目仍在 Java 8 上开发。每个语法都标明从哪个版本开始可用，Java 8 用不了的单独列出，一眼能认出来。
  - title: 示例不是手写的
    details: examples/**.java 里的代码由 scripts/doctest.py 用真实 JDK 编译运行，输出原样注入文档，CI 里逐块校验。
  - title: 兼容数据集中管理
    details: 类似 MDN 的 browser-compat-data：data/compat.json 是唯一事实来源，页面用 {{Compat}}、{{Members}} 宏自动生成表格。
---
