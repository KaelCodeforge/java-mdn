---
title: sort()
compat: java.util.List#sort
generated: true
---

# sort()

用比较器就地排序，元素要可变且可比较

`List` 的 `sort` 是实例方法，接收 1 个参数。

```java
public void sort(java.util.Comparator<? super E> comparator)
```

> 规范原文：Sorts this list according to the order induced by the specified Comparator. All elements in this list must be mutually comparable using the specified comparator (that is, c.compare(e1, e2) must not throw a ClassCastException for any elements e1 and e2 in the list). If the specified comparator is null then all elements in this list must implement the Comparable interface and the elements' ordering…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>the Comparator used to compare list elements. A null value indicates that the elements' or…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the list contains elements that are not mutually comparable using t… | `ClassCastException` |
| if the list's list-iterator does not support the set operation | `UnsupportedOperationException` |
| (&lt;a href="Collection.html#optional-restrictions"&gt;optional&lt;/a&… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.List#sort}}

## 参见

- {{Jref java.util.List#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.List#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`List`](../index.md) —— 这个类型的全部成员