---
title: synchronizedSortedSet()
compat: java.util.Collections#synchronizedSortedSet
generated: true
---

# synchronizedSortedSet()

`Collections` 的 `synchronizedSortedSet` 是静态方法，接收 1 个参数，返回 `SortedSet<T>`。

```java
public static SortedSet<T> synchronizedSortedSet(java.util.SortedSet<T>)
```

> 规范原文：Returns a synchronized (thread-safe) sorted set backed by the specified sorted set. In order to guarantee serial access, it is critical that all access to the backing sorted set is accomplished through the returned sorted set (or its views). It is imperative that the user manually synchronize on the returned sorted set when iterating over it or any of its subSet, headSet, or tailSet views. &lt;pre…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the set</dd>
<dt><code>s</code></dt>
<dd>the sorted set to be "wrapped" in a synchronized sorted set</dd>
</dl>

## 返回值

a synchronized view of the specified sorted set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#synchronizedSortedSet}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员