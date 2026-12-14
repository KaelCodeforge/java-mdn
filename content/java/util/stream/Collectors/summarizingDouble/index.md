---
title: summarizingDouble()
compat: java.util.stream.Collectors#summarizingDouble
generated: true
---

# summarizingDouble()

`Collectors` 的 `summarizingDouble` 是静态方法，接收 1 个参数，返回 `Collector<T, ?, DoubleSummaryStatistics>`。

```java
public static Collector<T, ?, DoubleSummaryStatistics> summarizingDouble(java.util.function.ToDoubleFunction<? super T>)
```

> 规范原文：Returns a Collector which applies an double-producing mapping function to each input element, and returns summary statistics for the resulting values

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of the input elements</dd>
<dt><code>mapper</code></dt>
<dd>a mapping function to apply to each element</dd>
</dl>

## 返回值

a Collector implementing the summary-statistics reduction

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collectors#summarizingDouble}}

## 参见

- {{Jref java.util.stream.Collectors#averagingDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collectors#averagingInt}} —— 同类的方法，放在一起看更清楚
- [`Collectors`](../index.md) —— 这个类型的全部成员