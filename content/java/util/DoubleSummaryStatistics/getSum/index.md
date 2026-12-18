---
title: getSum()
compat: java.util.DoubleSummaryStatistics#getSum
---

# getSum()

```java
public final double getSum()
```

## 描述

返回已记录数值的总和；没有记录任何值时返回 `0.0`；如果任一记录值是 `NaN`，或者求和过程中某一刻总和变成了 `NaN`，则返回 `NaN`。

javadoc 强调，浮点求和的**结果**同时取决于输入值和加法的**顺序**；这个方法故意不规定加法顺序，以便实现可以选用补偿求和之类的技术，让总和比逐项简单相加更准确。因此不同的 `accept` / `combine` 顺序可能得到末位略有差异的结果，且按绝对值递增的顺序记录数值通常更精确。对于正负无穷等特殊输入，实现会按 IEEE 754 浮点规则返回对应的无穷大或 `NaN`。

## 返回值

返回 `double`：已记录数值的总和；没有记录任何值时为 `0.0`；含 `NaN` 时为 `NaN`。

## 示例

**一般总和与空统计对象**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#getSum-basic -->
```java
DoubleSummaryStatistics sumStats = new DoubleSummaryStatistics();
sumStats.accept(1.5);
sumStats.accept(2.5);
System.out.println("总和 -> " + sumStats.getSum());
// => 总和 -> 4.0
System.out.println("空对象总和 -> " + new DoubleSummaryStatistics().getSum());
// => 空对象总和 -> 0.0
```
<!-- /doctest -->

**含 `NaN` 时返回 `NaN`**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#getSum-nan -->
```java
DoubleSummaryStatistics sumNan = new DoubleSummaryStatistics();
sumNan.accept(1.5);
sumNan.accept(Double.NaN);
System.out.println("含 NaN 的总和 -> " + sumNan.getSum());
// => 含 NaN 的总和 -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#getSum}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#getAverage}}：用总和除以计数得到平均值
- {{Jref java.util.DoubleSummaryStatistics#accept}}：记录数值
- {{Jref java.util.DoubleSummaryStatistics#combine}}：合并另一个统计对象的总和
- [`DoubleSummaryStatistics`](../index.md)：这个类型的全部成员
