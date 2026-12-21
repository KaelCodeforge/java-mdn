---
title: getAverage()
compat: java.util.DoubleSummaryStatistics#getAverage
---

# getAverage()

```java
public final double getAverage()
```

## 描述

返回已记录数值的算术平均，也就是总和除以计数；一个值都没有记录时返回 `0.0`。

如果记录过 `NaN`，或者求和过程中某一刻变成了 `NaN`，平均值就是 `NaN`。javadoc 还特别提醒：由于浮点加法与实现方式（可能用补偿求和来减小误差），返回的平均值可能因数值的**记录顺序**不同而略有差异；按绝对值递增的顺序记录通常更精确。

## 返回值

返回 `double`：已记录数值的算术平均；没有记录任何值时为 `0.0`；任一记录值为 `NaN` 时为 `NaN`。

## 示例

**一般平均值与空统计对象**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#getAverage-basic -->
```java
DoubleSummaryStatistics avgStats = new DoubleSummaryStatistics();
avgStats.accept(1.0);
avgStats.accept(2.0);
avgStats.accept(3.0);
avgStats.accept(4.0);
System.out.println("平均值 -> " + avgStats.getAverage());
// => 平均值 -> 2.5
System.out.println("空对象平均值 -> " + new DoubleSummaryStatistics().getAverage());
// => 空对象平均值 -> 0.0
```
<!-- /doctest -->

**含 `NaN` 时返回 `NaN`**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#getAverage-nan -->
```java
DoubleSummaryStatistics avgNan = new DoubleSummaryStatistics();
avgNan.accept(1.0);
avgNan.accept(Double.NaN);
System.out.println("含 NaN 的平均值 -> " + avgNan.getAverage());
// => 含 NaN 的平均值 -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#getAverage}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#getSum}}：平均值所用的总和
- {{Jref java.util.DoubleSummaryStatistics#getCount}}：平均值所用的计数
- {{Jref java.util.DoubleSummaryStatistics#accept}}：记录数值
- [`DoubleSummaryStatistics`](../index.md)：这个类型的全部成员
