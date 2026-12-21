---
title: asDoubleStream()
compat: java.util.stream.LongStream#asDoubleStream
---

# asDoubleStream()

```java
public abstract DoubleStream asDoubleStream()
```

## 描述

返回一个由当前流元素转成 `double` 后组成的 `DoubleStream`，元素一一对应。

这是中间操作：惰性执行，不消耗原流，返回的是一个新流，后续仍可继续链式处理。

需要注意精度：`double` 只有 53 位尾数，而 `long` 的有效位数最多 63 位，超过 2^53 的整数转换成 `double` 时低位会被舍入。例如 `Long.MAX_VALUE - 1` 转成 `double` 得到 9.223372036854776E18，再强转回 `long` 已经拿不回原值。

## 返回值

返回新的 `DoubleStream`，每个 `long` 元素经过宽化基本类型转换变成 `double`，顺序与原流一致。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#asDoubleStream-basic -->
```java
DoubleStream doubles = LongStream.of(1L, 2L, 3L).asDoubleStream();
System.out.println("转成 double 后求和：" + doubles.sum());
// => 转成 double 后求和：6.0
System.out.println("转成 double 后平均：" + LongStream.of(1L, 2L, 3L).asDoubleStream().average().getAsDouble());
// => 转成 double 后平均：2.0
double rounded = LongStream.of(Long.MAX_VALUE - 1L).asDoubleStream().findFirst().getAsDouble();
System.out.println("Long.MAX_VALUE - 1 转 double 后 = " + rounded);
// => Long.MAX_VALUE - 1 转 double 后 = 9.223372036854776E18
System.out.println("再强转回 long 得到：" + ((long) rounded) + "，丢了精度：" + (((long) rounded) != Long.MAX_VALUE - 1L));
// => 再强转回 long 得到：9223372036854775807，丢了精度：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#asDoubleStream}}

## 参见

- {{Jref java.util.stream.LongStream#boxed}}：装箱成 `Stream<Long>`
- {{Jref java.util.stream.LongStream#mapToDouble}}：自定义每个元素的映射
- {{Jref java.util.stream.LongStream#average}}：在 `DoubleStream` 语义上求平均
- [`LongStream`](../index.md) —— 这个类型的全部成员
