---
title: identity()
compat: java.util.function.IntUnaryOperator#identity
generated: true
---

# identity()

原样返回输入的恒等函数

`IntUnaryOperator` 的 `identity` 是静态方法，不接收参数，返回 `IntUnaryOperator`。

```java
public static IntUnaryOperator identity()
```

> 规范原文：Returns a unary operator that always returns its input argument

## 返回值

a unary operator that always returns its input argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.IntUnaryOperator#identity}}

## 参见

- {{Jref java.util.function.IntUnaryOperator#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.IntUnaryOperator#applyAsInt}} —— 同类的方法，放在一起看更清楚
- [`IntUnaryOperator`](../index.md) —— 这个类型的全部成员