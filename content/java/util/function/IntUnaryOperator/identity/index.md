---
title: identity()
compat: java.util.function.IntUnaryOperator#identity
---

# identity()

```java
public static IntUnaryOperator identity()
```

## 描述

返回一个恒等运算符：对任何输入都原样返回该输入，不改变数值，也不做任何额外处理（`0`、负数和 `Integer.MIN_VALUE`、`Integer.MAX_VALUE` 都原样返回），且没有副作用。

需要“什么都不做”的占位运算符时直接用它，不要依赖两次调用返回同一个对象实例。

## 返回值

返回一个 `IntUnaryOperator`，对任意 `int` 值 `t` 都有 `identity().applyAsInt(t) == t`。每次调用都返回一个恒等运算符。

## 示例

<!-- doctest java/util/function/IntUnaryOperator/IntUnaryOperatorBasics.java#identity-basic -->
```java
IntUnaryOperator id = IntUnaryOperator.identity();
System.out.println("identity().applyAsInt(7): " + id.applyAsInt(7));
// => identity().applyAsInt(7): 7
System.out.println("identity().applyAsInt(-42): " + id.applyAsInt(-42));
// => identity().applyAsInt(-42): -42
System.out.println("identity().applyAsInt(0): " + id.applyAsInt(0));
// => identity().applyAsInt(0): 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.IntUnaryOperator#identity}}

## 参见

- {{Jref java.util.function.IntUnaryOperator#applyAsInt}} —— 单个运算符本身
- {{Jref java.util.function.IntUnaryOperator#andThen}} —— 与恒等运算符组合不改变结果
- {{Jref java.util.function.IntUnaryOperator#compose}} —— 与恒等运算符组合不改变结果
- [`IntUnaryOperator`](../index.md) —— 这个接口的全部成员
