---
title: LongToIntFunction
compat: java.util.function.LongToIntFunction
---

# LongToIntFunction

**`LongToIntFunction`** 是接收一个 `long` 参数、返回一个 `int` 结果的函数式接口，是 `Function<Long, Integer>` 面向原始类型的特化版本。

## 描述

`LongToIntFunction` 表示接受一个 `long` 值参数并产生 `int` 值结果的函数，是 `Function` 的 `long` 到 `int` 的原始类型特化。

`Function<Long, Integer>` 也能把 64 位整数映射成 32 位整数，但入参要装箱成 `Long`、结果要装箱成 `Integer`。`LongToIntFunction` 两端都是原始类型，没有装箱开销，适合在数值处理、索引计算、分桶这类需要把 `long` 收窄成 `int` 的场合使用。

```java
public interface LongToIntFunction
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.LongToIntFunction#applyAsInt}}，用 lambda 实现最直接：

```java
LongToIntFunction lastTwoDigits = v -> (int) Math.abs(v % 100);
int result = lastTwoDigits.applyAsInt(123456L);   // 56
```

从 `long` 到 `int` 是**窄化转换**：直接强转 `(int) v` 只保留低 32 位，超出 `int` 范围的值会被截断（例如 `4294967297L` 变成 `1`，`Long.MAX_VALUE` 变成 `-1`），静默进行、不抛异常。如果希望超出范围时报错而不是截断，可以在 lambda 里调用 `Math.toIntExact`，它超出 `int` 范围时抛 `ArithmeticException`。接口本身不限制输入范围，实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/LongToIntFunction/LongToIntFunctionBasics.java#intro -->
```java
LongToIntFunction lastTwoDigits = v -> (int) Math.abs(v % 100);
System.out.println("lastTwoDigits.applyAsInt(123456L): " + lastTwoDigits.applyAsInt(123456L));
// => lastTwoDigits.applyAsInt(123456L): 56
System.out.println("lastTwoDigits.applyAsInt(-42L): " + lastTwoDigits.applyAsInt(-42L));
// => lastTwoDigits.applyAsInt(-42L): 42
```
<!-- /doctest -->

{{Members java.util.function.LongToIntFunction}}

## 版本兼容性

{{Compat java.util.function.LongToIntFunction}}

{{MemberCompat java.util.function.LongToIntFunction}}

## 参见

- [`LongToDoubleFunction`](../LongToDoubleFunction/index.md) —— `long` 到 `double` 的同族接口
- [`IntUnaryOperator`](../IntUnaryOperator/index.md) —— `int` 到 `int` 的一元运算接口
- [`ToIntFunction`](../ToIntFunction/index.md) —— 泛型入参 `T` 到 `int` 的接口
- {{Jref java.util.function.LongToIntFunction#applyAsInt}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
