---
title: cbrt()
compat: java.lang.Math#cbrt
---

# cbrt()

```java
public static double cbrt(double value)
```

## 描述

返回参数的立方根。对正有限值 x 有 `cbrt(-x) == -cbrt(x)`，也就是说负数的立方根等于其绝对值立方根的相反数。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求立方根的值。</dd>
</dl>

## 返回值

返回 `double` 类型的立方根。特殊情况：参数为 NaN 时返回 NaN；参数为无穷大时返回同符号的无穷大；参数为零时返回同符号的零。计算误差在精确结果的 1 ulp 以内。

## 示例

**正数、负数与零**

<!-- doctest java/lang/Math/MathJob015.java#cbrt-basic -->
```java
{
    System.out.println("cbrt(8) -> " + Math.cbrt(8.0));
// => cbrt(8) -> 2.0
    System.out.println("cbrt(-8) -> " + Math.cbrt(-8.0));
// => cbrt(-8) -> -2.0
    System.out.println("cbrt(0) -> " + Math.cbrt(0.0));
// => cbrt(0) -> 0.0
    System.out.println("cbrt(2.0) 立方的回代接近 2 -> " + (Math.abs(Math.cbrt(2.0) * Math.abs(Math.cbrt(2.0)) * Math.cbrt(2.0) - 2.0) < 1e-12));
// => cbrt(2.0) 立方的回代接近 2 -> true
    System.out.println("cbrt(27) -> " + fmt(Math.cbrt(27.0)));
// => cbrt(27) -> 3.000000
}
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/Math/MathJob015.java#cbrt-special -->
```java
{
    System.out.println("cbrt(-0.0) 的倒数 -> " + (1.0 / Math.cbrt(-0.0)));
// => cbrt(-0.0) 的倒数 -> -Infinity
    System.out.println("cbrt(+Infinity) -> " + Math.cbrt(Double.POSITIVE_INFINITY));
// => cbrt(+Infinity) -> Infinity
    System.out.println("cbrt(-Infinity) -> " + Math.cbrt(Double.NEGATIVE_INFINITY));
// => cbrt(-Infinity) -> -Infinity
    System.out.println("cbrt(NaN) -> " + Math.cbrt(Double.NaN));
// => cbrt(NaN) -> NaN
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#cbrt}}

## 参见

- {{Jref java.lang.Math#sqrt}} —— 平方根
- {{Jref java.lang.Math#pow}} —— 任意次幂
- [`Math`](../index.md) —— 这个类型的全部成员
