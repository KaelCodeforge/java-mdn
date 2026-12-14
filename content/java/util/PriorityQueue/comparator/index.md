---
title: comparator()
compat: java.util.PriorityQueue#comparator
generated: true
---

# comparator()

`PriorityQueue` 的 `comparator` 是实例方法，不接收参数，返回 `Comparator<? super E>`。

```java
public Comparator<? super E> comparator()
```

> 规范原文：Returns the comparator used to order the elements in this queue, or null if this queue is sorted according to the ordering of its elements

## 返回值

the comparator used to order this queue, or null if this queue is sorted according to the natural ordering of its elements

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PriorityQueue#comparator}}

## 参见

- {{Jref java.util.PriorityQueue#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.PriorityQueue#clear}} —— 同类的方法，放在一起看更清楚
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员