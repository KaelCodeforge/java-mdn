---
title: groupingByConcurrent()
compat: java.util.stream.Collectors#groupingByConcurrent
generated: true
---

# groupingByConcurrent()

`Collectors` 的 `groupingByConcurrent` 是静态方法，接收 2 个参数，返回 `Collector<T, ?, ConcurrentMap<K, List<T>>>`，共 3 个重载。

```java
public static Collector<T, ?, ConcurrentMap<K, List<T>>> groupingByConcurrent(java.util.function.Function<? super T, ? extends K>)
public static Collector<T, ?, ConcurrentMap<K, D>> groupingByConcurrent(java.util.function.Function<? super T, ? extends K>, java.util.stream.Collector<? super T, A, D>)
public static Collector<T, ?, M> groupingByConcurrent(java.util.function.Function<? super T, ? extends K>, java.util.function.Supplier<M>, java.util.stream.Collector<? super T, A, D>)
```

> 规范原文：Returns a concurrent Collector implementing a cascaded "group by" operation on input elements of type T, grouping elements according to a classification function, and then performing a reduction operation on the values associated with a given key using the specified downstream Collector. This is a concurrent and unordered Collector. The classification function maps elements to some key type K. The…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of the input elements</dd>
<dt><code>&lt;K&gt;</code></dt>
<dd>the type of the keys</dd>
<dt><code>&lt;A&gt;</code></dt>
<dd>the intermediate accumulation type of the downstream collector</dd>
<dt><code>&lt;D&gt;</code></dt>
<dd>the result type of the downstream reduction</dd>
<dt><code>classifier</code></dt>
<dd>a classifier function mapping input elements to keys</dd>
<dt><code>downstream</code></dt>
<dd>a Collector implementing the downstream reduction</dd>
</dl>

## 返回值

a concurrent, unordered Collector implementing the cascaded group-by operation

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collectors#groupingByConcurrent-FunctionsuperT-extendsK, java.util.stream.Collectors#groupingByConcurrent-FunctionsuperT-extendsK-CollectorsuperT-T-D, java.util.stream.Collectors#groupingByConcurrent-FunctionsuperT-extendsK-Supplier-CollectorsuperT-T-D}}

## 参见

- {{Jref java.util.stream.Collectors#averagingDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collectors#averagingInt}} —— 同类的方法，放在一起看更清楚
- [`Collectors`](../index.md) —— 这个类型的全部成员