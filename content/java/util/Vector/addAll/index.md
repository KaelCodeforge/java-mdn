---
title: addAll()
compat: java.util.Vector#addAll
generated: true
---

# addAll()

`Vector` 的 `addAll` 是实例方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public boolean addAll(java.util.Collection<? extends E> collection)
public boolean addAll(int index, java.util.Collection<? extends E> collection)
```

> 规范原文：Appends all of the elements in the specified Collection to the end of this Vector, in the order that they are returned by the specified Collection's Iterator. The behavior of this operation is undefined if the specified Collection is modified while the operation is in progress. (This implies that the behavior of this call is undefined if the specified Collection is this Vector, and this Vector is…

> 其余重载：Inserts all of the elements in the specified Collection into this Vector at the specified position. Shifts the element currently at that position (if any) and any subsequent elements to the right (increases their indices). The new elements will appear in the Vector in the order that they are returne…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>elements to be inserted into this Vector</dd>
<dt><code>index</code></dt>
<dd>index at which to insert the first element from the specified collection</dd>
</dl>

## 返回值

true if this Vector changed as a result of the call

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified collection is null | `NullPointerException` |
| if the index is out of range (index &lt; 0 || index &gt; size()) | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#addAll-Collection, java.util.Vector#addAll-int-Collection}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addElement}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员