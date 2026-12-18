---
title: applyAsInt()
compat: java.util.function.IntUnaryOperator#applyAsInt
---

# applyAsInt()

```java
public abstract int applyAsInt(int operand)
```

## 描述

对给定的 `int` 操作数执行运算，返回另一个 `int` 结果。

`applyAsInt` 是 `IntUnaryOperator` 唯一的抽象方法（函数式方法），写 lambda 如 `x -> x * 2` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>operand</code></dt>
<dd>传给这次运算的 <code>int</code> 操作数。</dd>
</dl>

## 返回值

返回对 `operand` 运算后的 `int` 结果。具体怎么算由实现决定，接口本身不限制输入范围，也不规定必须抛出的异常；实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/IntUnaryOperator/IntUnaryOperatorBasics.java#apply-as-int-basic -->
```java
IntUnaryOperator squareBasic = x -> x * x;
System.out.println("applyAsInt(4): " + squareBasic.applyAsInt(4));
// => applyAsInt(4): 16
IntUnaryOperator increment = x -> x + 1;
System.out.println("applyAsInt(-1): " + increment.applyAsInt(-1));
// => applyAsInt(-1): 0
IntUnaryOperator abs = x -> x < 0 ? -x : x;
System.out.println("applyAsInt(-7): " + abs.applyAsInt(-7));
// => applyAsInt(-7): 7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.IntUnaryOperator#applyAsInt}}

## 参见

- {{Jref java.util.function.IntUnaryOperator#andThen}} —— 先算自己，再把结果交给下一个运算符
- {{Jref java.util.function.IntUnaryOperator#compose}} —— 先算传入的运算符，再把结果交给自己
- {{Jref java.util.function.IntUnaryOperator#identity}} —— 原样返回输入的恒等运算符
- [`IntUnaryOperator`](../index.md) —— 这个接口的全部成员
