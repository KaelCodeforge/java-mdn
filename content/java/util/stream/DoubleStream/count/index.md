---
title: count()
compat: java.util.stream.DoubleStream#count
---

# count()

```java
public abstract long count()
```

## 描述

`count` 返回本流元素的个数。它是终结操作，也是归约的特例，等价于 `mapToLong(e -> 1L).sum()`。

## 返回值

返回 `long` 类型的元素个数；空流返回 `0`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#count-basic -->
```java
System.out.println("count: " + DoubleStream.of(1.5, 2.5, 3.5).count());
// => count: 3
System.out.println("空流: " + DoubleStream.empty().count());
// => 空流: 0
System.out.println("filter 后: " + DoubleStream.of(1.5, 2.5, 3.5).filter(x -> x > 2).count());
// => filter 后: 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#count}}

## 参见

- {{Jref java.util.stream.DoubleStream#sum}}：求元素之和
- {{Jref java.util.stream.DoubleStream#summaryStatistics}}：一次得到个数与其它统计值
- {{Jref java.util.stream.DoubleStream#filter}}：先筛选再计数
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
