---
title: getAverage()
compat: java.util.LongSummaryStatistics#getAverage
---

# getAverage()

```java
public final double getAverage()
```

## 描述

`LongSummaryStatistics` 的 `getAverage` 返回已收录值的算术平均值；一个值都还没有收录时返回 `0.0`。

平均值由当前的总和除以计数得到，结果类型是 `double`，即使所有收录的值都是整数，除法结果也保留小数部分。因为总和本身不检查溢出，极大值相加溢出时平均值也会随之失真。

## 返回值

返回 `double`：已收录值的算术平均值（总和除以计数）；没有收录任何值时返回 `0.0`。

## 示例

**空统计、奇数个与偶数个值**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#get-average -->
```java
LongSummaryStatistics avgEmpty = new LongSummaryStatistics();
System.out.println("空统计: " + avgEmpty.getAverage());
// => 空统计: 0.0
LongSummaryStatistics avgSmall = new LongSummaryStatistics();
avgSmall.accept(1);
avgSmall.accept(2);
System.out.println("1 和 2 的平均: " + avgSmall.getAverage());
// => 1 和 2 的平均: 1.5
LongSummaryStatistics avgEven = new LongSummaryStatistics();
avgEven.accept(10L);
avgEven.accept(20L);
avgEven.accept(30L);
System.out.println("10、20、30 的平均: " + avgEven.getAverage());
// => 10、20、30 的平均: 20.0
```
<!-- /doctest -->

`1` 和 `2` 的平均输出 `1.5`，说明结果按浮点除法计算，不会取整；空统计返回 `0.0` 而不是 `NaN`。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#getAverage}}

## 参见

- {{Jref java.util.LongSummaryStatistics#getSum}}：平均值的分子
- {{Jref java.util.LongSummaryStatistics#getCount}}：平均值的分母
- [`LongSummaryStatistics`](../index.md)：这个类型的全部成员
