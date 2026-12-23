---
title: initializer()
compat: java.util.stream.Gatherer#initializer
generated: true
---

# initializer()

```java
public Supplier<A> initializer()
```

## 描述

产生本次聚合所用中间状态的函数

`Gatherer` 的 `initializer` 是实例方法，不接收参数，返回 `Supplier<A>`。

> 规范原文：A function that produces an instance of the intermediate state used for this gathering operation

## 返回值

A function that produces an instance of the intermediate state used for this gathering operation

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#initializer}}

## 参见

- {{Jref java.util.stream.Gatherer#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherer#combiner}} —— 同类的方法，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员