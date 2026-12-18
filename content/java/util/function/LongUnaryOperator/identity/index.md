---
title: identity()
compat: java.util.function.LongUnaryOperator#identity
---

# identity()

```java
public static LongUnaryOperator identity()
```

## 描述

返回一个恒等运算符：对任何输入都原样返回该输入，不改变数值，也不做任何额外处理（`0L`、负数和 `Long.MIN_VALUE`、`Long.MAX_VALUE` 都原样返回），且没有副作用。

需要“什么都不做”的占位运算符时直接用它，不要依赖两次调用返回同一个对象实例。

## 返回值

返回一个 `LongUnaryOperator`，对任意 `long` 值 `t` 都有 `identity().applyAsLong(t) == t`。每次调用都返回一个恒等运算符。

## 示例

<!-- doctest java/util/function/LongUnaryOperator/LongUnaryOperatorBasics.java#identity-basic -->
```java
LongUnaryOperator id = LongUnaryOperator.identity();
System.out.println("identity().applyAsLong(3000000000L): " + id.applyAsLong(3000000000L));
// => identity().applyAsLong(3000000000L): 3000000000
System.out.println("identity().applyAsLong(-42L): " + id.applyAsLong(-42L));
// => identity().applyAsLong(-42L): -42
System.out.println("identity().applyAsLong(0L): " + id.applyAsLong(0L));
// => identity().applyAsLong(0L): 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.LongUnaryOperator#identity}}

## 参见

- {{Jref java.util.function.LongUnaryOperator#applyAsLong}} —— 单个运算符本身
- {{Jref java.util.function.LongUnaryOperator#andThen}} —— 与恒等运算符组合不改变结果
- {{Jref java.util.function.LongUnaryOperator#compose}} —— 与恒等运算符组合不改变结果
- [`LongUnaryOperator`](../index.md) —— 这个接口的全部成员
