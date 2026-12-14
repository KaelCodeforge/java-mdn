---
title: DISTINCT
compat: java.util.Spliterator#DISTINCT
generated: true
---

# DISTINCT

`Spliterator` 的 `DISTINCT` 字段，类型 `int`，不可变，属于类本身。

```java
public static final int DISTINCT
```

> 规范原文：Characteristic value signifying that an encounter order is defined for elements. If so, this Spliterator guarantees that method #trySplit splits a strict prefix of elements, that method #tryAdvance steps by one element in prefix order, and that #forEachRemaining performs actions in encounter order. A Collection has an encounter order if the corresponding Collection#iterator documents an order. If…

## 字段值

类型 `int`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterator#DISTINCT}}

## 参见

- {{Jref java.util.Spliterator#CONCURRENT}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.Spliterator#IMMUTABLE}} —— 同类的字段，放在一起看更清楚
- [`Spliterator`](../index.md) —— 这个类型的全部成员