---
title: applyAsDouble()
compat: java.util.function.DoubleBinaryOperator#applyAsDouble
---

# applyAsDouble()

```java
public abstract double applyAsDouble(double left, double right)
```

## 描述

对两个 `double` 操作数应用这个运算，返回一个 `double` 结果。

`applyAsDouble` 是 `DoubleBinaryOperator` 唯一的抽象方法（函数式方法），写 lambda 如 `(left, right) -> left + right` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>left</code></dt>
<dd>第一个操作数（左操作数）。可以是任意 <code>double</code>，包括 <code>NaN</code>、正负无穷和 <code>-0.0</code>。</dd>
<dt><code>right</code></dt>
<dd>第二个操作数（右操作数）。传入顺序与参数顺序一致，对减法、除法这类不满足交换律的运算会直接影响结果。</dd>
</dl>

## 返回值

返回两个操作数运算后的 `double` 结果，完全由实现决定，可能是有限数、`NaN`、正负无穷或 `-0.0`。浮点运算不会因除以 `0.0` 或溢出抛异常；接口不做额外检查，实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoubleBinaryOperator/DoubleBinaryOperatorBasics.java#apply-as-double-basic -->
```java
DoubleBinaryOperator multiply = (left, right) -> left * right;
System.out.println("multiply(2.5, 4.0): " + multiply.applyAsDouble(2.5, 4.0));
// => multiply(2.5, 4.0): 10.0
DoubleBinaryOperator addBasic = (left, right) -> left + right;
System.out.println("add(0.1, 0.2): " + addBasic.applyAsDouble(0.1, 0.2));
// => add(0.1, 0.2): 0.30000000000000004
DoubleBinaryOperator hypot = Math::hypot;
System.out.println("hypot(3.0, 4.0): " + hypot.applyAsDouble(3.0, 4.0));
// => hypot(3.0, 4.0): 5.0
```
<!-- /doctest -->

**操作数顺序**

<!-- doctest java/util/function/DoubleBinaryOperator/DoubleBinaryOperatorBasics.java#apply-as-double-order -->
```java
DoubleBinaryOperator subtract = (left, right) -> left - right;
System.out.println("subtract(10.0, 3.0): " + subtract.applyAsDouble(10.0, 3.0));
// => subtract(10.0, 3.0): 7.0
System.out.println("subtract(3.0, 10.0): " + subtract.applyAsDouble(3.0, 10.0));
// => subtract(3.0, 10.0): -7.0
```
<!-- /doctest -->

**特殊浮点值**

<!-- doctest java/util/function/DoubleBinaryOperator/DoubleBinaryOperatorBasics.java#apply-as-double-special -->
```java
DoubleBinaryOperator divide = (left, right) -> left / right;
System.out.println("divide(1.0, 0.0): " + divide.applyAsDouble(1.0, 0.0));
// => divide(1.0, 0.0): Infinity
System.out.println("divide(0.0, 0.0): " + divide.applyAsDouble(0.0, 0.0));
// => divide(0.0, 0.0): NaN
System.out.println("multiply(NaN, 2.0): " + multiply.applyAsDouble(Double.NaN, 2.0));
// => multiply(NaN, 2.0): NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoubleBinaryOperator#applyAsDouble}}

## 参见

- [`DoubleBinaryOperator`](../index.md) —— 这个接口的全部成员
- [`DoubleUnaryOperator`](../../DoubleUnaryOperator/index.md) —— `double` 到 `double` 的一元运算接口
- [`BinaryOperator`](../../BinaryOperator/index.md) —— 泛型版本 `BinaryOperator<T>`
- {{Jref java.util.function.DoubleBinaryOperator#applyAsDouble}} —— 本接口的函数式方法
