---
title: getMax()
compat: java.util.DoubleSummaryStatistics#getMax
---

# getMax()

```java
public final double getMax()
```

## 描述

返回已记录数值中的最大值；如果有记录值是 `NaN`，返回 `NaN`；如果一个值都没记录，返回 `Double.NEGATIVE_INFINITY`（负无穷）。

与数值比较运算符（`>`、`<`）不同，这个方法把负零 `-0.0` 视为严格小于正零 `0.0`：同时记录过 `-0.0` 和 `0.0` 时，`getMax()` 返回 `0.0`。传入过 `NaN` 后最大值变为 `NaN`，且之后无法恢复为普通数值。

## 返回值

返回 `double`：已记录的最大值；任一记录值为 `NaN` 时为 `NaN`；没有记录任何值时为 `Double.NEGATIVE_INFINITY`。

## 示例

**一般最大值与空统计对象**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#getMax-basic -->
```java
DoubleSummaryStatistics maxStats = new DoubleSummaryStatistics();
maxStats.accept(-2.5);
maxStats.accept(7.5);
maxStats.accept(3.0);
System.out.println("最大值 -> " + maxStats.getMax());
// => 最大值 -> 7.5
System.out.println("空对象最大值 -> " + new DoubleSummaryStatistics().getMax());
// => 空对象最大值 -> -Infinity
```
<!-- /doctest -->

**负零与正零、`NaN` 的边界**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#getMax-zero-and-nan -->
```java
DoubleSummaryStatistics zeroStats = new DoubleSummaryStatistics();
zeroStats.accept(-0.0);
zeroStats.accept(0.0);
System.out.println("同时接受 -0.0 和 0.0 -> getMin=" + zeroStats.getMin()
        + ", getMax=" + zeroStats.getMax());
// => 同时接受 -0.0 和 0.0 -> getMin=-0.0, getMax=0.0
DoubleSummaryStatistics nanMax = new DoubleSummaryStatistics();
nanMax.accept(5.0);
nanMax.accept(Double.NaN);
System.out.println("含 NaN 的最大值 -> " + nanMax.getMax());
// => 含 NaN 的最大值 -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#getMax}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#getMin}}：对应的最小值
- {{Jref java.util.DoubleSummaryStatistics#accept}}：记录数值
- {{Jref java.util.DoubleSummaryStatistics#combine}}：合并另一个统计对象的最大值
- [`DoubleSummaryStatistics`](../index.md)：这个类型的全部成员
