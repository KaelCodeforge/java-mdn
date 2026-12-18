---
title: getAverage()
compat: java.util.DoubleSummaryStatistics#getAverage
generated: true
---

# getAverage()

`DoubleSummaryStatistics` 的 `getAverage` 是实例方法，不接收参数，返回 `double`。

```java
public final double getAverage()
```

> 规范原文：Returns the arithmetic mean of values recorded, or zero if no values have been recorded. If any recorded value is a NaN or the sum is at any point a NaN then the average will be code NaN. The average returned can vary depending upon the order in which values are recorded. This method may be implemented using compensated summation or other technique to reduce the error bound in the sum used to comp…

## 返回值

the arithmetic mean of values, or zero if none

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#getAverage}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#accept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.DoubleSummaryStatistics#combine}} —— 同类的方法，放在一起看更清楚
- [`DoubleSummaryStatistics`](../index.md) —— 这个类型的全部成员