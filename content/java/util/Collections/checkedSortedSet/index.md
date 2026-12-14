---
title: checkedSortedSet()
compat: java.util.Collections#checkedSortedSet
generated: true
---

# checkedSortedSet()

`Collections` 的 `checkedSortedSet` 是静态方法，接收 2 个参数，返回 `SortedSet<E>`。

```java
public static SortedSet<E> checkedSortedSet(java.util.SortedSet<E>, Class<E>)
```

> 规范原文：Returns a dynamically typesafe view of the specified sorted set. Any attempt to insert an element of the wrong type will result in an immediate ClassCastException. Assuming a sorted set contains no incorrectly typed elements prior to the time a dynamically typesafe view is generated, and that all subsequent access to the sorted set takes place through the view, it is guaranteed that the sorted set…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>the class of the objects in the set</dd>
<dt><code>s</code></dt>
<dd>the sorted set for which a dynamically typesafe view is to be returned</dd>
<dt><code>type</code></dt>
<dd>the type of element that s is permitted to hold</dd>
</dl>

## 返回值

a dynamically typesafe view of the specified sorted set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#checkedSortedSet}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员