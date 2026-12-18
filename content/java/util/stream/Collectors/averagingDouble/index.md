---
title: averagingDouble()
compat: java.util.stream.Collectors#averagingDouble
---

# averagingDouble()

```java
public static Collector<T, ?, Double> averagingDouble(java.util.function.ToDoubleFunction<? super T> mapper)
```

## 描述

`Collectors` 的 **`averagingDouble`** 返回一个收集器：对每个输入元素应用 `mapper` 取出一个 `double` 值，再计算这些值的算术平均数，结果为 `Double`。没有元素时结果为 `0.0`。

- 由于浮点加法的累积舍入误差，返回的平均值可能随值的记录顺序而变化；按绝对值从小到大的顺序记录时通常能得到更准确的结果。
- 只要有一个映射值是 `NaN`，或者累加过程中某一步变成了 `NaN`，平均值就是 `NaN`。
- `double` 可以精确表示 `-2^53` 到 `2^53` 之间的所有连续整数；如果元素个数超过 `2^53`，求平均时的除数会饱和在 `2^53`，带来额外的数值误差。
- 要同时拿到个数、总和、最小值、最大值和平均值，用 {{Jref java.util.stream.Collectors#summarizingDouble}}。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>从元素中提取待求平均值的 <code>double</code> 值的函数。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, Double>`，收集结果是所有映射值的算术平均数；输入为空时返回 `0.0`。结果类型固定是 `Double`，即使原始数据是整数也按双精度求平均。

## 示例

**基本用法、空流与 NaN**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#averagingDouble-basic -->
```java
Double doubleAverage = Stream.of("1.0", "2.0", "6.0")
        .collect(Collectors.averagingDouble(Double::parseDouble));
System.out.println("double 平均值 = " + doubleAverage);
// => double 平均值 = 3.0
System.out.println("空流平均值 = "
        + Stream.<String>empty().collect(Collectors.averagingDouble(Double::parseDouble)));
// => 空流平均值 = 0.0
Double nanAverage = Stream.of(1.0, Double.NaN)
        .collect(Collectors.averagingDouble(x -> x));
System.out.println("含 NaN 的平均 = " + nanAverage);
// => 含 NaN 的平均 = NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#averagingDouble}}

## 参见

- {{Jref java.util.stream.Collectors#averagingInt}}：对整数函数求平均
- {{Jref java.util.stream.Collectors#averagingLong}}：对长整数函数求平均
- {{Jref java.util.stream.Collectors#summingDouble}}：只求和
- {{Jref java.util.stream.Collectors#summarizingDouble}}：一次拿到汇总统计
- [`Collectors`](../index.md)：这个类型的全部成员
