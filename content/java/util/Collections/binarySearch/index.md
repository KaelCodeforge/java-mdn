---
title: binarySearch()
compat: java.util.Collections#binarySearch
generated: true
---

# binarySearch()

`Collections` 的 `binarySearch` 是静态方法，接收 2 个参数，返回 `int`，共 2 个重载。

```java
public static int binarySearch(java.util.List<? extends java.lang.Comparable<? super T>>, T)
public static int binarySearch(java.util.List<? extends T>, T, java.util.Comparator<? super T>)
```

> 规范原文：Searches the specified list for the specified object using the binary search algorithm. The list must be sorted into ascending order according to the ordering of its elements (as by the #sort(List) method) prior to making this call. If it is not sorted, the results are undefined. If the list contains multiple elements equal to the specified object, there is no guarantee which one will be found. Th…

> 其余重载：Searches the specified list for the specified object using the binary search algorithm. The list must be sorted into ascending order according to the specified comparator (as by the Comparator) method), prior to making this call. If it is not sorted, the results are undefined. If the list contains m…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the list</dd>
<dt><code>list</code></dt>
<dd>the list to be searched</dd>
<dt><code>key</code></dt>
<dd>the key to be searched for</dd>
<dt><code>c</code></dt>
<dd>the comparator by which the list is ordered. A null value indicates that the elements' ord…</dd>
</dl>

## 返回值

the index of the search key, if it is contained in the list; otherwise, (-(insertion point) - 1). The insertion point is defined as the point at which the key would be inserted into the list: the index of the first element greater than the key, or list.size() if all elements in the list are less tha…

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the list contains elements that are not mutually comparable (for ex… | `ClassCastException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#binarySearch-Comparable-T, java.util.Collections#binarySearch-List-T-Comparator}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员