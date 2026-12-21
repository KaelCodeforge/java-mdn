---
title: cosh()
compat: java.lang.Math#cosh
---

# cosh()

```java
public static double cosh(double value)
```

## 描述

返回参数的双曲余弦值。x 的双曲余弦定义为 `(e^x + e^-x) / 2`，其中 e 是 {{Jref java.lang.Math#E}}。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求双曲余弦的数。</dd>
</dl>

## 返回值

返回 `double` 类型的双曲余弦值。特殊情况：参数为 NaN 时返回 NaN；参数为正负无穷大时都返回正无穷大；参数为零时返回 `1.0`。计算误差在精确结果的 2.5 ulp 以内。

## 示例

**基本取值与定义式**

<!-- doctest java/lang/Math/MathJob015.java#cosh-basic -->
```java
{
    System.out.println("cosh(0) -> " + Math.cosh(0.0));
// => cosh(0) -> 1.0
    System.out.println("cosh(1) 约等于 1.543081 -> " + fmt(Math.cosh(1.0)));
// => cosh(1) 约等于 1.543081 -> 1.543081
    System.out.println("cosh(-1) == cosh(1) -> " + (Math.cosh(-1.0) == Math.cosh(1.0)));
// => cosh(-1) == cosh(1) -> true
    System.out.println("cosh(1) 与 (e + e^-1)/2 一致 -> "
            + (Math.abs(Math.cosh(1.0) - (Math.E + 1 / Math.E) / 2) < 1e-15));
// => cosh(1) 与 (e + e^-1)/2 一致 -> true
}
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/Math/MathJob015.java#cosh-special -->
```java
{
    System.out.println("cosh(NaN) -> " + Math.cosh(Double.NaN));
// => cosh(NaN) -> NaN
    System.out.println("cosh(+Infinity) -> " + Math.cosh(Double.POSITIVE_INFINITY));
// => cosh(+Infinity) -> Infinity
    System.out.println("cosh(-Infinity) -> " + Math.cosh(Double.NEGATIVE_INFINITY));
// => cosh(-Infinity) -> Infinity
    System.out.println("cosh(-0.0) -> " + Math.cosh(-0.0));
// => cosh(-0.0) -> 1.0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#cosh}}

## 参见

- {{Jref java.lang.Math#sinh}} —— 双曲正弦
- {{Jref java.lang.Math#tanh}} —— 双曲正切
- {{Jref java.lang.Math#exp}} —— 指数函数
- [`Math`](../index.md) —— 这个类型的全部成员
