---
title: applyAsDouble()
compat: java.util.function.IntToDoubleFunction#applyAsDouble
---

# applyAsDouble()

```java
public abstract double applyAsDouble(int value)
```

## 描述

对给定的 `int` 参数应用这个函数，返回 `double` 结果。

`applyAsDouble` 是 `IntToDoubleFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `v -> v / 2.0` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的 <code>int</code> 参数，可以是任意 <code>int</code> 值（正数、负数或零）。</dd>
</dl>

## 返回值

返回函数计算出的 `double` 结果，可以是有限数、`NaN`、正负无穷或 `-0.0`，具体由实现决定。`int` 到 `double` 的拓宽转换是精确的：`Integer.MIN_VALUE` 和 `Integer.MAX_VALUE` 都能无损表示。接口不限制输入范围，实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/IntToDoubleFunction/IntToDoubleFunctionBasics.java#apply-as-double-basic -->
```java
IntToDoubleFunction celsiusToF = c -> c * 9.0 / 5 + 32;
System.out.println("0C -> " + celsiusToF.applyAsDouble(0));
// => 0C -> 32.0
System.out.println("100C -> " + celsiusToF.applyAsDouble(100));
// => 100C -> 212.0
System.out.println("-40C -> " + celsiusToF.applyAsDouble(-40));
// => -40C -> -40.0
IntToDoubleFunction sqrt = Math::sqrt;
System.out.println("sqrt.applyAsDouble(9): " + sqrt.applyAsDouble(9));
// => sqrt.applyAsDouble(9): 3.0
System.out.println("sqrt.applyAsDouble(16): " + sqrt.applyAsDouble(16));
// => sqrt.applyAsDouble(16): 4.0
```
<!-- /doctest -->

**浮点除法与整数除法的差别**

<!-- doctest java/util/function/IntToDoubleFunction/IntToDoubleFunctionBasics.java#apply-as-double-division -->
```java
IntToDoubleFunction reciprocal = v -> 1.0 / v;
System.out.println("reciprocal.applyAsDouble(0): " + reciprocal.applyAsDouble(0));
// => reciprocal.applyAsDouble(0): Infinity
System.out.println("reciprocal.applyAsDouble(-4): " + reciprocal.applyAsDouble(-4));
// => reciprocal.applyAsDouble(-4): -0.25
```
<!-- /doctest -->

实现里用整数除法 `v / 2` 时，结果先截断成 `int` 再拓宽成 `double`；需要小数部分就写 `v / 2.0`。除以 0 时浮点运算得到 `Infinity` 或 `NaN`，不会像整数除法那样抛 `ArithmeticException`。

## 版本兼容性

{{Compat java.util.function.IntToDoubleFunction#applyAsDouble}}

## 参见

- [`IntToDoubleFunction`](../index.md) —— 这个接口的全部成员
- [`IntToLongFunction`](../../IntToLongFunction/index.md) —— `int` 到 `long` 的同族接口
- [`ToDoubleFunction`](../../ToDoubleFunction/index.md) —— 泛型入参 `T` 到 `double` 的接口
