---
title: ensureCapacity()
compat: java.util.Vector#ensureCapacity
generated: true
---

# ensureCapacity()

`Vector` 的 `ensureCapacity` 是实例方法，接收 1 个参数。

```java
public void ensureCapacity(int minCapacity)
```

> 规范原文：Increases the capacity of this vector, if necessary, to ensure that it can hold at least the number of components specified by the minimum capacity argument. If the current capacity of this vector is less than minCapacity, then its capacity is increased by replacing its internal data array, kept in the field elementData, with a larger one. The size of the new data array will be the old size plus c…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>minCapacity</code></dt>
<dd>the desired minimum capacity</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#ensureCapacity}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员