---
title: combiner()
compat: java.util.stream.Gatherer#combiner
generated: true
---

# combiner()

```java
public BinaryOperator<A> combiner()
```

## 描述

合并两个中间状态的函数

`Gatherer` 的 `combiner` 是实例方法，不接收参数，返回 `BinaryOperator<A>`。

> 规范原文：A function which accepts two intermediate states and combines them into one

## 返回值

a function which accepts two intermediate states and combines them into one

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#combiner}}

## 参见

- {{Jref java.util.stream.Gatherer#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherer#defaultCombiner}} —— 同类的方法，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员