---
title: java.util
---

# java.util

**`java.util`** 是 Java 的工具包：集合框架（`List`、`Set`、`Map`、`Queue`）、日期时间、随机数、正则、数组与集合的工具类都在这里。写业务代码时 `import` 最多的包就是它。

## 描述

`java.lang` 提供语言绕不开的类型，`java.util` 提供**容器和工具**。两者的分工可以这么记：`String`、`Object`、`Integer` 在 `java.lang`，而 `ArrayList`、`HashMap`、`Arrays`、`Collections`、`Objects` 在 `java.util`。

这个包大致分几块：

| 分区 | 代表类型 | 用途 |
|---|---|---|
| 集合框架 | `Collection`、`List`、`Set`、`Map`、`Iterator` | 存一组元素，按序、按唯一性、按键值组织 |
| 数组与集合工具 | `Arrays`、`Collections`、`Objects` | 全是静态方法，不实例化，就地处理数组/集合 |
| 日期时间 | `Date`、`Calendar`、`TimeZone` | 老 API，新代码一般用 `java.time` |
| 杂项 | `Optional`、`Random`、`UUID`、`Scanner`、`StringTokenizer`、`BitSet`、`Properties`、`Locale` | 各管一摊 |

范围说明：`java.util.concurrent`、`java.util.function`、`java.util.stream`、`java.util.regex`、`java.util.jar`、`java.util.zip`、`java.util.logging`、`java.util.prefs` 都是 `java.util` 的**子包**，各算一个包，不在本页范围内。`ArrayList` 是 `java.util` 的类，但它的并发版本 `CopyOnWriteArrayList` 在 `java.util.concurrent` 里。

## 类型清单

本包类型数量大，页面按需补写，先把最常用的静态工具类写完整：

| 类型 | 说明 |
|---|---|
| [`Arrays`](./Arrays/index.md) | 数组的静态工具箱：排序、二分查找、复制、填充、比较、转字符串、装箱成 `List`、转成 `Stream` |

其余类型（`Collection`、`List`、`ArrayList`、`HashMap`、`Collections`、`Objects`、`Optional` 等）还没开写，左栏暂时只有 `Arrays`。
