---
title: LongSummaryStatistics(...)
compat: java.util.LongSummaryStatistics#LongSummaryStatistics
---

# LongSummaryStatistics(...)

```java
public LongSummaryStatistics()
```

## 描述

`LongSummaryStatistics` 的构造器：创建一个空的统计对象，计数与总和为 `0`，最小值初始为 `Long.MAX_VALUE`，最大值初始为 `Long.MIN_VALUE`，平均值初始为 `0.0`。

新建的实例还没有收录任何值，适合作为起点，再用 `accept` 逐个累积，或用 `combine` 合并别的统计对象。

## 返回值

没有返回值。

## 示例

**构造一个空统计对象**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#constructor-empty -->
```java
LongSummaryStatistics empty = new LongSummaryStatistics();
System.out.println("count=" + empty.getCount() + ", sum=" + empty.getSum()
        + ", min=" + empty.getMin() + ", max=" + empty.getMax()
        + ", average=" + empty.getAverage());
// => count=0, sum=0, min=9223372036854775807, max=-9223372036854775808, average=0.0
```
<!-- /doctest -->

空对象的 `min` 是 `Long.MAX_VALUE`、`max` 是 `Long.MIN_VALUE`，这是两个哨兵初值，不代表真的收录了这两个数；`count` 为 `0` 才是「没有值」的判据。一旦调用 `accept`，`min` 与 `max` 就会被首个收录的值替换。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#LongSummaryStatistics}}

## 参见

- {{Jref java.util.LongSummaryStatistics#accept-int}}：向统计对象收录一个值
- {{Jref java.util.LongSummaryStatistics#combine}}：把另一个统计对象的状态合并进来
- [`LongSummaryStatistics`](../index.md)：这个类型的全部成员
