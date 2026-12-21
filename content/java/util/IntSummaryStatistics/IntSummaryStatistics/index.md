---
title: IntSummaryStatistics(...)
compat: java.util.IntSummaryStatistics#IntSummaryStatistics
---

# IntSummaryStatistics(...)

```java
public IntSummaryStatistics()
```

## 描述

构造一个**空的** `IntSummaryStatistics`：计数为 `0`、总和为 `0`、最小值为 `Integer.MAX_VALUE`、最大值为 `Integer.MIN_VALUE`、平均值为 `0.0`，还没有记录任何数值。

它没有参数，可以在任何需要开始新一轮统计的地方直接 `new`；也可以作为方法引用 `IntSummaryStatistics::new` 传给 `Stream.collect`，由流框架为每个分区各创建一个实例。

刚创建的实例读出来的最小值是 `Integer.MAX_VALUE`、最大值是 `Integer.MIN_VALUE`，这是「没有值」的哨兵初值：只要用 {{Jref java.util.IntSummaryStatistics#accept}} 记录过至少一个值，两者就会被正常更新。需要判断是否记录过值，看 {{Jref java.util.IntSummaryStatistics#getCount}} 是否为 `0`。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#IntSummaryStatistics-initial -->
```java
{
    IntSummaryStatistics fresh = new IntSummaryStatistics();
    System.out.println("空实例: count=" + fresh.getCount()
            + "，sum=" + fresh.getSum()
            + "，min=" + fresh.getMin()
            + "，max=" + fresh.getMax()
            + "，average=" + fresh.getAverage());
// => 空实例: count=0，sum=0，min=2147483647，max=-2147483648，average=0.0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#IntSummaryStatistics}}

## 参见

- {{Jref java.util.IntSummaryStatistics#accept}}：记录数值
- {{Jref java.util.IntSummaryStatistics#combine}}：把另一份统计合并进来
- {{Jref java.util.IntSummaryStatistics#getCount}}：判断是否已有记录
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员
