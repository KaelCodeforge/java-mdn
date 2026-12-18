---
title: identity()
compat: java.util.function.DoubleUnaryOperator#identity
---

# identity()

```java
public static DoubleUnaryOperator identity()
```

## 描述

返回一个恒等运算符：对任何输入都原样返回该输入，不改变数值，也不做任何额外处理（`0.0`、`-0.0`、`NaN` 和无穷大都原样返回），且没有副作用。

需要“什么都不做”的占位运算符时直接用它，不要依赖两次调用返回同一个对象实例。

## 返回值

返回一个 `DoubleUnaryOperator`，对任意 `double` 值 `t` 都有 `identity().applyAsDouble(t) == t`。每次调用都返回一个恒等运算符。

## 示例

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#identity-basic -->
```java
DoubleUnaryOperator id = DoubleUnaryOperator.identity();
System.out.println("identity().applyAsDouble(7.5): " + id.applyAsDouble(7.5));
// => identity().applyAsDouble(7.5): 7.5
System.out.println("identity().applyAsDouble(-42.25): " + id.applyAsDouble(-42.25));
// => identity().applyAsDouble(-42.25): -42.25
System.out.println("identity().applyAsDouble(0.0): " + id.applyAsDouble(0.0));
// => identity().applyAsDouble(0.0): 0.0
System.out.println("identity().applyAsDouble(Double.NaN): " + id.applyAsDouble(Double.NaN));
// => identity().applyAsDouble(Double.NaN): NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoubleUnaryOperator#identity}}

## 参见

- {{Jref java.util.function.DoubleUnaryOperator#applyAsDouble}} —— 单个运算符本身
- {{Jref java.util.function.DoubleUnaryOperator#andThen}} —— 与恒等运算符组合不改变结果
- {{Jref java.util.function.DoubleUnaryOperator#compose}} —— 与恒等运算符组合不改变结果
- [`DoubleUnaryOperator`](../index.md) —— 这个接口的全部成员
