---
title: applyAsDouble()
compat: java.util.function.LongToDoubleFunction#applyAsDouble
---

# applyAsDouble()

```java
public abstract double applyAsDouble(long value)
```

## 描述

对给定的 `long` 参数应用这个函数，返回 `double` 结果。

`applyAsDouble` 是 `LongToDoubleFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `v -> v / 2.0` 就是在实现这个方法。

`long` 到 `double` 的拓宽转换不会抛异常，但只有 53 位尾数：绝对值超过 2 的 53 次方后相邻的 `long` 可能得到同一个 `double`，需要精确整数运算时不要经由 `double`。接口不限制输入范围，实现里抛出的异常会原样传给调用方。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的 <code>long</code> 参数，可以是任意 <code>long</code> 值（正数、负数或零）。</dd>
</dl>

## 返回值

返回函数计算出的 `double` 结果，可以是有限数、`NaN`、正负无穷或 `-0.0`，具体由实现决定。

## 示例

<!-- doctest java/util/function/LongToDoubleFunction/LongToDoubleFunctionBasics.java#apply-as-double-basic -->
```java
LongToDoubleFunction kilosToTons = v -> v / 1000.0;
System.out.println("1500kg -> " + kilosToTons.applyAsDouble(1500L) + "t");
// => 1500kg -> 1.5t
System.out.println("-250kg -> " + kilosToTons.applyAsDouble(-250L) + "t");
// => -250kg -> -0.25t
LongToDoubleFunction sqrt = Math::sqrt;
System.out.println("sqrt.applyAsDouble(16L): " + sqrt.applyAsDouble(16L));
// => sqrt.applyAsDouble(16L): 4.0
```
<!-- /doctest -->

**精度损失**

<!-- doctest java/util/function/LongToDoubleFunction/LongToDoubleFunctionBasics.java#apply-as-double-precision -->
```java
LongToDoubleFunction identity = v -> (double) v;
System.out.println("9007199254740992L -> " + identity.applyAsDouble(9007199254740992L));
// => 9007199254740992L -> 9.007199254740992E15
System.out.println("9007199254740993L -> " + identity.applyAsDouble(9007199254740993L));
// => 9007199254740993L -> 9.007199254740992E15
System.out.println("两者转成 double 后相等: "
        + (identity.applyAsDouble(9007199254740992L) == identity.applyAsDouble(9007199254740993L)));
// => 两者转成 double 后相等: true
System.out.println("再转回 long: " + (long) identity.applyAsDouble(9007199254740993L));
// => 再转回 long: 9007199254740992
System.out.println("Long.MAX_VALUE -> " + identity.applyAsDouble(Long.MAX_VALUE));
// => Long.MAX_VALUE -> 9.223372036854776E18
System.out.println("Long.MIN_VALUE -> " + identity.applyAsDouble(Long.MIN_VALUE));
// => Long.MIN_VALUE -> -9.223372036854776E18
System.out.println("Long.MAX_VALUE 转 double 再转回 long: "
        + (long) identity.applyAsDouble(Long.MAX_VALUE));
// => Long.MAX_VALUE 转 double 再转回 long: 9223372036854775807
```
<!-- /doctest -->

`9007199254740992L` 与 `9007199254740993L` 只差一，却落在同一个 `double` 值上；转回 `long` 时已经找不到原来的 `9007199254740993L`。

**特殊浮点值**

<!-- doctest java/util/function/LongToDoubleFunction/LongToDoubleFunctionBasics.java#apply-as-double-special -->
```java
LongToDoubleFunction reciprocal = v -> 1.0 / v;
System.out.println("reciprocal.applyAsDouble(0L): " + reciprocal.applyAsDouble(0L));
// => reciprocal.applyAsDouble(0L): Infinity
System.out.println("reciprocal.applyAsDouble(-4L): " + reciprocal.applyAsDouble(-4L));
// => reciprocal.applyAsDouble(-4L): -0.25
LongToDoubleFunction nan = v -> v == 0L ? Double.NaN : v * 0.5;
System.out.println("nan.applyAsDouble(0L): " + nan.applyAsDouble(0L));
// => nan.applyAsDouble(0L): NaN
System.out.println("nan.applyAsDouble(10L): " + nan.applyAsDouble(10L));
// => nan.applyAsDouble(10L): 5.0
```
<!-- /doctest -->

`double` 除以零不会像整数除法那样抛 `ArithmeticException`，而是按 IEEE 754 规则得到 `Infinity`、`-Infinity` 或 `NaN`。

## 版本兼容性

{{Compat java.util.function.LongToDoubleFunction#applyAsDouble}}

## 参见

- [`LongToDoubleFunction`](../index.md) —— 这个接口的全部成员
- [`LongToIntFunction`](../../LongToIntFunction/index.md) —— `long` 到 `int` 的同族接口
- [`ToDoubleFunction`](../../ToDoubleFunction/index.md) —— 泛型入参 `T` 到 `double` 的接口
