---
title: average()
compat: java.util.stream.DoubleStream#average
---

# average()

```java
public abstract OptionalDouble average()
```

## 描述

`average` 返回描述本流元素算术平均值的 `OptionalDouble`；如果流为空则返回空的 `OptionalDouble`。它是终结操作，也是归约的特例。如果任一被记录的值为 `NaN`，或者累加过程中和曾在某处变成 `NaN`，平均值就是 `NaN`。

平均值可能随值的记录顺序而变化；实现可能使用补偿求和等技巧来减小数值和的误差。按绝对值递增的顺序排列元素往往能得到更准确的结果。非空结果可用 `getAsDouble()` 或 `orElse(...)` 取值。

## 返回值

返回 `OptionalDouble`：流非空时包含平均值，流为空时返回 `OptionalDouble.empty()`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#average-basic -->
```java
System.out.println("average(1.0,2.0,3.0,4.0): " + DoubleStream.of(1.0, 2.0, 3.0, 4.0).average());
// => average(1.0,2.0,3.0,4.0): OptionalDouble[2.5]
System.out.println("getAsDouble: " + DoubleStream.of(1.0, 2.0, 3.0, 4.0).average().getAsDouble());
// => getAsDouble: 2.5
System.out.println("空流: " + DoubleStream.empty().average());
// => 空流: OptionalDouble.empty
System.out.println("含 NaN: " + DoubleStream.of(1.0, Double.NaN, 3.0).average());
// => 含 NaN: OptionalDouble[NaN]
System.out.println("含无穷: " + DoubleStream.of(1.0, Double.POSITIVE_INFINITY).average());
// => 含无穷: OptionalDouble[Infinity]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#average}}

## 参见

- {{Jref java.util.stream.DoubleStream#sum}}：只求总和
- {{Jref java.util.stream.DoubleStream#summaryStatistics}}：一次得到个数、总和、平均值等多项统计
- {{Jref java.util.stream.DoubleStream#reduce}}：自定义归约
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
