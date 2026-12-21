---
title: DoubleSummaryStatistics
compat: java.util.DoubleSummaryStatistics
---

# DoubleSummaryStatistics

**`DoubleSummaryStatistics`** 是一个用来收集一组 `double` 数值统计结果的状态对象：计数、最小值、最大值、总和与平均值，一次遍历全部算完。

```java
public class DoubleSummaryStatistics implements java.util.function.DoubleConsumer
```

## 描述

`DoubleSummaryStatistics` 的 javadoc 把它定义为一个收集统计信息的状态对象：

> A state object for collecting statistics such as count, min, max, sum, and average.

它保存五个统计量，分别通过对应的方法读取：

| 统计量 | 读取方法 | 初始值（尚未记录任何值） |
|---|---|---|
| 计数 | {{Jref java.util.DoubleSummaryStatistics#getCount}} | `0` |
| 最小值 | {{Jref java.util.DoubleSummaryStatistics#getMin}} | `Double.POSITIVE_INFINITY` |
| 最大值 | {{Jref java.util.DoubleSummaryStatistics#getMax}} | `Double.NEGATIVE_INFINITY` |
| 总和 | {{Jref java.util.DoubleSummaryStatistics#getSum}} | `0.0` |
| 平均值 | {{Jref java.util.DoubleSummaryStatistics#getAverage}} | `0.0` |

向统计对象里记录一个值用 {{Jref java.util.DoubleSummaryStatistics#accept}}，把另一个统计对象的状态并进来用 {{Jref java.util.DoubleSummaryStatistics#combine}}。它实现了 `java.util.function.DoubleConsumer`，所以既能当 `accept` 的接收者，也能直接作为 `DoubleStream.forEach` 的动作。

### 与流的配合

这个类是为配合 `java.util.stream` 设计的（但不是只能用在那里）。javadoc 给出的第一个例子是用三个方法引用把流的 `collect` 变成一次汇总：

```java
DoubleSummaryStatistics stats = doubleStream.collect(DoubleSummaryStatistics::new,
                                                     DoubleSummaryStatistics::accept,
                                                     DoubleSummaryStatistics::combine);
```

也可以把它当作流的聚合目标，例如 `Collectors.summarizingDouble` 会在单次遍历里同时算出计数、最小值、最大值、总和与平均值：

```java
DoubleSummaryStatistics stats = people.stream()
    .collect(Collectors.summarizingDouble(Person::getWeight));
```

这个例子在一次遍历中算出人数，以及他们体重的计数、最小值、最大值、总和与平均值。

`DoubleStream` 本身也提供了 `summaryStatistics()`，对基本类型流直接返回同样的对象。

### 线程安全

按源码里的实现说明，`DoubleSummaryStatistics` 的实现**不是线程安全的**，多个线程同时调用 `accept` 会互相覆盖状态。不过在**并行流**上用 `Collectors.summarizingDouble` 是安全的：并行版的 `Stream.collect()` 会负责分区、隔离与结果合并，每个分区各自累积后由 `combine` 汇总。如果自己在多线程间共享同一个实例，需要外部加锁，或者给每个线程各建一个实例最后再 `combine`。

### 特殊浮点值

- 一旦记录过 `NaN`，`getMin`、`getMax`、`getSum`、`getAverage` 都会返回 `NaN`，但 `getCount` 仍把该值计入。
- 没有记录任何值时，`getMin` 是正无穷、`getMax` 是负无穷，这与传入真实数值后的结果不冲突，不需要先判断计数即可直接取极值。
- 最小值与最大值把负零 `-0.0` 视为严格小于正零 `0.0`（类似 `Math.min` / `Math.max` 的约定）。
- 总和与平均值的实现可以使用补偿求和来减小误差；javadoc 的说明指出，按绝对值递增的顺序记录数值通常能得到更精确的结果。

## 示例

**用 `DoubleStream.summaryStatistics()` 与 `Collectors.summarizingDouble` 汇总**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#DoubleSummaryStatistics-overview -->
```java
DoubleSummaryStatistics streamStats =
        DoubleStream.of(1.5, 2.5, 3.5).summaryStatistics();
System.out.println("stream summaryStatistics -> count=" + streamStats.getCount()
        + ", sum=" + streamStats.getSum()
        + ", avg=" + streamStats.getAverage()
        + ", min=" + streamStats.getMin()
        + ", max=" + streamStats.getMax());
// => stream summaryStatistics -> count=3, sum=7.5, avg=2.5, min=1.5, max=3.5
DoubleSummaryStatistics collected = DoubleStream.of(1.5, 2.5, 3.5)
        .boxed()
        .collect(Collectors.summarizingDouble(Double::doubleValue));
System.out.println("Collectors.summarizingDouble -> " + collected.getCount()
        + " 个值，总和 " + collected.getSum());
// => Collectors.summarizingDouble -> 3 个值，总和 7.5
```
<!-- /doctest -->

{{Members java.util.DoubleSummaryStatistics}}

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics}}

{{MemberCompat java.util.DoubleSummaryStatistics}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`DoubleStream`](../stream/DoubleStream/index.md)：基本类型 `double` 流，`summaryStatistics()` 返回本类的对象
- [`Collectors`](../stream/Collectors/index.md)：`summarizingDouble` 收集器的工厂
- [`DoubleConsumer`](../function/DoubleConsumer/index.md)：本类实现的接口
