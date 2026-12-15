---
title: ArrayDeque(...)
compat: java.util.ArrayDeque#constructors
generated: true
---

# ArrayDeque(...)

`ArrayDeque` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public ArrayDeque()
public ArrayDeque(java.util.Collection<? extends E> collection)
public ArrayDeque(int numElements)
```

> 规范原文：Constructs an empty array deque with an initial capacity sufficient to hold 16 elements

> 其余重载：Constructs a deque containing the elements of the specified collection, in the order they are returned by the collection's iterator. (The first element returned by the collection's iterator becomes the first element, or front of the deque.)

> 其余重载：Constructs an empty array deque with an initial capacity sufficient to hold the specified number of elements

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>the collection whose elements are to be placed into the deque</dd>
<dt><code>numElements</code></dt>
<dd>lower bound on initial capacity of the deque</dd>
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

{{Compat java.util.ArrayDeque#ArrayDeque, java.util.ArrayDeque#ArrayDeque-Collection, java.util.ArrayDeque#ArrayDeque-int}}

## 参见

- {{Jref java.util.ArrayDeque#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ArrayDeque#addFirst}} —— 同类的方法，放在一起看更清楚
- [`ArrayDeque`](../index.md) —— 这个类型的全部成员