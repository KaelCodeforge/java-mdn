---
title: rotate()
compat: java.util.Collections#rotate
generated: true
---

# rotate()

`Collections` 的 `rotate` 是静态方法，接收 2 个参数。

```java
public static void rotate(java.util.List<?> list, int distance)
```

> 规范原文：Rotates the elements in the specified list by the specified distance. After calling this method, the element at index i will be the element previously at index (i - distance) mod list.size(), for all values of i between 0 and list.size()-1, inclusive. (This method has no effect on the size of the list.) For example, suppose list comprises [t, a, n, k, s]. After invoking Collections.rotate(list, 1)…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>list</code></dt>
<dd>the list to be rotated</dd>
<dt><code>distance</code></dt>
<dd>the distance to rotate the list. There are no constraints on this value; it may be zero, n…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified list or its list-iterator does not support the set op… | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#rotate}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员