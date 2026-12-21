---
title: applyAsLong()
compat: java.util.function.LongUnaryOperator#applyAsLong
---

# applyAsLong()

```java
public abstract long applyAsLong(long operand)
```

## 描述

对给定的 `long` 操作数执行运算，返回另一个 `long` 结果。

`applyAsLong` 是 `LongUnaryOperator` 唯一的抽象方法（函数式方法），写 lambda 如 `x -> x * 2` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>operand</code></dt>
<dd>传给这次运算的 <code>long</code> 操作数。</dd>
</dl>

## 返回值

返回对 `operand` 运算后的 `long` 结果。具体怎么算由实现决定，接口本身不限制输入范围，也不规定必须抛出的异常；实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/LongUnaryOperator/LongUnaryOperatorBasics.java#apply-as-long-basic -->
```java
LongUnaryOperator square = x -> x * x;
System.out.println("applyAsLong(3000000000L): " + square.applyAsLong(3000000000L));
// => applyAsLong(3000000000L): 9000000000000000000
LongUnaryOperator increment = x -> x + 1;
System.out.println("applyAsLong(3000000000L): " + increment.applyAsLong(3000000000L));
// => applyAsLong(3000000000L): 3000000001
LongUnaryOperator abs = x -> x < 0 ? -x : x;
System.out.println("applyAsLong(-5000000000L): " + abs.applyAsLong(-5000000000L));
// => applyAsLong(-5000000000L): 5000000000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.LongUnaryOperator#applyAsLong}}

## 参见

- {{Jref java.util.function.LongUnaryOperator#andThen}} —— 先算自己，再把结果交给下一个运算符
- {{Jref java.util.function.LongUnaryOperator#compose}} —— 先算传入的运算符，再把结果交给自己
- {{Jref java.util.function.LongUnaryOperator#identity}} —— 原样返回输入的恒等运算符
- [`LongUnaryOperator`](../index.md) —— 这个接口的全部成员
