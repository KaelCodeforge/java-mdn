---
title: sum()
compat: java.util.stream.IntStream#sum
---

# sum()

```java
public abstract int sum()
```

## 描述

`IntStream` 的 **`sum()`** 求流中所有元素的和。它是规约的特例，等价于 `reduce(0, Integer::sum)`，属于**终端操作**。

需要更大范围时先用 `mapToLong` 转成 `LongStream` 再求和。

## 返回值

返回 `int` 类型的元素总和。空流返回 `0`。累加按 `int` 的 32 位补码运算进行，溢出时**直接回绕**（例如 `Integer.MAX_VALUE` 再加 1 得到 `Integer.MIN_VALUE`），不会抛 `ArithmeticException`。

## 示例

**基本用法**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#sum-basic -->
```java
System.out.println("1..100 求和: " + IntStream.rangeClosed(1, 100).sum());
// => 1..100 求和: 5050
System.out.println("空流 sum(): " + IntStream.empty().sum());
// => 空流 sum(): 0
System.out.println("含负数: " + IntStream.of(-3, 10, -7).sum());
// => 含负数: 0
```
<!-- /doctest -->

**溢出回绕**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#sum-overflow -->
```java
int wrapped = IntStream.of(Integer.MAX_VALUE, 1).sum();
System.out.println("MAX_VALUE + 1 回绕成: " + wrapped);
// => MAX_VALUE + 1 回绕成: -2147483648
System.out.println("等于 Integer.MIN_VALUE: " + (wrapped == Integer.MIN_VALUE));
// => 等于 Integer.MIN_VALUE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#sum}}

## 参见

- {{Jref java.util.stream.IntStream#reduce}}：一般化的规约
- {{Jref java.util.stream.IntStream#summaryStatistics}}：同时给出和、个数、最值与平均
- {{Jref java.util.stream.IntStream#average}}：求平均值
- {{Jref java.util.stream.IntStream#mapToLong}}：转成 `long` 累加避免溢出
- [`IntStream`](../index.md)：这个类型的全部成员
