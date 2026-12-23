---
title: removeFirst()
compat: java.util.SequencedCollection#removeFirst
generated: true
---

# removeFirst()

```java
public E removeFirst()
```

## 描述

移除并返回集合的第一个元素

`SequencedCollection` 的 `removeFirst` 是实例方法，不接收参数，返回 `E`。

> 规范原文：Removes and returns the first element of this collection (optional operation)

## 返回值

the removed element

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this collection is empty | `NoSuchElementException` |
| if this collection implementation does not support this operation | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SequencedCollection#removeFirst}}

## 参见

- {{Jref java.util.SequencedCollection#addFirst}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SequencedCollection#addLast}} —— 同类的方法，放在一起看更清楚
- [`SequencedCollection`](../index.md) —— 这个类型的全部成员