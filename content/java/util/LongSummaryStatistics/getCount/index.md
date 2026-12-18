---
title: getCount()
compat: java.util.LongSummaryStatistics#getCount
---

# getCount()

```java
public final long getCount()
```

## 描述

`LongSummaryStatistics` 的 `getCount` 返回已收录值的个数；没有收录任何值时为 `0`。

每次调用 `accept` 计数加一，重复的值也算作独立的一次收录；调用 `combine` 时计数会加上另一方的计数。它也是判断统计对象是否为空的可靠依据：空对象的 `min` 与 `max` 只是哨兵初值，只有计数能说明到底有没有收录过值。

## 返回值

返回 `long`：已收录值的个数；空统计对象返回 `0`。

## 示例

**计数与重复值**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#get-count -->
```java
LongSummaryStatistics countStats = new LongSummaryStatistics();
System.out.println("空统计: " + countStats.getCount());
// => 空统计: 0
countStats.accept(1);
countStats.accept(2L);
countStats.accept(2L);
System.out.println("收录三次（含重复值）: " + countStats.getCount());
// => 收录三次（含重复值）: 3
```
<!-- /doctest -->

收录三次（其中两个 `2` 是重复值），计数为 `3`；重复值不会被去重。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#getCount}}

## 参见

- {{Jref java.util.LongSummaryStatistics#accept-int}}：每收录一个值计数加一
- {{Jref java.util.LongSummaryStatistics#getAverage}}：用计数与总和算出平均值
- [`LongSummaryStatistics`](../index.md)：这个类型的全部成员
