---
title: applyAsLong()
compat: java.util.function.LongBinaryOperator#applyAsLong
---

# applyAsLong()

```java
public abstract long applyAsLong(long left, long right)
```

## 描述

对两个 `long` 操作数应用这个运算，返回一个 `long` 结果。

`applyAsLong` 是 `LongBinaryOperator` 唯一的抽象方法（函数式方法），写 lambda 如 `(left, right) -> left + right` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>left</code></dt>
<dd>第一个操作数（左操作数）。</dd>
<dt><code>right</code></dt>
<dd>第二个操作数（右操作数）。传入顺序与参数顺序一致，对减法、除法这类不满足交换律的运算会直接影响结果。</dd>
</dl>

## 返回值

返回两个操作数运算后的 `long` 结果，完全由实现决定。`long` 算术溢出时静默回绕，接口不做检查；整数除法或取余的除数为 0 时抛出 `ArithmeticException`（由运算本身抛出，不是接口规定的额外检查）。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/LongBinaryOperator/LongBinaryOperatorBasics.java#apply-as-long-basic -->
```java
LongBinaryOperator subtract = (a, b) -> a - b;
System.out.println("subtract(10, 3): " + subtract.applyAsLong(10, 3));
// => subtract(10, 3): 7
System.out.println("subtract(3, 10): " + subtract.applyAsLong(3, 10));
// => subtract(3, 10): -7
LongBinaryOperator product = (a, b) -> a * b;
System.out.println("product(2000000, 3000000): " + product.applyAsLong(2000000L, 3000000L));
// => product(2000000, 3000000): 6000000000000
```
<!-- /doctest -->

**操作数顺序**

<!-- doctest java/util/function/LongBinaryOperator/LongBinaryOperatorBasics.java#apply-as-long-order -->
```java
LongBinaryOperator divide = (left, right) -> left / right;
System.out.println("divide(100, 4): " + divide.applyAsLong(100L, 4L));
// => divide(100, 4): 25
System.out.println("divide(4, 100): " + divide.applyAsLong(4L, 100L));
// => divide(4, 100): 0
```
<!-- /doctest -->

`divide` 的 lambda 写的是 `left / right`，所以 `(100, 4)` 得 `25`，`(4, 100)` 得 `0`。

## 版本兼容性

{{Compat java.util.function.LongBinaryOperator#applyAsLong}}

## 参见

- [`LongBinaryOperator`](../index.md) —— 这个接口的全部成员
- [`LongUnaryOperator`](../../LongUnaryOperator/index.md) —— `long` 到 `long` 的一元运算接口
- [`BinaryOperator`](../../BinaryOperator/index.md) —— 泛型版本 `BinaryOperator<T>`
