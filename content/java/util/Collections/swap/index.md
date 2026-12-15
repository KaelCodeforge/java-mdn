---
title: swap()
compat: java.util.Collections#swap
generated: true
---

# swap()

`Collections` 的 `swap` 是静态方法，接收 3 个参数。

```java
public static void swap(java.util.List<?> list, int index, int otherIndex)
```

> 规范原文：Swaps the elements at the specified positions in the specified list. (If the specified positions are equal, invoking this method leaves the list unchanged.)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>list</code></dt>
<dd>The list in which to swap elements</dd>
<dt><code>index</code></dt>
<dd>the index of one element to be swapped</dd>
<dt><code>otherIndex</code></dt>
<dd>the index of the other element to be swapped</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if either i or j is out of range (i 0 || i = list.size() || j 0 || j =… | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#swap}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员