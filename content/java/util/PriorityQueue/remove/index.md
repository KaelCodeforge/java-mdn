---
title: remove()
compat: java.util.PriorityQueue#remove
generated: true
---

# remove()

`PriorityQueue` 的 `remove` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean remove(Object object)
```

> 规范原文：Removes a single instance of the specified element from this queue, if it is present. More formally, removes an element e such that o.equals(e), if this queue contains one or more such elements. Returns true if and only if this queue contained the specified element (or equivalently, if this queue changed as a result of the call)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>element to be removed from this queue, if present</dd>
</dl>

## 返回值

true if this queue changed as a result of the call

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PriorityQueue#remove}}

## 参见

- {{Jref java.util.PriorityQueue#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.PriorityQueue#clear}} —— 同类的方法，放在一起看更清楚
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员