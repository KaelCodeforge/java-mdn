---
title: summaryStatistics()
compat: java.util.stream.IntStream#summaryStatistics
---

# summaryStatistics()

```java
public abstract IntSummaryStatistics summaryStatistics()
```

## 描述

`IntStream` 的 **`summaryStatistics()`** 遍历一次流，收集元素个数、总和、最小值、最大值和平均值，打包成一个 `IntSummaryStatistics` 返回。它是**终端操作**，是规约的一种特例。

取最值和平均值前先用 `getCount() == 0` 判断更稳妥。统计对象还可以用 `accept` / `combine` 继续累积其他值或在并行规约时合并。

## 返回值

返回 `IntSummaryStatistics`，通过它自己的 getter 取值：

| 方法 | 含义 | 空流时的值 |
|---|---|---|
| `getCount()` | 元素个数 | `0` |
| `getSum()` | 总和（`long`，不会像 `sum()` 那样在 `int` 上回绕） | `0` |
| `getMin()` | 最小值 | `Integer.MAX_VALUE` |
| `getMax()` | 最大值 | `Integer.MIN_VALUE` |
| `getAverage()` | 平均值（`double`） | `0.0` |

空流并不会返回空 Optional，而是返回一个计数为 0 的统计对象。

## 示例

**非空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#summaryStatistics-basic -->
```java
IntSummaryStatistics stats = IntStream.of(3, 1, 4, 1, 5).summaryStatistics();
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
```
<!-- /doctest -->

**空流的默认值**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#summaryStatistics-empty -->
```java
IntSummaryStatistics emptyStats = IntStream.empty().summaryStatistics();
System.out.println("空流 count: " + emptyStats.getCount());
// => 空流 count: 0
System.out.println("空流 sum: " + emptyStats.getSum());
// => 空流 sum: 0
System.out.println("空流 average: " + emptyStats.getAverage());
// => 空流 average: 0.0
System.out.println("空流 min: " + emptyStats.getMin());
// => 空流 min: 2147483647
System.out.println("空流 max: " + emptyStats.getMax());
// => 空流 max: -2147483648
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#summaryStatistics}}

## 参见

- {{Jref java.util.stream.IntStream#sum}}：只求和
- {{Jref java.util.stream.IntStream#min}} / {{Jref java.util.stream.IntStream#max}}：单独取最值
- {{Jref java.util.stream.IntStream#average}}：只求平均值
- {{Jref java.util.stream.IntStream#reduce}}：一般化的规约
- [`IntStream`](../index.md)：这个类型的全部成员
