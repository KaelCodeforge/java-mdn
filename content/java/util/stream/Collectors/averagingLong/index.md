---
title: averagingLong()
compat: java.util.stream.Collectors#averagingLong
---

# averagingLong()

`Collectors` 的 **`averagingLong`** 返回一个收集器：对每个输入元素应用 `mapper` 取出一个 `long` 值，再计算这些值的算术平均数，结果为 `Double`。没有元素时结果为 `0.0`。

```java
public static Collector<T, ?, Double> averagingLong(java.util.function.ToLongFunction<? super T> mapper)
```

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>从元素中提取待求平均值的 <code>long</code> 值的函数。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, Double>`，收集结果是所有映射值的算术平均数；输入为空时返回 `0.0`。

## 说明

内部用 `long` 累加映射值和元素个数，再做浮点除法。因为结果容器是 `Double`，小数部分会被保留。要与其它统计量一起获取，用 {{Jref java.util.stream.Collectors#summarizingLong}}。

## 示例

**基本用法与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#averagingLong-basic -->
```java
Double longAverage = Stream.of(10L, 20L, 30L).collect(Collectors.averagingLong(x -> x));
System.out.println("long 平均值 = " + longAverage);
// => long 平均值 = 20.0
System.out.println("空流平均值 = " + Stream.<Long>empty().collect(Collectors.averagingLong(x -> x)));
// => 空流平均值 = 0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#averagingLong}}

## 参见

- {{Jref java.util.stream.Collectors#averagingInt}}：对整数函数求平均
- {{Jref java.util.stream.Collectors#averagingDouble}}：对双精度函数求平均
- {{Jref java.util.stream.Collectors#summingLong}}：只求和
- {{Jref java.util.stream.Collectors#summarizingLong}}：一次拿到汇总统计
- [`Collectors`](../index.md)：这个类型的全部成员
