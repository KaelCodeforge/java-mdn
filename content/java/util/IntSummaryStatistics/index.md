---
title: IntSummaryStatistics
compat: java.util.IntSummaryStatistics
---

# IntSummaryStatistics

**`IntSummaryStatistics`** 是一个收集统计信息的状态对象：一边接收 `int` 值，一边累计**计数（count）、最小值（min）、最大值（max）、总和（sum）与平均值（average）**，五个结果一次遍历即可全部拿到。

## 描述

```java
public class IntSummaryStatistics implements java.util.function.IntConsumer
```

这个类专为和 `Stream` 配合而设计（但本身并不依赖流）。最常见的用法是给一个 `IntStream` 收集汇总统计：

```java
IntSummaryStatistics stats = intStream.collect(IntSummaryStatistics::new,
                                               IntSummaryStatistics::accept,
                                               IntSummaryStatistics::combine);
```

它也可以直接作为流的**归约目标**（reduction target），例如按某个字段汇总一组对象：

```java
IntSummaryStatistics stats = people.stream()
                                   .collect(Collectors.summarizingInt(Person::getDependents));
```

这条语句在一次遍历里算出人数，以及每个人「受抚养人数」的最小值、最大值、总和与平均值。

### 怎么使用

`IntSummaryStatistics` 同时实现了 `IntConsumer`，所以最直接的用法就是：

1. 用 `new IntSummaryStatistics()` 创建空实例；
2. 逐个调用 {{Jref java.util.IntSummaryStatistics#accept}} 记录数值（或把它的 `accept` 方法引用交给流、集合的遍历方法）；
3. 用 {{Jref java.util.IntSummaryStatistics#getCount}}、{{Jref java.util.IntSummaryStatistics#getSum}}、{{Jref java.util.IntSummaryStatistics#getMin}}、{{Jref java.util.IntSummaryStatistics#getMax}}、{{Jref java.util.IntSummaryStatistics#getAverage}} 读取结果；
4. 需要合并两组统计时调用 {{Jref java.util.IntSummaryStatistics#combine}}。

一个实例只是**状态容器**，本身不保存原始数值：记录过哪些数已经不可回放，能读出来的只有上述五项统计量。没有记录任何值时：计数与总和为 `0`，平均值为 `0.0`，最小值是 `Integer.MAX_VALUE`，最大值是 `Integer.MIN_VALUE`。

### 线程安全和溢出

这个实现**不是线程安全的**。但把它用在并行流上是安全的，例如 {{Jref java.util.stream.Collectors#summarizingInt}} 在并行流里由 `Stream.collect` 负责划分、隔离与合并，得到正确结果。

这个实现**不检查总和的溢出**：`sum` 用 `long` 累加，超出 `long` 范围时会按二进制补码回绕。

## 示例

**逐个记录、读取五项统计量并合并**

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#class-overview -->
```java
{
    IntSummaryStatistics overview = new IntSummaryStatistics();
    overview.accept(3);
    overview.accept(1);
    overview.accept(4);
    System.out.println("逐个 accept 后: count=" + overview.getCount()
            + "，sum=" + overview.getSum()
            + "，min=" + overview.getMin()
            + "，max=" + overview.getMax()
            + "，average=" + overview.getAverage());
// => 逐个 accept 后: count=3，sum=8，min=1，max=4，average=2.6666666666666665
    IntSummaryStatistics other = new IntSummaryStatistics();
    other.accept(2);
    other.accept(5);
    overview.combine(other);
    System.out.println("combine 另一组 [2, 5] 后: count=" + overview.getCount()
            + "，sum=" + overview.getSum()
            + "，min=" + overview.getMin()
            + "，max=" + overview.getMax()
            + "，average=" + overview.getAverage());
// => combine 另一组 [2, 5] 后: count=5，sum=15，min=1，max=5，average=3.0
}
```
<!-- /doctest -->

## 成员一览

{{Members java.util.IntSummaryStatistics}}

## 版本兼容性

{{Compat java.util.IntSummaryStatistics}}

{{MemberCompat java.util.IntSummaryStatistics}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`DoubleSummaryStatistics`](../DoubleSummaryStatistics/index.md) —— `double` 版本的汇总统计
- [`LongSummaryStatistics`](../LongSummaryStatistics/index.md) —— `long` 版本的汇总统计
- [`IntStream.summaryStatistics`](../stream/IntStream/summaryStatistics/index.md) —— 对流中的 `int` 元素直接生成统计结果
- [`Collectors.summarizingInt`](../stream/Collectors/summarizingInt/index.md) —— 按字段对对象流做汇总统计
