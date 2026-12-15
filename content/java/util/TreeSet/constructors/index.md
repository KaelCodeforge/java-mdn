---
title: TreeSet(...)
compat: java.util.TreeSet#constructors
generated: true
---

# TreeSet(...)

`TreeSet` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public TreeSet()
public TreeSet(java.util.Collection<? extends E> collection)
public TreeSet(java.util.Comparator<? super E> comparator)
public TreeSet(java.util.SortedSet<E> set)
```

> 规范原文：Constructs a new, empty tree set, sorted according to the natural ordering of its elements. All elements inserted into the set must implement the Comparable interface. Furthermore, all such elements must be mutually comparable: e1.compareTo(e2) must not throw a ClassCastException for any elements e1 and e2 in the set. If the user attempts to add an element to the set that violates this constraint…

> 其余重载：Constructs a new tree set containing the elements in the specified collection, sorted according to the natural ordering of its elements. All elements inserted into the set must implement the Comparable interface. Furthermore, all such elements must be mutually comparable: e1.compareTo(e2) must not t…

> 其余重载：Constructs a new, empty tree set, sorted according to the specified comparator. All elements inserted into the set must be mutually comparable by the specified comparator: comparator.compare(e1, e2) must not throw a ClassCastException for any elements e1 and e2 in the set. If the user attempts to ad…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>collection whose elements will comprise the new set</dd>
<dt><code>comparator</code></dt>
<dd>the comparator that will be used to order this set. If null, the ordering of the elements…</dd>
<dt><code>set</code></dt>
<dd>sorted set whose elements will comprise the new set</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the elements in c are not Comparable, or are not mutually comparabl… | `ClassCastException` |
| if the specified collection is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeSet#TreeSet, java.util.TreeSet#TreeSet-Collection, java.util.TreeSet#TreeSet-Comparator, java.util.TreeSet#TreeSet-SortedSet}}

## 参见

- {{Jref java.util.TreeSet#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeSet#addAll}} —— 同类的方法，放在一起看更清楚
- [`TreeSet`](../index.md) —— 这个类型的全部成员