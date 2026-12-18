---
title: averagingInt()
compat: java.util.stream.Collectors#averagingInt
---

# averagingInt()

`Collectors` 的 **`averagingInt`** 返回一个收集器：对每个输入元素应用 `mapper` 取出一个 `int` 值，再计算这些值的算术平均数，结果为 `Double`。没有元素时结果为 `0.0`。

```java
public static Collector<T, ?, Double> averagingInt(java.util.function.ToIntFunction<? super T> mapper)
```

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>从元素中提取待求平均值的 <code>int</code> 值的函数。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, Double>`，收集结果是所有映射值的算术平均数；输入为空时返回 `0.0`。返回值是 `Double` 而不是整数，所以 `1` 和 `2` 的平均是 `1.5`，不会发生整数除法截断。

## 说明

内部用 `long` 累加映射值和元素个数，最后再做浮点除法，因此不会因为求和过程中的整数溢出而影响平均值。要与其它统计量一起获取，用 {{Jref java.util.stream.Collectors#summarizingInt}}。

## 示例

**基本用法、空流与小数结果**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#averagingInt-basic -->
```java
Double average = Stream.of(1, 2, 3, 4).collect(Collectors.averagingInt(x -> x));
System.out.println("平均值 = " + average + "，类型 = " + average.getClass().getSimpleName());
// => 平均值 = 2.5，类型 = Double
System.out.println("1 和 2 的平均 = " + Stream.of(1, 2).collect(Collectors.averagingInt(x -> x)));
// => 1 和 2 的平均 = 1.5
System.out.println("空流平均值 = " + Stream.<Integer>empty().collect(Collectors.averagingInt(x -> x)));
// => 空流平均值 = 0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#averagingInt}}

## 参见

- {{Jref java.util.stream.Collectors#averagingLong}}：对长整数函数求平均
- {{Jref java.util.stream.Collectors#averagingDouble}}：对双精度函数求平均
- {{Jref java.util.stream.Collectors#summingInt}}：只求和
- {{Jref java.util.stream.Collectors#summarizingInt}}：一次拿到汇总统计
- [`Collectors`](../index.md)：这个类型的全部成员
