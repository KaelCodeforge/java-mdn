---
title: summarizingLong()
compat: java.util.stream.Collectors#summarizingLong
---

# summarizingLong()

```java
public static Collector<T, ?, LongSummaryStatistics> summarizingLong(java.util.function.ToLongFunction<? super T> mapper)
```

## 描述

`Collectors` 的 **`summarizingLong`** 返回一个对每个输入元素应用 `long` 映射函数、并返回 `LongSummaryStatistics` 汇总统计的收集器；统计对象里包含个数、总和、最小值、最大值和平均值，可通过 `getCount()`、`getSum()`、`getMin()`、`getMax()`、`getAverage()` 读取各项统计量。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>作用在每个元素上的映射函数，提取要统计的 <code>long</code> 值。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, LongSummaryStatistics>`，收集结果是一次性算好的 `LongSummaryStatistics`。

- 输入为空时返回初始统计：`count = 0`、`sum = 0`、`average = 0.0`，`min` 为 `Long.MAX_VALUE`，`max` 为 `Long.MIN_VALUE`。

## 示例

**基本统计与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summarizingLong-basic -->
```java
LongSummaryStatistics longStats = Stream.of(3L, 1L, 4L, 1L, 5L)
        .collect(Collectors.summarizingLong(x -> x));
System.out.println("count=" + longStats.getCount() + " sum=" + longStats.getSum()
        + " min=" + longStats.getMin() + " max=" + longStats.getMax()
        + " average=" + longStats.getAverage());
// => count=5 sum=14 min=1 max=5 average=2.8
```
<!-- /doctest -->

**空流的初始值**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summarizingLong-empty -->
```java
LongSummaryStatistics emptyLongStats = Stream.<Long>empty()
        .collect(Collectors.summarizingLong(x -> x));
System.out.println("空流 count=" + emptyLongStats.getCount() + " sum=" + emptyLongStats.getSum()
        + " min=" + emptyLongStats.getMin() + " max=" + emptyLongStats.getMax()
        + " average=" + emptyLongStats.getAverage());
// => 空流 count=0 sum=0 min=9223372036854775807 max=-9223372036854775808 average=0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#summarizingLong}}

## 参见

- {{Jref java.util.stream.Collectors#summingLong}}：只求总和
- {{Jref java.util.stream.Collectors#averagingLong}}：只求平均值
- {{Jref java.util.stream.Collectors#summarizingInt}}：整数版本的汇总统计
- {{Jref java.util.stream.Collectors#summarizingDouble}}：双精度版本的汇总统计
- [`Collectors`](../index.md)：这个类型的全部成员
