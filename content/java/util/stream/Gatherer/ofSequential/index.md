---
title: ofSequential()
compat: java.util.stream.Gatherer#ofSequential
generated: true
---

# ofSequential()

```java
public static Gatherer<T, A, R> ofSequential(java.util.function.Supplier<A> initializer, java.util.stream.Gatherer.Integrator<A, T, R> integrator)
public static Gatherer<T, A, R> ofSequential(java.util.function.Supplier<A> initializer, java.util.stream.Gatherer.Integrator<A, T, R> integrator, java.util.function.BiConsumer<A, java.util.stream.Gatherer.Downstream<? super R>> finisher)
public static Gatherer<T, Void, R> ofSequential(java.util.stream.Gatherer.Integrator<java.lang.Void, T, R> integrator)
public static Gatherer<T, Void, R> ofSequential(java.util.stream.Gatherer.Integrator<java.lang.Void, T, R> integrator, java.util.function.BiConsumer<java.lang.Void, java.util.stream.Gatherer.Downstream<? super R>> finisher)
```

## 描述

由给定函数组装一个仅顺序求值的 Gatherer

`Gatherer` 的 `ofSequential` 是静态方法，共 4 个重载。

> 规范原文：Returns a new, sequential, Gatherer described by the given initializer and integrator

> 其余重载：Returns a new, sequential, Gatherer described by the given initializer, integrator, and finisher

> 其余重载：Returns a new, sequential, and stateless Gatherer described by the given integrator

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>initializer</code></dt>
<dd>the initializer function for the new gatherer</dd>
<dt><code>integrator</code></dt>
<dd>the integrator function for the new gatherer</dd>
<dt><code>finisher</code></dt>
<dd>the finisher function for the new gatherer</dd>
</dl>

## 返回值

the new Gatherer

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if any argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#ofSequential-Supplier-GathererIntegratorA-T-R, java.util.stream.Gatherer#ofSequential-Supplier-GathererIntegratorA-T-R-BiConsumerA-GathererDownstream, java.util.stream.Gatherer#ofSequential-Void-T-R, java.util.stream.Gatherer#ofSequential-Void-T-R-Void-GathererDownstream}}

## 参见

- {{Jref java.util.stream.Gatherer#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherer#combiner}} —— 同类的方法，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员