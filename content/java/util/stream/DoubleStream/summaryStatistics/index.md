---
title: summaryStatistics()
compat: java.util.stream.DoubleStream#summaryStatistics
---

# summaryStatistics()

```java
public abstract DoubleSummaryStatistics summaryStatistics()
```

## 描述

`DoubleStream` 的 **`summaryStatistics`** 返回一个 `DoubleSummaryStatistics`，一次收集流的计数、和、最小值、最大值和平均值。

这是**终止操作**（terminal operation），也是规约的特例。适合需要对同一批数据同时做多项统计、又不想多次遍历流或手工维护多个变量的场景。通过返回对象上的 `getCount()`、`getSum()`、`getMin()`、`getMax()`、`getAverage()` 读取各项结果。

## 返回值

返回一个描述这些元素的 `DoubleSummaryStatistics`。空流时各值为：`count` 为 0，`sum` 为 `0.0`，`average` 为 `0.0`，`min` 为 `Double.POSITIVE_INFINITY`，`max` 为 `Double.NEGATIVE_INFINITY`。

## 示例

**非空流的各项统计**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#summaryStatistics-basic -->
```java
DoubleSummaryStatistics stats = DoubleStream.of(1.5, 2.5, 3.0, 4.0).summaryStatistics();
System.out.println("count: " + stats.getCount());
// => count: 4
System.out.println("sum: " + stats.getSum());
// => sum: 11.0
System.out.println("min: " + stats.getMin());
// => min: 1.5
System.out.println("max: " + stats.getMax());
// => max: 4.0
System.out.println("average: " + stats.getAverage());
// => average: 2.75
```
<!-- /doctest -->

**空流的初始值**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#summaryStatistics-empty -->
```java
DoubleSummaryStatistics empty = DoubleStream.empty().summaryStatistics();
System.out.println("空流 count: " + empty.getCount() + ", sum: " + empty.getSum() + ", average: " + empty.getAverage());
// => 空流 count: 0, sum: 0.0, average: 0.0
System.out.println("空流 min/max: " + empty.getMin() + " / " + empty.getMax());
// => 空流 min/max: Infinity / -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#summaryStatistics}}

## 参见

- {{Jref java.util.stream.DoubleStream#sum}} —— 只求和
- {{Jref java.util.stream.DoubleStream#average}} —— 只求平均值
- {{Jref java.util.stream.DoubleStream#count}} —— 只计数
- {{Jref java.util.stream.DoubleStream#min}} —— 只求最小值
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
