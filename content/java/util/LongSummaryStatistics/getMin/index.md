---
title: getMin()
compat: java.util.LongSummaryStatistics#getMin
---

# getMin()

```java
public final long getMin()
```

## 描述

`LongSummaryStatistics` 的 `getMin` 返回已收录值中的最小值；一个值都还没有收录时返回 `Long.MAX_VALUE`。

每收录一个值，最小值会用 `Math.min` 更新；`combine` 时取两个统计对象最小值中的较小者。由于空对象用 `Long.MAX_VALUE` 作哨兵，只收录 `Long.MAX_VALUE` 本身的对象返回的也是 `Long.MAX_VALUE`，要区分两种情况需配合 `getCount`（是否大于 `0`）判断。

## 返回值

返回 `long`：已收录值中的最小值；没有收录任何值时返回 `Long.MAX_VALUE`。

## 示例

**空统计与极值**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#get-min -->
```java
LongSummaryStatistics minEmpty = new LongSummaryStatistics();
System.out.println("空统计的 min: " + minEmpty.getMin());
// => 空统计的 min: 9223372036854775807
LongSummaryStatistics minStats = new LongSummaryStatistics();
minStats.accept(100);
minStats.accept(200);
minStats.accept(150L);
System.out.println("min: " + minStats.getMin());
// => min: 100
LongSummaryStatistics onlyMax = new LongSummaryStatistics();
onlyMax.accept(Long.MAX_VALUE);
System.out.println("只收录 Long.MAX_VALUE: count=" + onlyMax.getCount() + ", min=" + onlyMax.getMin());
// => 只收录 Long.MAX_VALUE: count=1, min=9223372036854775807
```
<!-- /doctest -->

只收录 `Long.MAX_VALUE` 时 `min` 也是 `Long.MAX_VALUE`，但此时 `count` 为 `1`，说明确实收录过一个值。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#getMin}}

## 参见

- {{Jref java.util.LongSummaryStatistics#getMax}}：最大值
- {{Jref java.util.LongSummaryStatistics#getCount}}：区分空对象与只收录了 `Long.MAX_VALUE` 的对象
- [`LongSummaryStatistics`](../index.md)：这个类型的全部成员
