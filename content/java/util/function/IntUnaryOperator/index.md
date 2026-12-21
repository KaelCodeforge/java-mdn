---
title: IntUnaryOperator
compat: java.util.function.IntUnaryOperator
---

# IntUnaryOperator

**`IntUnaryOperator`** 是对单个 `int` 操作数做运算、得到另一个 `int` 结果的一元运算函数式接口，是 `UnaryOperator` 面向 `int` 原始类型的特化版本。

## 描述

`IntUnaryOperator` 表示作用于单个 `int` 值操作数、产生 `int` 值结果的操作，是 `UnaryOperator` 针对 `int` 的原始类型特化。`UnaryOperator<Integer>` 也能表示 `int` 到 `int` 的变换，但每次调用都要装箱、拆箱。`IntUnaryOperator` 入参和返回值都是原始类型 `int`，没有这层开销，适合在数值变换、循环和流式处理里反复使用。

```java
public interface IntUnaryOperator
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.IntUnaryOperator#applyAsInt}}，用 lambda 实现最直接：

```java
IntUnaryOperator square = x -> x * x;
int result = square.applyAsInt(5);   // 25
```

其余成员用于组合与占位：

| 成员 | 含义 | 结果顺序 |
|---|---|---|
| {{Jref java.util.function.IntUnaryOperator#andThen}} | 先算当前运算符，再算传入的运算符 | `f.andThen(g)` 即 `g(f(x))` |
| {{Jref java.util.function.IntUnaryOperator#compose}} | 先算传入的运算符，再算当前运算符 | `f.compose(g)` 即 `f(g(x))` |
| {{Jref java.util.function.IntUnaryOperator#identity}} | 恒等运算符，原样返回输入 | `identity().applyAsInt(x) == x` |

`andThen` 与 `compose` 返回的都是**新的**组合运算符，原运算符不变；它们在调用时就检查传入的运算符是否非 `null`，为 `null` 会立刻抛 `NullPointerException`。求值时任一运算符抛出的异常都会原样传给调用方，前一步抛异常则后一步不会执行。方向容易记混：方法名说的是“传入的那个运算符在什么位置”——`andThen(after)` 把 `after` 放在后面，`compose(before)` 把 `before` 放在前面。

`identity()` 在需要“不做任何变换”的默认值或占位时使用，例如作为可选的转换步骤默认为恒等运算符。

## 示例

<!-- doctest java/util/function/IntUnaryOperator/IntUnaryOperatorBasics.java#intro -->
```java
IntUnaryOperator square = x -> x * x;
IntUnaryOperator doubleIt = x -> x * 2;
System.out.println("square.applyAsInt(5): " + square.applyAsInt(5));
// => square.applyAsInt(5): 25
System.out.println("doubleIt.andThen(square).applyAsInt(3): " + doubleIt.andThen(square).applyAsInt(3));
// => doubleIt.andThen(square).applyAsInt(3): 36
```
<!-- /doctest -->

{{Members java.util.function.IntUnaryOperator}}

## 版本兼容性

{{Compat java.util.function.IntUnaryOperator}}

{{MemberCompat java.util.function.IntUnaryOperator}}

## 参见

- [`LongUnaryOperator`](../LongUnaryOperator/index.md) —— 面向 `long` 的同族一元运算接口
- [`IntPredicate`](../IntPredicate/index.md) —— 同样面向 `int`、返回 `boolean` 的判断接口
- {{Jref java.util.function.Function#apply}} —— 泛型版本 `UnaryOperator<T>` 的运算方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
