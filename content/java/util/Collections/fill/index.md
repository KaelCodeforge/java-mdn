---
title: fill()
compat: java.util.Collections#fill
generated: true
---

# fill()

`Collections` 的 `fill` 是静态方法，接收 2 个参数。

```java
public static void fill(java.util.List<? super T>, T)
```

> 规范原文：Replaces all of the elements of the specified list with the specified element. This method runs in linear time

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the list</dd>
<dt><code>list</code></dt>
<dd>the list to be filled with the specified element</dd>
<dt><code>obj</code></dt>
<dd>The element with which to fill the specified list</dd>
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

{{Compat java.util.Collections#fill}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员