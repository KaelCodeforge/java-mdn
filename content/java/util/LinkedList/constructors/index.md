---
title: LinkedList(...)
compat: java.util.LinkedList#constructors
generated: true
---

# LinkedList(...)

`LinkedList` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public LinkedList()
public LinkedList(java.util.Collection<? extends E>)
```

> 规范原文：Doubly-linked list implementation of the List and Deque interfaces. Implements all optional list operations, and permits all elements (including null). All of the operations perform as could be expected for a doubly-linked list. Operations that index into the list will traverse the list from the beginning or the end, whichever is closer to the specified index. Note that this implementation is not…

> 其余重载：Constructs a list containing the elements of the specified collection, in the order they are returned by the collection's iterator

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>the type of elements held in this collection</dd>
<dt><code>c</code></dt>
<dd>the collection whose elements are to be placed into this list</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified collection is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedList#LinkedList, java.util.LinkedList#LinkedList-Collection}}

## 参见

- {{Jref java.util.LinkedList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedList#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`LinkedList`](../index.md) —— 这个类型的全部成员