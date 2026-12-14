---
title: iterator()
compat: java.util.ArrayDeque#iterator
generated: true
---

# iterator()

`ArrayDeque` 的 `iterator` 是实例方法，不接收参数，返回 `Iterator<E>`。

```java
public Iterator<E> iterator()
```

> 规范原文：Returns an iterator over the elements in this deque. The elements will be ordered from first (head) to last (tail). This is the same order that elements would be dequeued (via successive calls to #remove or popped (via successive calls to #pop)

## 返回值

an iterator over the elements in this deque

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ArrayDeque#iterator}}

## 参见

- {{Jref java.util.ArrayDeque#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ArrayDeque#addFirst}} —— 同类的方法，放在一起看更清楚
- [`ArrayDeque`](../index.md) —— 这个类型的全部成员