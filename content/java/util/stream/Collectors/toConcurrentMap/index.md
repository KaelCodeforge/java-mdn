---
title: toConcurrentMap()
compat: java.util.stream.Collectors#toConcurrentMap
generated: true
---

# toConcurrentMap()

`Collectors` 的 `toConcurrentMap` 是静态方法，接收 2 个参数，返回 `Collector<T, ?, ConcurrentMap<K, U>>`，共 3 个重载。

```java
public static Collector<T, ?, ConcurrentMap<K, U>> toConcurrentMap(java.util.function.Function<? super T, ? extends K> keyMapper, java.util.function.Function<? super T, ? extends U> valueMapper)
public static Collector<T, ?, ConcurrentMap<K, U>> toConcurrentMap(java.util.function.Function<? super T, ? extends K> keyMapper, java.util.function.Function<? super T, ? extends U> valueMapper, java.util.function.BinaryOperator<U> mergeFunction)
public static Collector<T, ?, M> toConcurrentMap(java.util.function.Function<? super T, ? extends K> keyMapper, java.util.function.Function<? super T, ? extends U> valueMapper, java.util.function.BinaryOperator<U> mergeFunction, java.util.function.Supplier<M> mapSupplier)
```

> 规范原文：Returns a concurrent Collector that accumulates elements into a ConcurrentMap whose keys and values are the result of applying the provided mapping functions to the input elements. If the mapped keys contains duplicates (according to Object#equals(Object)), the value mapping function is applied to each equal element, and the results are merged using the provided merging function. The ConcurrentMap…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>keyMapper</code></dt>
<dd>a mapping function to produce keys</dd>
<dt><code>valueMapper</code></dt>
<dd>a mapping function to produce values</dd>
<dt><code>mergeFunction</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>mapSupplier</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

a concurrent, unordered Collector which collects elements into a ConcurrentMap whose keys are the result of applying a key mapping function to the input elements, and whose values are the result of applying a value mapping function to all input elements equal to the key and combining them using the…

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collectors#toConcurrentMap-FunctionsuperT-extendsK-FunctionsuperT-extendsU, java.util.stream.Collectors#toConcurrentMap-FunctionsuperT-extendsK-FunctionsuperT-extendsU-BinaryOperator, java.util.stream.Collectors#toConcurrentMap-FunctionsuperT-extendsK-FunctionsuperT-extendsU-BinaryOperator-Supplier}}

## 参见

- {{Jref java.util.stream.Collectors#averagingDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collectors#averagingInt}} —— 同类的方法，放在一起看更清楚
- [`Collectors`](../index.md) —— 这个类型的全部成员