---
title: joining()
compat: java.util.stream.Collectors#joining
generated: true
---

# joining()

`Collectors` 的 `joining` 是静态方法，不接收参数，返回 `Collector<CharSequence, ?, String>`，共 3 个重载。

```java
public static Collector<CharSequence, ?, String> joining()
public static Collector<CharSequence, ?, String> joining(CharSequence delimiter)
public static Collector<CharSequence, ?, String> joining(CharSequence delimiter, CharSequence prefix, CharSequence suffix)
```

> 规范原文：Returns a Collector that concatenates the input elements into a String, in encounter order

> 其余重载：Returns a Collector that concatenates the input elements, separated by the specified delimiter, in encounter order

> 其余重载：Returns a Collector that concatenates the input elements, separated by the specified delimiter, with the specified prefix and suffix, in encounter order

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>delimiter</code></dt>
<dd>the delimiter to be used between each element</dd>
<dt><code>prefix</code></dt>
<dd>the sequence of characters to be used at the beginning of the joined result</dd>
<dt><code>suffix</code></dt>
<dd>the sequence of characters to be used at the end of the joined result</dd>
</dl>

## 返回值

- a Collector that concatenates the input elements into a String, in encounter order
- A Collector which concatenates CharSequence elements, separated by the specified delimiter, in encounter order

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collectors#joining, java.util.stream.Collectors#joining-CharSequence, java.util.stream.Collectors#joining-CharSequence-CharSequence-CharSequence}}

## 参见

- {{Jref java.util.stream.Collectors#averagingDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collectors#averagingInt}} —— 同类的方法，放在一起看更清楚
- [`Collectors`](../index.md) —— 这个类型的全部成员