---
title: getMin()
compat: java.util.DoubleSummaryStatistics#getMin
---

# getMin()

```java
public final double getMin()
```

## 描述

返回已记录数值中的最小值；如果有记录值是 `NaN`，返回 `NaN`；如果一个值都没记录，返回 `Double.POSITIVE_INFINITY`（正无穷）。

与数值比较运算符（`>`、`<`）不同，这个方法把负零 `-0.0` 视为严格小于正零 `0.0`：同时记录过 `-0.0` 和 `0.0` 时，`getMin()` 返回 `-0.0`。传入过 `NaN` 后最小值变为 `NaN`，且之后无法恢复为普通数值。

## 返回值

返回 `double`：已记录的最小值；任一记录值为 `NaN` 时为 `NaN`；没有记录任何值时为 `Double.POSITIVE_INFINITY`。

## 示例

**一般最小值与空统计对象**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#getMin-basic -->
```java
DoubleSummaryStatistics minStats = new DoubleSummaryStatistics();
minStats.accept(-2.5);
minStats.accept(7.5);
minStats.accept(3.0);
System.out.println("最小值 -> " + minStats.getMin());
// => 最小值 -> -2.5
System.out.println("空对象最小值 -> " + new DoubleSummaryStatistics().getMin());
// => 空对象最小值 -> Infinity
```
<!-- /doctest -->

**负零与正零、`NaN` 的边界**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#getMin-zero-and-nan -->
```java
DoubleSummaryStatistics negZeroStats = new DoubleSummaryStatistics();
negZeroStats.accept(0.0);
negZeroStats.accept(-0.0);
System.out.println("同时接受 0.0 和 -0.0 -> getMin=" + negZeroStats.getMin()
        + ", getMax=" + negZeroStats.getMax());
// => 同时接受 0.0 和 -0.0 -> getMin=-0.0, getMax=0.0
DoubleSummaryStatistics nanMin = new DoubleSummaryStatistics();
nanMin.accept(5.0);
nanMin.accept(Double.NaN);
System.out.println("含 NaN 的最小值 -> " + nanMin.getMin());
// => 含 NaN 的最小值 -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#getMin}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#getMax}}：对应的最大值
- {{Jref java.util.DoubleSummaryStatistics#accept}}：记录数值
- {{Jref java.util.DoubleSummaryStatistics#combine}}：合并另一个统计对象的最小值
- [`DoubleSummaryStatistics`](../index.md)：这个类型的全部成员
