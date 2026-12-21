---
title: applyAsDouble()
compat: java.util.function.DoubleUnaryOperator#applyAsDouble
---

# applyAsDouble()

```java
public abstract double applyAsDouble(double operand)
```

## 描述

对给定的 `double` 操作数应用本运算，返回计算结果。

`applyAsDouble` 是 `DoubleUnaryOperator` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> value * value` 就是在实现这个方法。它的形状和 `Function<Double, Double>` 的 `apply` 一样，只是入参和返回值都是原始类型 `double`。

## 参数

<dl class="api-list">
<dt><code>operand</code></dt>
<dd>要运算的 <code>double</code> 操作数。可能是 <code>NaN</code>、正负无穷或 <code>-0.0</code>，由实现按普通 <code>double</code> 运算规则处理。</dd>
</dl>

## 返回值

返回运算得到的 `double` 结果。什么运算由实现决定，接口本身不限制输入与输出，也没有为 `NaN` 或无穷大做特殊约定；实现中抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#apply-as-double-basic -->
```java
DoubleUnaryOperator squareBasic = value -> value * value;
System.out.println("applyAsDouble(4.0): " + squareBasic.applyAsDouble(4.0));
// => applyAsDouble(4.0): 16.0
DoubleUnaryOperator half = value -> value / 2.0;
System.out.println("applyAsDouble(5.0): " + half.applyAsDouble(5.0));
// => applyAsDouble(5.0): 2.5
DoubleUnaryOperator abs = value -> value < 0.0 ? -value : value;
System.out.println("applyAsDouble(-7.5): " + abs.applyAsDouble(-7.5));
// => applyAsDouble(-7.5): 7.5
System.out.println("applyAsDouble(Double.NaN): " + abs.applyAsDouble(Double.NaN));
// => applyAsDouble(Double.NaN): NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoubleUnaryOperator#applyAsDouble}}

## 参见

- {{Jref java.util.function.DoubleUnaryOperator#andThen}} —— 先算当前运算，再算传入的运算
- {{Jref java.util.function.DoubleUnaryOperator#compose}} —— 先算传入的运算，再算当前运算
- {{Jref java.util.function.DoubleUnaryOperator#identity}} —— 原样返回输入的恒等运算
- [`DoubleUnaryOperator`](../index.md) —— 这个接口的全部成员
