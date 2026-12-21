---
layout: home

hero:
  name: Java 参考
  text: 读得懂的 API，信得过的示例
  tagline: 26 个 JDK 版本的兼容表一目了然 · 每个示例都由真实 JDK 编译运行后注入文档
  image:
    src: /hero-code.svg
    alt: 一段 Java 代码与其真实运行输出

features:
  - icon: '01'
    title: 版本兼容一目了然
    details: 每个成员都有逐版本的支持表，从哪个版本开始可用一眼能认出来。
  - icon: '02'
    title: 示例不是手写的
    details: examples/**.java 里的代码由 scripts/doctest.py 用真实 JDK 编译运行，输出原样注入文档，CI 里逐块校验。
  - icon: '03'
    title: 兼容数据集中管理
    details: 类似 MDN 的 browser-compat-data：data/compat.json 是唯一事实来源，页面用 {{Compat}}、{{Members}} 宏自动生成表格。
---

{{Stats}}

## 覆盖范围

本站是 **Java 标准库 API 参考**：每个类型、每个成员各占一页，事实取自 OpenJDK 源码 javadoc、真实 JDK 反射与真实运行结果。版本基线为 **JDK 25 LTS**，1.0 到 25 每个成员的可用性见各页的兼容表。详见 [关于本站](./about.md)。

{{Scope}}
