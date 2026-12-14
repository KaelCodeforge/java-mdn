---
title: element()
compat: java.util.AbstractQueue#element
generated: true
---

# element()

`AbstractQueue` 的 `element` 是实例方法，不接收参数，返回 `E`。

```java
public E element()
```

> 规范原文：Retrieves, but does not remove, the head of this queue. This method differs from peek only in that it throws an exception if this queue is empty. This implementation returns the result of peek unless the queue is empty

## 返回值

the head of this queue

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this queue is empty | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractQueue#element}}

## 参见

- {{Jref java.util.AbstractQueue#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractQueue#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员