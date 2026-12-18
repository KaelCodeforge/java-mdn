---
title: IntBinaryOperator
compat: java.util.function.IntBinaryOperator
---

# IntBinaryOperator

**`IntBinaryOperator`** 是对两个 `int` 操作数做运算、产出一个 `int` 结果的二元运算函数式接口，是 `BinaryOperator<Integer>` 面向 `int` 原始类型的特化版本。

## 描述

`BinaryOperator<Integer>` 也能表示两个整数的运算，但两个入参和结果都要装箱、拆箱。`IntBinaryOperator` 三个位置全是原始类型 `int`，没有装箱开销，适合在归约、累加和数值计算里反复调用。

```java
public interface IntBinaryOperator
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.IntBinaryOperator#applyAsInt}}，接收的 `left`、`right` 按参数顺序传入，用 lambda 或方法引用实现最直接：

```java
IntBinaryOperator add = (left, right) -> left + right;
int sum = add.applyAsInt(15, 27);   // 42
IntBinaryOperator max = Math::max;
```

`int` 的算术运算溢出时静默回绕（不抛异常），例如 `Integer.MAX_VALUE + 1` 得到 `Integer.MIN_VALUE`；整数除法或取余的除数为 0 时抛 `ArithmeticException`。运算是否满足交换律、结合律完全由实现决定：减法、除法不是交换的，`(left, right) -> left - right` 的参数顺序会影响结果。接口本身不限制返回值范围，实现里的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/IntBinaryOperator/IntBinaryOperatorBasics.java#intro -->
```java
IntBinaryOperator add = (left, right) -> left + right;
IntBinaryOperator max = Math::max;
System.out.println("add.applyAsInt(15, 27): " + add.applyAsInt(15, 27));
// => add.applyAsInt(15, 27): 42
System.out.println("max.applyAsInt(15, 27): " + max.applyAsInt(15, 27));
// => max.applyAsInt(15, 27): 27
```
<!-- /doctest -->

{{Members java.util.function.IntBinaryOperator}}

## 版本兼容性

{{Compat java.util.function.IntBinaryOperator}}

{{MemberCompat java.util.function.IntBinaryOperator}}

## 参见

- [`IntUnaryOperator`](../IntUnaryOperator/index.md) —— `int` 到 `int` 的一元运算接口
- [`DoubleBinaryOperator`](../DoubleBinaryOperator/index.md) / [`LongBinaryOperator`](../LongBinaryOperator/index.md) —— 同族原始类型二元运算接口
- [`BinaryOperator`](../BinaryOperator/index.md) —— 泛型版本 `BinaryOperator<T>`
- [`IntFunction`](../IntFunction/index.md) —— 接收一个 `int`、返回对象的函数接口
- {{Jref java.util.function.IntBinaryOperator#applyAsInt}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
