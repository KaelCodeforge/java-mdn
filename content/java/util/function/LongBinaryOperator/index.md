---
title: LongBinaryOperator
compat: java.util.function.LongBinaryOperator
---

# LongBinaryOperator

**`LongBinaryOperator`** 是对两个 `long` 操作数做运算、产出一个 `long` 结果的二元运算函数式接口，是 `BinaryOperator<Long>` 面向 `long` 原始类型的特化版本。

## 描述

官方定义：`LongBinaryOperator` 表示对两个 `long` 值操作数进行运算并产生一个 `long` 值结果的操作，是 `BinaryOperator` 针对 `long` 的原始类型特化。`BinaryOperator<Long>` 也能表示两个 64 位整数的运算，但两个入参和结果都要装箱、拆箱。`LongBinaryOperator` 三个位置全是原始类型 `long`，没有装箱开销，适合在归约、累加和数值计算里反复调用。

```java
public interface LongBinaryOperator
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.LongBinaryOperator#applyAsLong}}，接收的 `left`、`right` 按参数顺序传入，用 lambda 实现最直接：

```java
LongBinaryOperator add = (left, right) -> left + right;
long sum = add.applyAsLong(3000000000L, 4000000000L);   // 7000000000
```

`long` 的算术运算溢出时静默回绕（不抛异常），除数为 0 时整数除法与取余会抛 `ArithmeticException`。运算是否满足交换律、结合律完全由实现决定：减法、除法不是交换的，`(left, right) -> left - right` 的参数顺序会影响结果。接口本身不限制返回值范围，实现里的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/LongBinaryOperator/LongBinaryOperatorBasics.java#intro -->
```java
LongBinaryOperator add = (left, right) -> left + right;
System.out.println("add.applyAsLong(3000000000L, 4000000000L): "
        + add.applyAsLong(3000000000L, 4000000000L));
// => add.applyAsLong(3000000000L, 4000000000L): 7000000000
LongBinaryOperator max = Math::max;
System.out.println("max.applyAsLong(-1L, 1L): " + max.applyAsLong(-1L, 1L));
// => max.applyAsLong(-1L, 1L): 1
```
<!-- /doctest -->

{{Members java.util.function.LongBinaryOperator}}

## 版本兼容性

{{Compat java.util.function.LongBinaryOperator}}

{{MemberCompat java.util.function.LongBinaryOperator}}

## 参见

- [`LongUnaryOperator`](../LongUnaryOperator/index.md) —— `long` 到 `long` 的一元运算接口
- [`IntBinaryOperator`](../IntBinaryOperator/index.md) / [`DoubleBinaryOperator`](../DoubleBinaryOperator/index.md) —— 同族原始类型二元运算接口
- [`BinaryOperator`](../BinaryOperator/index.md) —— 泛型版本 `BinaryOperator<T>`
- {{Jref java.util.function.LongBinaryOperator#applyAsLong}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
