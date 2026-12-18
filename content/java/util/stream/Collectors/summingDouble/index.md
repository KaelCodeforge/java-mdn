---
title: summingDouble()
compat: java.util.stream.Collectors#summingDouble
---

# summingDouble()

`Collectors` 的 **`summingDouble`** 返回一个对每个输入元素应用 `double` 映射函数并求总和的收集器，结果为 `Double`。没有元素时结果为 `0.0`。

```java
public static Collector<T, ?, Double> summingDouble(java.util.function.ToDoubleFunction<? super T> mapper)
```

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>从元素中提取待相加的 <code>double</code> 值的函数。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, Double>`，收集结果是所有映射值之和；输入为空时返回 `0.0`。

## 说明

- 由于浮点加法的累积舍入误差，返回的总和可能随值的记录顺序而变化；按绝对值从小到大的顺序记录时通常更准确。
- 只要有一个映射值是 `NaN`，或者累加过程中某一步变成了 `NaN`，总和就是 `NaN`；同号无穷值相加仍保持正确的无穷大结果。
- 要同时拿到个数、总和、最小值、最大值和平均值，用 {{Jref java.util.stream.Collectors#summarizingDouble}}。

## 示例

**基本用法与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summingDouble-basic -->
```java
Double sum = Stream.of("1.5", "2.25", "3.0")
        .collect(Collectors.summingDouble(Double::parseDouble));
System.out.println("double 总和 = " + sum + "，类型 = " + sum.getClass().getSimpleName());
// => double 总和 = 6.75，类型 = Double
System.out.println("空流 = " + Stream.<String>empty().collect(Collectors.summingDouble(Double::parseDouble)));
// => 空流 = 0.0
```
<!-- /doctest -->

**NaN 与无穷大**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summingDouble-special -->
```java
Double withNaN = Stream.of(1.0, Double.NaN, 2.0)
        .collect(Collectors.summingDouble(x -> x));
System.out.println("含 NaN 的和 = " + withNaN);
// => 含 NaN 的和 = NaN
Double withPositiveInfinity = Stream.of(1.0, Double.POSITIVE_INFINITY, 2.0)
        .collect(Collectors.summingDouble(x -> x));
System.out.println("含正无穷的和 = " + withPositiveInfinity);
// => 含正无穷的和 = Infinity
Double withNegativeInfinity = Stream.of(1.0, Double.NEGATIVE_INFINITY, 2.0)
        .collect(Collectors.summingDouble(x -> x));
System.out.println("含负无穷的和 = " + withNegativeInfinity);
// => 含负无穷的和 = -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#summingDouble}}

## 参见

- {{Jref java.util.stream.Collectors#summingInt}}：整数求和
- {{Jref java.util.stream.Collectors#summingLong}}：长整数求和
- {{Jref java.util.stream.Collectors#averagingDouble}}：求平均
- {{Jref java.util.stream.Collectors#summarizingDouble}}：一次拿到汇总统计
- [`Collectors`](../index.md)：这个类型的全部成员
