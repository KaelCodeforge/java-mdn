---
title: of()
compat: java.util.stream.Collector#of
generated: true
---

# of()

用 supplier/accumulator/combiner/finisher 四件套拼一个收集器

`Collector` 的 `of` 是静态方法，接收 7 个参数，返回 `Collector<T, A, R>`，共 2 个重载。

```java
public static Collector<T, A, R> of(java.util.function.Supplier<A>, java.util.function.BiConsumer<A, T>, java.util.function.BinaryOperator<A>, java.util.function.Function<A, R>, java.util.stream.Collector.Characteristics[])
public static Collector<T, R, R> of(java.util.function.Supplier<R>, java.util.function.BiConsumer<R, T>, java.util.function.BinaryOperator<R>, java.util.stream.Collector.Characteristics[])
```

> 规范原文：Returns a new Collector described by the given supplier, accumulator, combiner, and finisher functions

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>The supplier function for the new collector</dd>
<dt><code>accumulator</code></dt>
<dd>The accumulator function for the new collector</dd>
<dt><code>combiner</code></dt>
<dd>The combiner function for the new collector</dd>
<dt><code>finisher</code></dt>
<dd>The finisher function for the new collector</dd>
<dt><code>characteristics</code></dt>
<dd>The collector characteristics for the new collector</dd>
<dt><code>&lt;T&gt;</code></dt>
<dd>The type of input elements for the new collector</dd>
<dt><code>&lt;A&gt;</code></dt>
<dd>The intermediate accumulation type of the new collector</dd>
<dt><code>&lt;R&gt;</code></dt>
<dd>The final result type of the new collector</dd>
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