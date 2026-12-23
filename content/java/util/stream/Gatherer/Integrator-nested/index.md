---
title: Integrator
compat: java.util.stream.Gatherer#Integrator-nested
generated: true
---

# Integrator

```java
public static interface Integrator<A, T, R>
```

## 描述

接收元素、使用中间状态并向下游发送增量结果的函数

`Gatherer` 里声明的嵌套接口 `Integrator`。

> 规范原文：An Integrator receives elements and processes them, optionally using the supplied state, and optionally sends incremental results downstream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#Integrator-nested}}

## 参见

- {{Jref java.util.stream.Gatherer#Downstream}} —— 同类的嵌套类型，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员