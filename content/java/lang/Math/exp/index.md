---
title: exp()
compat: java.lang.Math#exp
---

# exp()

```java
public static double exp(double exponent)
```

## 描述

返回自然对数的底数 e 的 `double` 值次幂。官方定义：返回欧拉数 <i>e</i> 的 `exponent` 次幂，是 {{Jref java.lang.Math#log}} 的反函数。

特殊情况：

- 参数为 NaN 时，结果为 NaN；
- 参数为正无穷大时，结果为正无穷大；
- 参数为负无穷大时，结果为正零。

计算结果必须在精确结果的 1 ulp 以内，结果必须半单调（semi-monotonic）。

## 参数

<dl class="api-list">
<dt><code>exponent</code></dt>
<dd>e 的指数。</dd>
</dl>

## 返回值

返回 `double` 类型的 e^exponent。特殊情况：参数为 NaN 时返回 NaN；参数为正无穷大时返回正无穷大；参数为负无穷大时返回正零；结果超出 `double` 范围时溢出为正无穷大。计算误差在精确结果的 1 ulp 以内，结果半单调。

## 示例

**基本取值**

<!-- doctest java/lang/Math/MathJob015.java#exp-basic -->
```java
{
    System.out.println("exp(0) -> " + Math.exp(0.0));
// => exp(0) -> 1.0
    System.out.println("exp(1) 约等于 E -> " + fmt(Math.exp(1.0)));
// => exp(1) 约等于 E -> 2.718282
    System.out.println("exp(-1) 约等于 0.367879 -> " + fmt(Math.exp(-1.0)));
// => exp(-1) 约等于 0.367879 -> 0.367879
    System.out.println("exp(2) 约等于 7.389056 -> " + fmt(Math.exp(2.0)));
// => exp(2) 约等于 7.389056 -> 7.389056
    System.out.println("exp(1) == Math.E -> " + (Math.exp(1.0) == Math.E));
// => exp(1) == Math.E -> true
}
```
<!-- /doctest -->

**无穷大、NaN 与溢出**

<!-- doctest java/lang/Math/MathJob015.java#exp-special -->
```java
{
    System.out.println("exp(-Infinity) -> " + Math.exp(Double.NEGATIVE_INFINITY));
// => exp(-Infinity) -> 0.0
    System.out.println("exp(+Infinity) -> " + Math.exp(Double.POSITIVE_INFINITY));
// => exp(+Infinity) -> Infinity
    System.out.println("exp(NaN) -> " + Math.exp(Double.NaN));
// => exp(NaN) -> NaN
    System.out.println("exp(1000) 溢出为无穷 -> " + Math.exp(1000));
// => exp(1000) 溢出为无穷 -> Infinity
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#exp}}

## 参见

- {{Jref java.lang.Math#log}} —— 自然对数
- {{Jref java.lang.Math#expm1}} —— 高精度的 e^x - 1
- {{Jref java.lang.Math#E}} —— 自然对数的底数
- [`Math`](../index.md) —— 这个类型的全部成员
