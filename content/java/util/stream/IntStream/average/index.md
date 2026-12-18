---
title: average()
compat: java.util.stream.IntStream#average
---

# average()

```java
public abstract OptionalDouble average()
```

## 描述

`IntStream` 的 **`average`** 返回一个 `OptionalDouble`，描述当前流中元素的算术平均值；流为空时返回空的 `OptionalDouble`。它是归约的一种特例，也是终端操作。

空流结果调用 `isPresent()` 为 `false`，直接调用 `getAsDouble()` 会抛 `NoSuchElementException`，应先用 `orElse(...)` 等方法给出默认值。平均值用 `double` 计算，所以两个 `Integer.MAX_VALUE` 的平均也不会溢出。

## 返回值

返回 `OptionalDouble`：非空流时包含平均值（以 `double` 计算），空流时是 `OptionalDouble.empty()`。

## 示例

**求平均值**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#average-basic -->
```java
OptionalDouble average = IntStream.of(1, 2, 3, 4).average();
System.out.println("average: " + average.getAsDouble());
// => average: 2.5
```
<!-- /doctest -->

**空流返回空 optional**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#average-empty -->
```java
OptionalDouble emptyAverage = IntStream.empty().average();
System.out.println("empty isPresent: " + emptyAverage.isPresent() + "，orElse(-1.0): " + emptyAverage.orElse(-1.0));
// => empty isPresent: false，orElse(-1.0): -1.0
```
<!-- /doctest -->

**单个元素**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#average-single -->
```java
System.out.println("average(7): " + IntStream.of(7).average().getAsDouble());
// => average(7): 7.0
```
<!-- /doctest -->

单个元素的平均值就是它自己转换成的 `double`。

**大数求平均不溢出**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#average-large -->
```java
System.out.println("两个 Integer.MAX_VALUE 的平均: "
        + IntStream.of(Integer.MAX_VALUE, Integer.MAX_VALUE).average().getAsDouble());
// => 两个 Integer.MAX_VALUE 的平均: 2.147483647E9
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#average}}

## 参见

- {{Jref java.util.stream.IntStream#sum}}：求和
- {{Jref java.util.stream.IntStream#count}}：计数
- {{Jref java.util.stream.IntStream#summaryStatistics}}：一次算出计数、总和、最小值、最大值和平均值
- {{Jref java.util.stream.IntStream#min}}：最小值
- {{Jref java.util.stream.IntStream#max}}：最大值
- [`IntStream`](../index.md)：这个类型的全部成员
