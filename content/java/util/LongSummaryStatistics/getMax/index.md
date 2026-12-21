---
title: getMax()
compat: java.util.LongSummaryStatistics#getMax
---

# getMax()

```java
public final long getMax()
```

## 描述

`LongSummaryStatistics` 的 `getMax` 返回已收录值中的最大值；一个值都还没有收录时返回 `Long.MIN_VALUE`。

每收录一个值，最大值会用 `Math.max` 更新；`combine` 时取两个统计对象最大值中的较大者。由于空对象用 `Long.MIN_VALUE` 作哨兵，只收录 `Long.MIN_VALUE` 本身的对象返回的也是 `Long.MIN_VALUE`，要区分两种情况需配合 `getCount`（是否大于 `0`）判断。

## 返回值

返回 `long`：已收录值中的最大值；没有收录任何值时返回 `Long.MIN_VALUE`。

## 示例

**空统计、负数与极值**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#get-max -->
```java
LongSummaryStatistics maxEmpty = new LongSummaryStatistics();
System.out.println("空统计的 max: " + maxEmpty.getMax());
// => 空统计的 max: -9223372036854775808
LongSummaryStatistics maxNeg = new LongSummaryStatistics();
maxNeg.accept(-100);
maxNeg.accept(-5);
maxNeg.accept(-50L);
System.out.println("全为负数时的 max: " + maxNeg.getMax());
// => 全为负数时的 max: -5
LongSummaryStatistics onlyMin = new LongSummaryStatistics();
onlyMin.accept(Long.MIN_VALUE);
System.out.println("只收录 Long.MIN_VALUE: count=" + onlyMin.getCount() + ", max=" + onlyMin.getMax());
// => 只收录 Long.MIN_VALUE: count=1, max=-9223372036854775808
```
<!-- /doctest -->

只收录 `Long.MIN_VALUE` 时 `max` 也是 `Long.MIN_VALUE`，但此时 `count` 为 `1`，说明确实收录过一个值。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#getMax}}

## 参见

- {{Jref java.util.LongSummaryStatistics#getMin}}：最小值
- {{Jref java.util.LongSummaryStatistics#getCount}}：区分空对象与只收录了 `Long.MIN_VALUE` 的对象
- [`LongSummaryStatistics`](../index.md)：这个类型的全部成员
