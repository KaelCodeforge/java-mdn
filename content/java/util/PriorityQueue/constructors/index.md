---
title: PriorityQueue(...)
compat: java.util.PriorityQueue#constructors
generated: true
---

# PriorityQueue(...)

`PriorityQueue` 的构造器重载组，共 7 个重载，参数形状见下面的签名块。

```java
public PriorityQueue()
public PriorityQueue(java.util.Collection<? extends E> collection)
public PriorityQueue(java.util.Comparator<? super E> comparator)
public PriorityQueue(java.util.PriorityQueue<? extends E> queue)
public PriorityQueue(java.util.SortedSet<? extends E> set)
public PriorityQueue(int initialCapacity)
public PriorityQueue(int initialCapacity, java.util.Comparator<? super E> comparator)
```

> 规范原文：Priority queue represented as a balanced binary heap: the two children of queue[n] are queue[2*n+1] and queue[2*(n+1)]. The priority queue is ordered by comparator, or by the elements' natural ordering, if comparator is null: For each node n in the heap and each descendant d of n, n &lt;= d. The element with the lowest value is in queue[0], assuming the queue is nonempty

> 其余重载：Creates a PriorityQueue containing the elements in the specified collection. If the specified collection is an instance of a SortedSet or is another PriorityQueue, this priority queue will be ordered according to the same ordering. Otherwise, this priority queue will be ordered according to the orde…

> 其余重载：Creates a PriorityQueue with the default initial capacity and whose elements are ordered according to the specified comparator

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>the collection whose elements are to be placed into this priority queue</dd>
<dt><code>comparator</code></dt>
<dd>the comparator that will be used to order this priority queue. If null, the ordering of th…</dd>
<dt><code>queue</code></dt>
<dd>the priority queue whose elements are to be placed into this priority queue</dd>
<dt><code>set</code></dt>
<dd>the sorted set whose elements are to be placed into this priority queue</dd>
<dt><code>initialCapacity</code></dt>
<dd>the initial capacity for this priority queue</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if elements of the specified collection cannot be compared to one anot… | `ClassCastException` |
| if the specified collection or any of its elements are null | `NullPointerException` |
| if initialCapacity is less than 1 | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PriorityQueue#PriorityQueue, java.util.PriorityQueue#PriorityQueue-Collection, java.util.PriorityQueue#PriorityQueue-Comparator, java.util.PriorityQueue#PriorityQueue-PriorityQueue, java.util.PriorityQueue#PriorityQueue-SortedSet, java.util.PriorityQueue#PriorityQueue-int, java.util.PriorityQueue#PriorityQueue-int-Comparator}}

## 参见

- {{Jref java.util.PriorityQueue#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.PriorityQueue#clear}} —— 同类的方法，放在一起看更清楚
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员