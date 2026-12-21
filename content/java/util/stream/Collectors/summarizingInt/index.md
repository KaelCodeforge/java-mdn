---
title: summarizingInt()
compat: java.util.stream.Collectors#summarizingInt
---

# summarizingInt()

```java
public static Collector<T, ?, IntSummaryStatistics> summarizingInt(java.util.function.ToIntFunction<? super T> mapper)
```

## 描述

`Collectors` 的 **`summarizingInt`** 返回一个对每个输入元素应用 `int` 映射函数、并返回 `IntSummaryStatistics` 汇总统计的收集器；统计对象里包含个数、总和、最小值、最大值和平均值，可通过 `getCount()`、`getSum()`、`getMin()`、`getMax()`、`getAverage()` 读取各项统计量。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>作用在每个元素上的映射函数，提取要统计的 <code>int</code> 值。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, IntSummaryStatistics>`，收集结果是一次性算好的 `IntSummaryStatistics`。

- 输入为空时返回初始统计：`count = 0`、`sum = 0`、`average = 0.0`，`min` 为 `Integer.MAX_VALUE`，`max` 为 `Integer.MIN_VALUE`。

## 示例

**基本统计与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summarizingInt-basic -->
```java
IntSummaryStatistics intStats = Stream.of(3, 1, 4, 1, 5)
        .collect(Collectors.summarizingInt(x -> x));
System.out.println("count=" + intStats.getCount() + " sum=" + intStats.getSum()
        + " min=" + intStats.getMin() + " max=" + intStats.getMax()
        + " average=" + intStats.getAverage());
// => count=5 sum=14 min=1 max=5 average=2.8
```
<!-- /doctest -->

**空流的初始值**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summarizingInt-empty -->
```java
IntSummaryStatistics emptyIntStats = Stream.<Integer>empty()
        .collect(Collectors.summarizingInt(x -> x));
System.out.println("空流 count=" + emptyIntStats.getCount() + " sum=" + emptyIntStats.getSum()
        + " min=" + emptyIntStats.getMin() + " max=" + emptyIntStats.getMax()
        + " average=" + emptyIntStats.getAverage());
// => 空流 count=0 sum=0 min=2147483647 max=-2147483648 average=0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#summarizingInt}}

## 参见

- {{Jref java.util.stream.Collectors#summingInt}}：只求总和
- {{Jref java.util.stream.Collectors#averagingInt}}：只求平均值
- {{Jref java.util.stream.Collectors#summarizingLong}}：长整数版本的汇总统计
- {{Jref java.util.stream.Collectors#summarizingDouble}}：双精度版本的汇总统计
- [`Collectors`](../index.md)：这个类型的全部成员
