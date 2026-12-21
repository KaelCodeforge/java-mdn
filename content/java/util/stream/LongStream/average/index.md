---
title: average()
compat: java.util.stream.LongStream#average
---

# average()

```java
public abstract OptionalDouble average()
```

## 描述

返回描述当前流元素算术平均值的 `OptionalDouble`；流为空时返回空的可选值。

流为空时直接调用 `getAsDouble()` 会抛 `NoSuchElementException`，需要默认值时用 `orElse(...)`。

这是终结操作，也是归约的一种特例；流被消费后不能再次使用。平均值是 `double` 运算，元素很大或很多时可能存在正常的浮点舍入误差。

## 返回值

返回 `OptionalDouble`：

- 流非空时，包含所有元素的算术平均值，按 `double` 汇总计算，例如 `[1, 2, 3, 4]` 得到 `2.5`。
- 流为空时，返回空的可选值（`isPresent()` 为 `false`）。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#average-basic -->
```java
OptionalDouble avg = LongStream.of(1L, 2L, 3L, 4L).average();
System.out.println("有值时 isPresent：" + avg.isPresent());
// => 有值时 isPresent：true
System.out.println("平均值：" + avg.getAsDouble());
// => 平均值：2.5
OptionalDouble emptyAvg = LongStream.empty().average();
System.out.println("空流 isPresent：" + emptyAvg.isPresent());
// => 空流 isPresent：false
System.out.println("空流 orElse(-1)：" + LongStream.empty().average().orElse(-1.0));
// => 空流 orElse(-1)：-1.0
System.out.println("也能得小数：" + LongStream.of(1L, 2L).average().getAsDouble());
// => 也能得小数：1.5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#average}}

## 参见

- {{Jref java.util.stream.LongStream#sum}}：求和
- {{Jref java.util.stream.LongStream#count}}：元素个数
- {{Jref java.util.stream.LongStream#summaryStatistics}}：一次得到个数、和、最小、最大、平均
- {{Jref java.util.stream.LongStream#reduce-long-LongBinaryOperator}}：平均值背后的归约模型
- [`LongStream`](../index.md) —— 这个类型的全部成员
