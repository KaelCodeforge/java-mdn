---
title: LongUnaryOperator
compat: java.util.function.LongUnaryOperator
---

# LongUnaryOperator

**`LongUnaryOperator`** 是对单个 `long` 操作数做运算、得到另一个 `long` 结果的一元运算函数式接口，是 `UnaryOperator` 面向 `long` 原始类型的特化版本。

## 描述

`UnaryOperator<Long>` 也能表示 `long` 到 `long` 的变换，但每次调用都要装箱、拆箱。`LongUnaryOperator` 入参和返回值都是原始类型 `long`，没有这层开销，适合在数值变换、循环和流式处理里反复使用，也能直接处理超过 `int` 范围的 64 位数值。

```java
public interface LongUnaryOperator
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.LongUnaryOperator#applyAsLong}}，用 lambda 实现最直接：

```java
LongUnaryOperator doubleIt = x -> x * 2;
long result = doubleIt.applyAsLong(3_000_000_000L);   // 6000000000
```

其余成员用于组合与占位：

| 成员 | 含义 | 结果顺序 |
|---|---|---|
| {{Jref java.util.function.LongUnaryOperator#andThen}} | 先算当前运算符，再算传入的运算符 | `f.andThen(g)` 即 `g(f(x))` |
| {{Jref java.util.function.LongUnaryOperator#compose}} | 先算传入的运算符，再算当前运算符 | `f.compose(g)` 即 `f(g(x))` |
| {{Jref java.util.function.LongUnaryOperator#identity}} | 恒等运算符，原样返回输入 | `identity().applyAsLong(x) == x` |

`andThen` 与 `compose` 返回的都是**新的**组合运算符，原运算符不变；它们在调用时就检查传入的运算符是否非 `null`，为 `null` 会立刻抛 `NullPointerException`。求值时任一运算符抛出的异常都会原样传给调用方，前一步抛异常则后一步不会执行。方向容易记混：方法名说的是“传入的那个运算符在什么位置”——`andThen(after)` 把 `after` 放在后面，`compose(before)` 把 `before` 放在前面。

`identity()` 在需要“不做任何变换”的默认值或占位时使用，例如作为可选的转换步骤默认为恒等运算符。

## 示例

<!-- doctest java/util/function/LongUnaryOperator/LongUnaryOperatorBasics.java#intro -->
```java
LongUnaryOperator doubleIt = x -> x * 2;
System.out.println("doubleIt.applyAsLong(3000000000L): " + doubleIt.applyAsLong(3000000000L));
// => doubleIt.applyAsLong(3000000000L): 6000000000
```
<!-- /doctest -->

{{Members java.util.function.LongUnaryOperator}}

## 版本兼容性

{{Compat java.util.function.LongUnaryOperator}}

{{MemberCompat java.util.function.LongUnaryOperator}}

## 参见

- [`IntUnaryOperator`](../IntUnaryOperator/index.md) —— 面向 `int` 的同族一元运算接口
- [`LongPredicate`](../LongPredicate/index.md) —— 同样面向 `long`、返回 `boolean` 的判断接口
- {{Jref java.util.function.UnaryOperator#apply}} —— 泛型版本 `UnaryOperator<T>` 的运算方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
