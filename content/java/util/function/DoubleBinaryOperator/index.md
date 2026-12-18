---
title: DoubleBinaryOperator
compat: java.util.function.DoubleBinaryOperator
---

# DoubleBinaryOperator

**`DoubleBinaryOperator`** 是对两个 `double` 操作数做运算、产出一个 `double` 结果的二元运算函数式接口，是 `BinaryOperator<Double>` 面向 `double` 原始类型的特化版本。

## 描述

`BinaryOperator<Double>` 也能表示两个 `double` 的运算，但两个入参和结果都要装箱、拆箱。`DoubleBinaryOperator` 三个位置全是原始类型 `double`，没有这层开销，适合在归约、累加和数值计算里反复调用。

```java
public interface DoubleBinaryOperator
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.DoubleBinaryOperator#applyAsDouble}}，接收的 `left`、`right` 按参数顺序传入，用 lambda 实现最直接：

```java
DoubleBinaryOperator add = (left, right) -> left + right;
double sum = add.applyAsDouble(1.5, 2.25);   // 3.75
```

方法引用也能直接适配，例如 `Math::max`、`Math::hypot`、`Double::sum`。

浮点运算遵循 IEEE 754 的普通规则：除以 `0.0` 得到正负无穷，`0.0 / 0.0` 或任何涉及 `NaN` 的运算得到 `NaN`，都不会抛异常。运算是否满足交换律、结合律完全由实现决定：减法、除法不是交换的，`(left, right) -> left - right` 的参数顺序会影响结果。接口本身不限制返回值，实现里的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoubleBinaryOperator/DoubleBinaryOperatorBasics.java#intro -->
```java
DoubleBinaryOperator add = (left, right) -> left + right;
DoubleBinaryOperator max = Math::max;
System.out.println("add.applyAsDouble(1.5, 2.25): " + add.applyAsDouble(1.5, 2.25));
// => add.applyAsDouble(1.5, 2.25): 3.75
System.out.println("max.applyAsDouble(3.5, -2.0): " + max.applyAsDouble(3.5, -2.0));
// => max.applyAsDouble(3.5, -2.0): 3.5
```
<!-- /doctest -->

{{Members java.util.function.DoubleBinaryOperator}}

## 版本兼容性

{{Compat java.util.function.DoubleBinaryOperator}}

{{MemberCompat java.util.function.DoubleBinaryOperator}}

## 参见

- [`DoubleUnaryOperator`](../DoubleUnaryOperator/index.md) —— `double` 到 `double` 的一元运算接口
- [`IntBinaryOperator`](../IntBinaryOperator/index.md) / [`LongBinaryOperator`](../LongBinaryOperator/index.md) —— 同族原始类型二元运算接口
- [`BinaryOperator`](../BinaryOperator/index.md) —— 泛型版本 `BinaryOperator<T>`
- [`DoubleFunction`](../DoubleFunction/index.md) —— 接收一个 `double`、返回对象的函数接口
- {{Jref java.util.function.DoubleBinaryOperator#applyAsDouble}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
