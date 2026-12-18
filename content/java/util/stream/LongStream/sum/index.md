---
title: sum()
compat: java.util.stream.LongStream#sum
---

# sum()

```java
public abstract long sum()
```

## 描述

`sum` 返回本流元素之和。它是终结操作，也是归约的特例，等价于 `reduce(0L, Long::sum)`。

## 返回值

返回 `long` 类型的元素总和；空流返回 `0`。求和按 `long` 回绕规则处理溢出，超过 `long` 范围时不会抛异常，例如 `LongStream.of(Long.MAX_VALUE, 1L).sum()` 得到 `Long.MIN_VALUE`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#sum-basic -->
```java
System.out.println("1+2+3: " + LongStream.of(1, 2, 3).sum());
// => 1+2+3: 6
System.out.println("空流: " + LongStream.empty().sum());
// => 空流: 0
System.out.println("含负数: " + LongStream.of(-3, 5, -2).sum());
// => 含负数: 0
System.out.println("溢出回绕: " + LongStream.of(Long.MAX_VALUE, 1L).sum());
// => 溢出回绕: -9223372036854775808
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#sum}}

## 参见

- {{Jref java.util.stream.LongStream#reduce}}：自定义归约，可换成其它累积方式
- {{Jref java.util.stream.LongStream#summaryStatistics}}：同时得到总和、个数、最值与平均值
- {{Jref java.util.stream.LongStream#average}}：求平均值
- [`LongStream`](../index.md) —— 这个类型的全部成员
