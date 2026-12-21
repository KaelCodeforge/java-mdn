---
title: abs()
compat: java.lang.Math#abs
---

# abs()

```java
public static double abs(double value)
public static float abs(float value)
public static int abs(int value)
public static long abs(long value)
```

## 描述

返回参数的绝对值：参数非负时原样返回，参数为负时返回其相反数。有 `double`、`float`、`int`、`long` 四个重载。浮点重载等价于把符号位清零。整数重载在参数等于 `Integer.MIN_VALUE` 或 `Long.MIN_VALUE` 时取负会溢出；需要在这时抛异常的话用 {{Jref java.lang.Math#negateExact-int}} / `negateExact(long)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求绝对值的参数。</dd>
</dl>

## 返回值

返回同类型的绝对值，重载分别返回 `double`、`float`、`int`、`long`。

- 浮点重载：参数是正零或负零时结果为正零；参数是无穷大时结果为正无穷大；参数是 NaN 时结果为 NaN。
- 整数重载的边界：如果参数等于 `Integer.MIN_VALUE` 或 `Long.MIN_VALUE`，取负会发生溢出，结果仍是同一个负数（`Math.abs(Integer.MIN_VALUE) == Integer.MIN_VALUE`）。

## 示例

**各重载的基本用法**

<!-- doctest java/lang/Math/MathJob015.java#abs-basic -->
```java
{
    System.out.println("abs(int -5) -> " + Math.abs(-5));
// => abs(int -5) -> 5
    System.out.println("abs(int 5) -> " + Math.abs(5));
// => abs(int 5) -> 5
    System.out.println("abs(long -100L) -> " + Math.abs(-100L));
// => abs(long -100L) -> 100
    System.out.println("abs(double -3.5) -> " + Math.abs(-3.5));
// => abs(double -3.5) -> 3.5
    System.out.println("abs(float -1.25f) -> " + Math.abs(-1.25f));
// => abs(float -1.25f) -> 1.25
}
```
<!-- /doctest -->

**特殊值与整数最小值溢出**

<!-- doctest java/lang/Math/MathJob015.java#abs-special -->
```java
{
    System.out.println("abs(-0.0) 的倒数 -> " + (1.0 / Math.abs(-0.0)));
// => abs(-0.0) 的倒数 -> Infinity
    System.out.println("abs(float -0.0f) 的倒数 -> " + (1.0f / Math.abs(-0.0f)));
// => abs(float -0.0f) 的倒数 -> Infinity
    System.out.println("abs(-Infinity) -> " + Math.abs(Double.NEGATIVE_INFINITY));
// => abs(-Infinity) -> Infinity
    System.out.println("abs(NaN) -> " + Math.abs(Double.NaN));
// => abs(NaN) -> NaN
    System.out.println("abs(Integer.MIN_VALUE) 溢出后仍是负数 -> "
            + (Math.abs(Integer.MIN_VALUE) == Integer.MIN_VALUE));
// => abs(Integer.MIN_VALUE) 溢出后仍是负数 -> true
    System.out.println("abs(Long.MIN_VALUE) 溢出后仍是负数 -> "
            + (Math.abs(Long.MIN_VALUE) == Long.MIN_VALUE));
// => abs(Long.MIN_VALUE) 溢出后仍是负数 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#abs-double, java.lang.Math#abs-float, java.lang.Math#abs-int, java.lang.Math#abs-long}}

## 参见

- {{Jref java.lang.Math#max-double-double}} —— 取较大值
- {{Jref java.lang.Math#min-double-double}} —— 取较小值
- {{Jref java.lang.Math#signum-double}} —— 符号函数
- {{Jref java.lang.Math#negateExact-int}} —— 溢出时抛异常的取负
- [`Math`](../index.md) —— 这个类型的全部成员
