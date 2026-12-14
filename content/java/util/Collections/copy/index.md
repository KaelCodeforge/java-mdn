---
title: copy()
compat: java.util.Collections#copy
generated: true
---

# copy()

`Collections` 的 `copy` 是静态方法，接收 2 个参数。

```java
public static void copy(java.util.List<? super T>, java.util.List<? extends T>)
```

> 规范原文：Copies all of the elements from one list into another. After the operation, the index of each copied element in the destination list will be identical to its index in the source list. The destination list must be at least as long as the source list. If it is longer, the remaining elements in the destination list are unaffected. This method runs in linear time

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the lists</dd>
<dt><code>dest</code></dt>
<dd>The destination list</dd>
<dt><code>src</code></dt>
<dd>The source list</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the destination list is too small to contain the entire source List | `IndexOutOfBoundsException` |
| if the destination list's list-iterator does not support the set opera… | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#copy}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员