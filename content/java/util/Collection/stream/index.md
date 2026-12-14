---
title: stream()
compat: java.util.Collection#stream
generated: true
---

# stream()

转成顺序流，接着写 filter/map 这些操作

`Collection` 的 `stream` 是实例方法，不接收参数，返回 `Stream<E>`。

```java
public Stream<E> stream()
```

> 规范原文：Returns a sequential Stream with this collection as its source. This method should be overridden when the #spliterator() method cannot return a spliterator that is IMMUTABLE, CONCURRENT, or late-binding. (See #spliterator() for details.)

## 返回值

a sequential Stream over the elements in this collection

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collection#stream}}

## 参见

- {{Jref java.util.Collection#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collection#addAll}} —— 同类的方法，放在一起看更清楚
- [`Collection`](../index.md) —— 这个类型的全部成员