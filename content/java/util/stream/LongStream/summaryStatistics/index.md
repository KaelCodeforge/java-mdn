---
title: summaryStatistics()
compat: java.util.stream.LongStream#summaryStatistics
---

# summaryStatistics()

```java
public abstract LongSummaryStatistics summaryStatistics()
```

## 描述

`summaryStatistics` 返回一个 `LongSummaryStatistics`，汇总本流的个数、总和、最小值、最大值和平均值。它是终结操作，也是归约的特例，一次遍历即可得到多项统计值。

统计对象只在读取之前有效；它本身可以被当作 `LongConsumer` 使用，把其它元素合并进来（如 `accept`、`combine`）。

## 返回值

返回 `LongSummaryStatistics`，可分别通过 `getCount()`、`getSum()`、`getMin()`、`getMax()`、`getAverage()` 读取。对空流，`count` 与 `sum` 为 0，`min` 为 `Long.MAX_VALUE`，`max` 为 `Long.MIN_VALUE`，`average` 为 0.0。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#summaryStatistics-basic -->
```java
LongSummaryStatistics stats = LongStream.of(3, 1, 4, 1, 5).summaryStatistics();
System.out.println("count: " + stats.getCount());
// => count: 5
System.out.println("sum: " + stats.getSum());
// => sum: 14
System.out.println("min: " + stats.getMin());
// => min: 1
System.out.println("max: " + stats.getMax());
// => max: 5
System.out.println("average: " + stats.getAverage());
// => average: 2.8
LongSummaryStatistics emptyStats = LongStream.empty().summaryStatistics();
System.out.println("空流 count: " + emptyStats.getCount());
// => 空流 count: 0
System.out.println("空流 sum: " + emptyStats.getSum());
// => 空流 sum: 0
System.out.println("空流 min: " + emptyStats.getMin());
// => 空流 min: 9223372036854775807
System.out.println("空流 max: " + emptyStats.getMax());
// => 空流 max: -9223372036854775808
System.out.println("空流 average: " + emptyStats.getAverage());
// => 空流 average: 0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#summaryStatistics}}

## 参见

- {{Jref java.util.stream.LongStream#sum}}、{{Jref java.util.stream.LongStream#max}}、{{Jref java.util.stream.LongStream#min}}：单项统计的便捷方法
- {{Jref java.util.stream.LongStream#average}}：只求平均值
- {{Jref java.util.stream.LongStream#collect}}：自定义收集结果
- [`LongStream`](../index.md) —— 这个类型的全部成员
