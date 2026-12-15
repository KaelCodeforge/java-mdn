---
title: addAll()
compat: java.util.LinkedList#addAll
generated: true
---

# addAll()

`LinkedList` 的 `addAll` 是实例方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public boolean addAll(java.util.Collection<? extends E> collection)
public boolean addAll(int index, java.util.Collection<? extends E> collection)
```

> 规范原文：Appends all of the elements in the specified collection to the end of this list, in the order that they are returned by the specified collection's iterator. The behavior of this operation is undefined if the specified collection is modified while the operation is in progress. (Note that this will occur if the specified collection is this list, and it's nonempty.)

> 其余重载：Inserts all of the elements in the specified collection into this list, starting at the specified position. Shifts the element currently at that position (if any) and any subsequent elements to the right (increases their indices). The new elements will appear in the list in the order that they are r…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>collection containing elements to be added to this list</dd>
<dt><code>index</code></dt>
<dd>index at which to insert the first element from the specified collection</dd>
</dl>

## 返回值

true if this list changed as a result of the call

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified collection is null | `NullPointerException` |
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedList#addAll-Collection, java.util.LinkedList#addAll-int-Collection}}

## 参见

- {{Jref java.util.LinkedList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedList#addFirst}} —— 同类的方法，放在一起看更清楚
- [`LinkedList`](../index.md) —— 这个类型的全部成员