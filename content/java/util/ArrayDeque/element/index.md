---
title: element()
compat: java.util.ArrayDeque#element
generated: true
---

# element()

`ArrayDeque` 的 `element` 是实例方法，不接收参数，返回 `E`。

```java
public E element()
```

> 规范原文：Retrieves, but does not remove, the head of the queue represented by this deque. This method differs from peek only in that it throws an exception if this deque is empty. This method is equivalent to #getFirst

## 返回值

the head of the queue represented by this deque

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ArrayDeque#element}}

## 参见

- {{Jref java.util.ArrayDeque#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ArrayDeque#addFirst}} —— 同类的方法，放在一起看更清楚
- [`ArrayDeque`](../index.md) —— 这个类型的全部成员