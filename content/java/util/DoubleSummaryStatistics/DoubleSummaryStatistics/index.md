---
title: DoubleSummaryStatistics(...)
compat: java.util.DoubleSummaryStatistics#DoubleSummaryStatistics
---

# DoubleSummaryStatistics(...)

```java
public DoubleSummaryStatistics()
```

## 描述

创建一个空的统计对象：计数为 `0`、总和为 `0.0`、最小值为 `Double.POSITIVE_INFINITY`、最大值为 `Double.NEGATIVE_INFINITY`、平均值为 `0.0`，等待通过 `accept` 或 `combine` 填入数值。

这个构造器只做状态初始化，不做任何 I/O 或参数检查。创建后可以直接读取各项统计值，得到的是空集合的约定结果（见下方示例）。它最常见的使用方式是作为方法引用传给流的 `collect`：`DoubleStream.collect(DoubleSummaryStatistics::new, DoubleSummaryStatistics::accept, DoubleSummaryStatistics::combine)`。

## 返回值

没有返回值。

## 示例

**构造一个空统计对象并读取各项初始值**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#DoubleSummaryStatistics-empty -->
```java
DoubleSummaryStatistics empty = new DoubleSummaryStatistics();
System.out.println("空对象 count=" + empty.getCount() + ", sum=" + empty.getSum()
        + ", average=" + empty.getAverage());
// => 空对象 count=0, sum=0.0, average=0.0
System.out.println("空对象 min=" + empty.getMin() + ", max=" + empty.getMax());
// => 空对象 min=Infinity, max=-Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#DoubleSummaryStatistics}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#accept}}：向新建的对象记录数值
- {{Jref java.util.DoubleSummaryStatistics#combine}}：把另一个统计对象并进来
- {{Jref java.util.DoubleSummaryStatistics#getSum}}：读取总和
- [`DoubleSummaryStatistics`](../index.md)：这个类型的全部成员
