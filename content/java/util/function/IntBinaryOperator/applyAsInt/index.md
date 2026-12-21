---
title: applyAsInt()
compat: java.util.function.IntBinaryOperator#applyAsInt
---

# applyAsInt()

```java
public abstract int applyAsInt(int left, int right)
```

## 描述

对两个 `int` 操作数应用这个运算，返回一个 `int` 结果。

`applyAsInt` 是 `IntBinaryOperator` 唯一的抽象方法（函数式方法），写 lambda 如 `(left, right) -> left + right` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>left</code></dt>
<dd>第一个操作数（左操作数），可以是任意 <code>int</code> 值。</dd>
<dt><code>right</code></dt>
<dd>第二个操作数（右操作数）。传入顺序与参数顺序一致，对减法、除法这类不满足交换律的运算会直接影响结果。</dd>
</dl>

## 返回值

返回两个操作数运算后的 `int` 结果，完全由实现决定。`int` 算术溢出时静默回绕为 32 位补码结果，接口不做检查；整数除法或取余的除数为 0 时抛出 `ArithmeticException`（由运算本身抛出，不是接口规定的额外检查）。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/IntBinaryOperator/IntBinaryOperatorBasics.java#apply-as-int-basic -->
```java
IntBinaryOperator multiply = (left, right) -> left * right;
System.out.println("multiply(6, 7): " + multiply.applyAsInt(6, 7));
// => multiply(6, 7): 42
IntBinaryOperator gcd = IntBinaryOperatorBasics::gcd;
System.out.println("gcd(48, 18): " + gcd.applyAsInt(48, 18));
// => gcd(48, 18): 6
```
<!-- /doctest -->

**操作数顺序**

<!-- doctest java/util/function/IntBinaryOperator/IntBinaryOperatorBasics.java#apply-as-int-order -->
```java
IntBinaryOperator subtract = (left, right) -> left - right;
System.out.println("subtract(10, 3): " + subtract.applyAsInt(10, 3));
// => subtract(10, 3): 7
System.out.println("subtract(3, 10): " + subtract.applyAsInt(3, 10));
// => subtract(3, 10): -7
IntBinaryOperator divide = (left, right) -> left / right;
System.out.println("divide(100, 4): " + divide.applyAsInt(100, 4));
// => divide(100, 4): 25
System.out.println("divide(4, 100): " + divide.applyAsInt(4, 100));
// => divide(4, 100): 0
```
<!-- /doctest -->

**溢出回绕**

<!-- doctest java/util/function/IntBinaryOperator/IntBinaryOperatorBasics.java#apply-as-int-overflow -->
```java
IntBinaryOperator addOverflow = (left, right) -> left + right;
System.out.println("MAX_VALUE + 1: " + addOverflow.applyAsInt(Integer.MAX_VALUE, 1));
// => MAX_VALUE + 1: -2147483648
IntBinaryOperator multiplyOverflow = (left, right) -> left * right;
System.out.println("100000 * 100000: " + multiplyOverflow.applyAsInt(100000, 100000));
// => 100000 * 100000: 1410065408
```
<!-- /doctest -->

**除零异常**

<!-- doctest java/util/function/IntBinaryOperator/IntBinaryOperatorBasics.java#apply-as-int-exception -->
```java
IntBinaryOperator divideZero = (left, right) -> left / right;
try {
    divideZero.applyAsInt(1, 0);
} catch (ArithmeticException e) {
    System.out.println("除以 0 抛出: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 除以 0 抛出: ArithmeticException: / by zero
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.IntBinaryOperator#applyAsInt}}

## 参见

- [`IntBinaryOperator`](../index.md) —— 这个接口的全部成员
- [`IntUnaryOperator`](../../IntUnaryOperator/index.md) —— `int` 到 `int` 的一元运算接口
- [`BinaryOperator`](../../BinaryOperator/index.md) —— 泛型版本 `BinaryOperator<T>`
- {{Jref java.util.function.IntBinaryOperator#applyAsInt}} —— 本接口的函数式方法
