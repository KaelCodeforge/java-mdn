---
title: getMin()
compat: java.util.DoubleSummaryStatistics#getMin
generated: true
---

# getMin()

`DoubleSummaryStatistics` 的 `getMin` 是实例方法，不接收参数，返回 `double`。

```java
public final double getMin()
```

> 规范原文：Returns the minimum recorded value, Double.NaN if any recorded value was NaN or Double.POSITIVE_INFINITY if no values were recorded. Unlike the numerical comparison operators, this method considers negative zero to be strictly smaller than positive zero

## 返回值

the minimum recorded value, Double.NaN if any recorded value was NaN or Double.POSITIVE_INFINITY if no values were recorded

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#getMin}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#accept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.DoubleSummaryStatistics#combine}} —— 同类的方法，放在一起看更清楚
- [`DoubleSummaryStatistics`](../index.md) —— 这个类型的全部成员