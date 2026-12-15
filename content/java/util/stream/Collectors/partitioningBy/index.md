---
title: partitioningBy()
compat: java.util.stream.Collectors#partitioningBy
generated: true
---

# partitioningBy()

`Collectors` 的 `partitioningBy` 是静态方法，接收 1 个参数，返回 `Collector<T, ?, Map<Boolean, List<T>>>`，共 2 个重载。

```java
public static Collector<T, ?, Map<Boolean, List<T>>> partitioningBy(java.util.function.Predicate<? super T> predicate)
public static Collector<T, ?, Map<Boolean, D>> partitioningBy(java.util.function.Predicate<? super T> predicate, java.util.stream.Collector<? super T, A, D> downstream)
```

> 规范原文：Returns a Collector which partitions the input elements according to a Predicate, and organizes them into a Map&lt;Boolean, List&lt;T&gt;&gt;. There are no guarantees on the type, mutability, serializability, or thread-safety of the Map returned

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>a predicate used for classifying input elements</dd>
<dt><code>downstream</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

a Collector implementing the partitioning operation

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collectors#partitioningBy-Predicate, java.util.stream.Collectors#partitioningBy-Predicate-CollectorsuperT-T-D}}

## 参见

- {{Jref java.util.stream.Collectors#averagingDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collectors#averagingInt}} —— 同类的方法，放在一起看更清楚
- [`Collectors`](../index.md) —— 这个类型的全部成员