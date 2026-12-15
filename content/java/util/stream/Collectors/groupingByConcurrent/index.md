---
title: groupingByConcurrent()
compat: java.util.stream.Collectors#groupingByConcurrent
generated: true
---

# groupingByConcurrent()

`Collectors` 的 `groupingByConcurrent` 是静态方法，接收 1 个参数，返回 `Collector<T, ?, ConcurrentMap<K, List<T>>>`，共 3 个重载。

```java
public static Collector<T, ?, ConcurrentMap<K, List<T>>> groupingByConcurrent(java.util.function.Function<? super T, ? extends K> classifier)
public static Collector<T, ?, ConcurrentMap<K, D>> groupingByConcurrent(java.util.function.Function<? super T, ? extends K> classifier, java.util.stream.Collector<? super T, A, D> downstream)
public static Collector<T, ?, M> groupingByConcurrent(java.util.function.Function<? super T, ? extends K> classifier, java.util.function.Supplier<M> mapFactory, java.util.stream.Collector<? super T, A, D> downstream)
```

> 规范原文：Returns a concurrent Collector implementing a cascaded "group by" operation on input elements of type T, grouping elements according to a classification function, and then performing a reduction operation on the values associated with a given key using the specified downstream Collector. This is a concurrent and unordered Collector. The classification function maps elements to some key type K. The…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>classifier</code></dt>
<dd>a classifier function mapping input elements to keys</dd>
<dt><code>downstream</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>mapFactory</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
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