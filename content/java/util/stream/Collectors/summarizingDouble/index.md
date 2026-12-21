---
title: summarizingDouble()
compat: java.util.stream.Collectors#summarizingDouble
---

# summarizingDouble()

```java
public static Collector<T, ?, DoubleSummaryStatistics> summarizingDouble(java.util.function.ToDoubleFunction<? super T> mapper)
```

## 描述

`Collectors` 的 **`summarizingDouble`** 返回一个对每个输入元素应用 `double` 映射函数、并返回 `DoubleSummaryStatistics` 汇总统计的收集器；统计对象里包含个数、总和、最小值、最大值和平均值，可通过 `getCount()`、`getSum()`、`getMin()`、`getMax()`、`getAverage()` 读取各项统计量。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>作用在每个元素上的映射函数，提取要统计的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, DoubleSummaryStatistics>`，收集结果是一次性算好的 `DoubleSummaryStatistics`。

- 输入为空时返回初始统计：`count = 0`、`sum = 0.0`、`average = 0.0`，`min` 为 `Double.POSITIVE_INFINITY`，`max` 为 `Double.NEGATIVE_INFINITY`。

## 示例

**基本统计与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summarizingDouble-basic -->
```java
DoubleSummaryStatistics doubleStats = Stream.of(1.0, 2.0, 6.0)
        .collect(Collectors.summarizingDouble(x -> x));
System.out.println("count=" + doubleStats.getCount() + " sum=" + doubleStats.getSum()
        + " min=" + doubleStats.getMin() + " max=" + doubleStats.getMax()
        + " average=" + doubleStats.getAverage());
// => count=3 sum=9.0 min=1.0 max=6.0 average=3.0
```
<!-- /doctest -->

**空流的初始值**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summarizingDouble-empty -->
```java
DoubleSummaryStatistics emptyDoubleStats = Stream.<Double>empty()
        .collect(Collectors.summarizingDouble(x -> x));
System.out.println("空流 count=" + emptyDoubleStats.getCount() + " sum=" + emptyDoubleStats.getSum()
        + " min=" + emptyDoubleStats.getMin() + " max=" + emptyDoubleStats.getMax()
        + " average=" + emptyDoubleStats.getAverage());
// => 空流 count=0 sum=0.0 min=Infinity max=-Infinity average=0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#summarizingDouble}}

## 参见

- {{Jref java.util.stream.Collectors#summingDouble}}：只求总和
- {{Jref java.util.stream.Collectors#averagingDouble}}：只求平均值
- {{Jref java.util.stream.Collectors#summarizingInt}}：整数版本的汇总统计
- {{Jref java.util.stream.Collectors#summarizingLong}}：长整数版本的汇总统计
- [`Collectors`](../index.md)：这个类型的全部成员
