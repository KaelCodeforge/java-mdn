---
title: DoubleUnaryOperator
compat: java.util.function.DoubleUnaryOperator
---

# DoubleUnaryOperator

**`DoubleUnaryOperator`** 是对单个 `double` 操作数做运算、得到另一个 `double` 结果的一元运算函数式接口，是 `UnaryOperator` 面向 `double` 原始类型的特化版本。

## 描述

`DoubleUnaryOperator` 表示对单个 `double` 值操作数进行运算并产生一个 `double` 值结果的操作，是 `UnaryOperator` 面向 `double` 原始类型的特化版本；它的函数式方法是 `applyAsDouble(double)`，因此是一个函数式接口。

`UnaryOperator<Double>` 也能表示 `double` 到 `double` 的变换，但每次调用都要装箱、拆箱。`DoubleUnaryOperator` 入参和返回值都是原始类型 `double`，没有这层开销，适合在数值变换、循环和流式处理里反复使用。

```java
public interface DoubleUnaryOperator
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.DoubleUnaryOperator#applyAsDouble}}，用 lambda 实现最直接：

```java
DoubleUnaryOperator square = value -> value * value;
double result = square.applyAsDouble(2.5);   // 6.25
```

其余成员用于组合与占位：

| 成员 | 含义 | 结果顺序 |
|---|---|---|
| {{Jref java.util.function.DoubleUnaryOperator#andThen}} | 先算当前运算符，再算传入的运算符 | `f.andThen(g)` 即 `g(f(x))` |
| {{Jref java.util.function.DoubleUnaryOperator#compose}} | 先算传入的运算符，再算当前运算符 | `f.compose(g)` 即 `f(g(x))` |
| {{Jref java.util.function.DoubleUnaryOperator#identity}} | 恒等运算符，原样返回输入 | `identity().applyAsDouble(x) == x` |

`andThen` 与 `compose` 返回的都是**新的**组合运算符，原运算符不变；它们在调用时就检查传入的运算符是否非 `null`，为 `null` 会立刻抛 `NullPointerException`。求值时任一运算符抛出的异常都会原样传给调用方，前一步抛异常则后一步不会执行。方向容易记混：方法名说的是“传入的那个运算符在什么位置”——`andThen(after)` 把 `after` 放在后面，`compose(before)` 把 `before` 放在前面。

`identity()` 在需要“不做任何变换”的默认值或占位时使用，例如作为可选的转换步骤默认为恒等运算符。浮点特殊值 `NaN`、`-0.0` 和无穷大同样原样传递，接口不会做额外处理。

## 示例

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#intro -->
```java
DoubleUnaryOperator square = value -> value * value;
DoubleUnaryOperator doubleIt = value -> value * 2.0;
System.out.println("square.applyAsDouble(2.5): " + square.applyAsDouble(2.5));
// => square.applyAsDouble(2.5): 6.25
System.out.println("doubleIt.andThen(square).applyAsDouble(3.0): "
        + doubleIt.andThen(square).applyAsDouble(3.0));
// => doubleIt.andThen(square).applyAsDouble(3.0): 36.0
```
<!-- /doctest -->

{{Members java.util.function.DoubleUnaryOperator}}

## 版本兼容性

{{Compat java.util.function.DoubleUnaryOperator}}

{{MemberCompat java.util.function.DoubleUnaryOperator}}

## 参见

- [`IntUnaryOperator`](../IntUnaryOperator/index.md) —— 面向 `int` 的同族一元运算接口
- [`LongUnaryOperator`](../LongUnaryOperator/index.md) —— 面向 `long` 的同族一元运算接口
- [`DoublePredicate`](../DoublePredicate/index.md) —— 同样面向 `double`、返回 `boolean` 的判断接口
- {{Jref java.util.function.Function#apply}} —— 泛型版本 `UnaryOperator<T>` 的运算方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
