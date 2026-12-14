---
title: sort()
compat: java.util.Collections#sort
generated: true
---

# sort()

`Collections` 的 `sort` 是静态方法，接收 1 个参数，共 2 个重载。

```java
public static void sort(java.util.List<T>)
public static void sort(java.util.List<T>, java.util.Comparator<? super T>)
```

> 规范原文：Sorts the specified list into ascending order, according to the ordering of its elements. All elements in the list must implement the Comparable interface. Furthermore, all elements in the list must be mutually comparable (that is, e1.compareTo(e2) must not throw a ClassCastException for any elements e1 and e2 in the list). This sort is guaranteed to be stable: equal elements will not be reordered…

> 其余重载：Sorts the specified list according to the order induced by the specified comparator. All elements in the list must be mutually comparable using the specified comparator (that is, c.compare(e1, e2) must not throw a ClassCastException for any elements e1 and e2 in the list). This sort is guaranteed to…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the list</dd>
<dt><code>list</code></dt>
<dd>the list to be sorted</dd>
<dt><code>c</code></dt>
<dd>the comparator to determine the order of the list. A null value indicates that the element…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the list contains elements that are not mutually comparable (for ex… | `ClassCastException` |
| if the specified list's list-iterator does not support the set operati… | `UnsupportedOperationException` |
| (optional) if the implementation detects that the natural ordering of… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#sort-List, java.util.Collections#sort-List-Comparator}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员