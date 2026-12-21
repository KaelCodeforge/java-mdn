---
title: expm1()
compat: java.lang.Math#expm1
---

# expm1()

```java
public static double expm1(double exponent)
```

## 描述

返回 e^x - 1。当 x 接近 0 时，`expm1(x) + 1` 比 `exp(x)` 更接近 e^x 的真实结果，因此小参数下需要 `e^x - 1` 时应优先用这个方法，避免 `exp(x)` 减 1 时的精度损失。

计算误差在精确结果的 1 ulp 以内，结果半单调。

## 参数

<dl class="api-list">
<dt><code>exponent</code></dt>
<dd>计算 e^exponent - 1 时 e 的指数。</dd>
</dl>

## 返回值

返回 `double` 类型的 e^exponent - 1。特殊情况：

- 参数为 NaN 时返回 NaN。
- 参数为正无穷大时返回正无穷大；参数为负无穷大时返回 `-1.0`。
- 参数为零时返回同符号的零。
- 对任意有限输入，结果都大于或等于 `-1.0`；精确结果一旦距极限值 -1 不足 0.5 ulp，就应返回 `-1.0`。

## 示例

**小参数下比 exp(x) - 1 更精确**

<!-- doctest java/lang/Math/MathJob015.java#expm1-basic -->
```java
{
    System.out.println("expm1(0) -> " + Math.expm1(0.0));
// => expm1(0) -> 0.0
    System.out.println("expm1(1) 约等于 1.718282 -> " + fmt(Math.expm1(1.0)));
// => expm1(1) 约等于 1.718282 -> 1.718282
    System.out.println("expm1(1) 与 exp(1)-1 一致 -> "
            + (Math.abs(Math.expm1(1.0) - (Math.exp(1.0) - 1.0)) < 1e-15));
// => expm1(1) 与 exp(1)-1 一致 -> true
    System.out.println("expm1(1e-10) -> "
            + String.format(Locale.ROOT, "%.15e", Math.expm1(1e-10)));
// => expm1(1e-10) -> 1.000000000050000e-10
    System.out.println("exp(1e-10)-1 的精度损失 -> "
            + String.format(Locale.ROOT, "%.15e", Math.exp(1e-10) - 1));
// => exp(1e-10)-1 的精度损失 -> 1.000000082740371e-10
    System.out.println("相对误差更小 -> "
            + (Math.abs(Math.expm1(1e-10) - 1e-10) < Math.abs((Math.exp(1e-10) - 1) - 1e-10)));
// => 相对误差更小 -> true
}
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/Math/MathJob015.java#expm1-special -->
```java
{
    System.out.println("expm1(-0.0) 的倒数 -> " + (1.0 / Math.expm1(-0.0)));
// => expm1(-0.0) 的倒数 -> -Infinity
    System.out.println("expm1(-Infinity) -> " + Math.expm1(Double.NEGATIVE_INFINITY));
// => expm1(-Infinity) -> -1.0
    System.out.println("expm1(+Infinity) -> " + Math.expm1(Double.POSITIVE_INFINITY));
// => expm1(+Infinity) -> Infinity
    System.out.println("expm1(NaN) -> " + Math.expm1(Double.NaN));
// => expm1(NaN) -> NaN
    System.out.println("expm1(-1000) 不小于 -1 -> " + (Math.expm1(-1000) >= -1.0));
// => expm1(-1000) 不小于 -1 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#expm1}}

## 参见

- {{Jref java.lang.Math#exp}} —— e 的幂
- {{Jref java.lang.Math#log1p}} —— 高精度的 ln(1 + x)
- [`Math`](../index.md) —— 这个类型的全部成员
