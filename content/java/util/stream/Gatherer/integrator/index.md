---
title: integrator()
compat: java.util.stream.Gatherer#integrator
generated: true
---

# integrator()

```java
public abstract Gatherer.Integrator<A, T, R> integrator()
```

## 描述

整合单个元素并可选地向下游发送结果的核心函数

`Gatherer` 的 `integrator` 是实例方法，不接收参数，返回 `Gatherer.Integrator<A, T, R>`。

> 规范原文：A function which integrates provided elements, potentially using the provided intermediate state, optionally producing output to the provided Downstream

## 返回值

a function which integrates provided elements, potentially using the provided state, optionally producing output to the provided Downstream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#integrator}}

## 参见

- {{Jref java.util.stream.Gatherer#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherer#combiner}} —— 同类的方法，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员