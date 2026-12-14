---
title: identity()
compat: java.util.function.DoubleUnaryOperator#identity
generated: true
---

# identity()

原样返回输入的恒等函数

`DoubleUnaryOperator` 的 `identity` 是静态方法，不接收参数，返回 `DoubleUnaryOperator`。

```java
public static DoubleUnaryOperator identity()
```

> 规范原文：Returns a unary operator that always returns its input argument

## 返回值

a unary operator that always returns its input argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.DoubleUnaryOperator#identity}}

## 参见

- {{Jref java.util.function.DoubleUnaryOperator#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.DoubleUnaryOperator#applyAsDouble}} —— 同类的方法，放在一起看更清楚
- [`DoubleUnaryOperator`](../index.md) —— 这个类型的全部成员