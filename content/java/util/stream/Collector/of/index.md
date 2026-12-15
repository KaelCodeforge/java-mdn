---
title: of()
compat: java.util.stream.Collector#of
generated: true
---

# of()

用 supplier/accumulator/combiner/finisher 四件套拼一个收集器

`Collector` 的 `of` 是静态方法，接收 5 个参数，返回 `Collector<T, A, R>`，共 2 个重载。

```java
public static Collector<T, A, R> of(java.util.function.Supplier<A> supplier, java.util.function.BiConsumer<A, T> consumer, java.util.function.BinaryOperator<A> func, java.util.function.Function<A, R> otherFunc, java.util.stream.Collector.Characteristics[] array)
public static Collector<T, R, R> of(java.util.function.Supplier<R> supplier, java.util.function.BiConsumer<R, T> consumer, java.util.function.BinaryOperator<R> func, java.util.stream.Collector.Characteristics[] array)
```

> 规范原文：Returns a new Collector described by the given supplier, accumulator, combiner, and finisher functions

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>The supplier function for the new collector</dd>
<dt><code>consumer</code></dt>
<dd>The accumulator function for the new collector</dd>
<dt><code>func</code></dt>
<dd>The combiner function for the new collector</dd>
<dt><code>otherFunc</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>array</code></dt>
<dd>The finisher function for the new collector</dd>
</dl>

## 返回值

the new Collector

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if any argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collector#of-Supplier-BiConsumerA-T-BinaryOperator-FunctionA-R-CollectorCharacteristics, java.util.stream.Collector#of-Supplier-BiConsumerR-T-BinaryOperator-CollectorCharacteristics}}

## 参见

- {{Jref java.util.stream.Collector#accumulator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collector#characteristics}} —— 同类的方法，放在一起看更清楚
- [`Collector`](../index.md) —— 这个类型的全部成员