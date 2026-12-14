---
title: remove()
compat: java.util.AbstractQueue#remove
generated: true
---

# remove()

`AbstractQueue` 的 `remove` 是实例方法，不接收参数，返回 `E`。

```java
public E remove()
```

> 规范原文：Retrieves and removes the head of this queue. This method differs from poll only in that it throws an exception if this queue is empty. This implementation returns the result of poll unless the queue is empty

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

{{Compat java.util.AbstractQueue#remove}}

## 参见

- {{Jref java.util.AbstractQueue#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractQueue#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员