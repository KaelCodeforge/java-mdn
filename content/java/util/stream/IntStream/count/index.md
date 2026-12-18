---
title: count()
compat: java.util.stream.IntStream#count
---

# count()

```java
public abstract long count()
```

## 描述

`IntStream` 的 **`count`** 返回当前流中元素的个数。它是归约的特例，等价于 `mapToLong(e -> 1L).sum()`，是终端操作。

## 返回值

返回 `long` 类型的元素个数。流为空时返回 `0`。返回值用 `long` 而不是 `int`，能表示任意长度的流。调用 `count` 会消费流，之后流不能再被使用。

## 示例

**统计元素个数**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#count-basic -->
```java
System.out.println("count: " + IntStream.of(10, 20, 30).count());
// => count: 3
```
<!-- /doctest -->

**空流的个数**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#count-empty -->
```java
System.out.println("empty count: " + IntStream.empty().count());
// => empty count: 0
```
<!-- /doctest -->

**过滤后计数**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#count-filter -->
```java
long multiplesOfSeven = IntStream.rangeClosed(1, 100).filter(value -> value % 7 == 0).count();
System.out.println("1..100 中 7 的倍数个数: " + multiplesOfSeven);
// => 1..100 中 7 的倍数个数: 14
```
<!-- /doctest -->

**大范围的计数**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#count-range -->
```java
System.out.println("range(0, 1000000).count(): " + IntStream.range(0, 1_000_000).count());
// => range(0, 1000000).count(): 1000000
```
<!-- /doctest -->

`range` 产生的是原始 `int` 范围，计数结果是 `long`。

## 版本兼容性

{{Compat java.util.stream.IntStream#count}}

## 参见

- {{Jref java.util.stream.IntStream#sum}}：对元素求和
- {{Jref java.util.stream.IntStream#average}}：求平均值
- {{Jref java.util.stream.IntStream#filter}}：过滤元素
- {{Jref java.util.stream.IntStream#summaryStatistics}}：一次算出计数及其他统计量
- [`IntStream`](../index.md)：这个类型的全部成员
