---
title: LongSummaryStatistics
compat: java.util.LongSummaryStatistics
---

# LongSummaryStatistics

**`LongSummaryStatistics`** 是一个收集数值统计信息的状态对象：一边接收 `long`（也接收 `int`）值，一边维护计数、最小值、最大值、总和与平均值。

## 描述

用于收集计数、最小值、最大值、总和与平均值等统计信息的状态对象。

```java
public class LongSummaryStatistics implements java.util.function.LongConsumer, java.util.function.IntConsumer
```

典型用法是作为流的归约容器。它被设计为可以和流（stream）配合工作，但本身并不依赖流：例如可以这样在 `long` 流上计算汇总统计，把一个空实例作为起点、`accept` 作为逐值累积、`combine` 作为分片合并：

```java
LongSummaryStatistics stats = longStream.collect(
    LongSummaryStatistics::new,
    LongSummaryStatistics::accept,
    LongSummaryStatistics::combine);
```

也可以直接作为 `Stream.collect(Collector)` 的归约目标，例如用 `Collectors.summarizingLong` 一次性收集一个字段的统计信息：

```java
LongSummaryStatistics stats = people.stream()
    .collect(Collectors.summarizingLong(Person::getAge));
```

这两种写法都在**单趟遍历**里同时算出计数、最小值、最大值、总和与平均值。

空实例的各项初值为：计数 `0`、总和 `0`、最小值 `Long.MAX_VALUE`、最大值 `Long.MIN_VALUE`、平均值 `0.0`。因此 `getMin` 与 `getMax` 在没有收录任何值时会返回哨兵值，要区分「没有值」和「恰好收录了极值」需要看 `getCount()` 是否大于 `0`。

它实现了 `LongConsumer` 与 `IntConsumer`：`accept(long)` 与 `accept(int)` 既是普通方法，也是两个函数式接口的抽象方法，`int` 会拓宽成 `long` 后计入同一套统计。

**线程安全**：该实现**不是线程安全的**。不过把 `Collectors.summarizingLong` 用在并行流上是安全的，因为 `Stream.collect` 的并行实现会负责分区、隔离与结果合并，保证合并过程安全且高效。

**溢出**：该实现**不检查总和是否溢出**。总和按 `long` 相加，超出范围会回绕，进而让 `getSum` 与 `getAverage` 的结果失真，需要精确求和时应另选 `BigInteger` 等手段。

`toString()` 返回适合调试的非空字符串，但确切格式未指定，可能随实现或版本变化。

## 示例

**用流归约收集统计量**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#overview-stream -->
```java
LongSummaryStatistics streamStats = LongStream.of(4L, 8L, 6L)
        .collect(LongSummaryStatistics::new, LongSummaryStatistics::accept, LongSummaryStatistics::combine);
System.out.println("collect 统计: count=" + streamStats.getCount() + ", sum=" + streamStats.getSum()
        + ", min=" + streamStats.getMin() + ", max=" + streamStats.getMax()
        + ", average=" + streamStats.getAverage());
// => collect 统计: count=3, sum=18, min=4, max=8, average=6.0
LongSummaryStatistics collected = LongStream.of(4L, 8L, 6L)
        .boxed()
        .collect(Collectors.summarizingLong(v -> v));
System.out.println("summarizingLong: count=" + collected.getCount() + ", sum=" + collected.getSum()
        + ", min=" + collected.getMin() + ", max=" + collected.getMax());
// => summarizingLong: count=3, sum=18, min=4, max=8
System.out.println("实现 LongConsumer: " + (streamStats instanceof java.util.function.LongConsumer)
        + "，实现 IntConsumer: " + (streamStats instanceof java.util.function.IntConsumer));
// => 实现 LongConsumer: true，实现 IntConsumer: true
```
<!-- /doctest -->

同一组值无论用三参数的 `collect` 还是 `Collectors.summarizingLong`，得到的计数、总和、最小值、最大值都一致。

## 成员一览

{{Members java.util.LongSummaryStatistics}}

## 版本兼容性

{{Compat java.util.LongSummaryStatistics}}

{{MemberCompat java.util.LongSummaryStatistics}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`Collectors`](../stream/Collectors/index.md)：`summarizingLong` 等汇总收集器
- [`LongStream`](../stream/LongStream/index.md)：`summaryStatistics()` 等数值流方法
- [`IntSummaryStatistics`](../IntSummaryStatistics/index.md)：`int` 版本的同类统计对象
- [`DoubleSummaryStatistics`](../DoubleSummaryStatistics/index.md)：`double` 版本的同类统计对象
