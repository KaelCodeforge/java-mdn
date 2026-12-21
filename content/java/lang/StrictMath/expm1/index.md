---
title: expm1()
compat: java.lang.StrictMath#expm1
---

# expm1()

```java
public static double expm1(double exponent)
```

## 描述

`StrictMath.expm1` 返回 e<sup>exponent</sup> − 1。注意，当 `exponent` 接近 0 时，`expm1(exponent) + 1` 的精确和比 `exp(exponent)` 的结果更接近 e<sup>exponent</sup> 的真实结果。

原因在于浮点数的抵消：`exponent` 很小时 `exp(exponent)` 非常接近 1，二者相减会丢掉有效数字，而 `expm1` 内部避免了这个相减。

## 参数

<dl class="api-list">
<dt><code>exponent</code></dt>
<dd>在计算 e<sup>exponent</sup> − 1 时 e 的幂指数。</dd>
</dl>

## 返回值

返回 `double`，即 e<sup>exponent</sup> − 1。特殊情况：

| `exponent` | 结果 |
|---|---|
| `NaN` | `NaN` |
| 正无穷 | 正无穷 |
| 负无穷 | `-1.0` |
| 零 | 与参数同号的零 |

## 示例

**基本用法与小参数下的精度差异**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#expm1-basic -->
```java
System.out.println("expm1(0.0)  -> " + StrictMath.expm1(0.0));
// => expm1(0.0)  -> 0.0
System.out.println("expm1(1.0)  -> " + StrictMath.expm1(1.0));
// => expm1(1.0)  -> 1.718281828459045
System.out.println("expm1(-1.0) -> " + StrictMath.expm1(-1.0));
// => expm1(-1.0) -> -0.6321205588285577
System.out.println("expm1(1e-10) -> " + StrictMath.expm1(1e-10));
// => expm1(1e-10) -> 1.00000000005E-10
System.out.println("exp(1e-10) - 1.0 -> " + (StrictMath.exp(1e-10) - 1.0));
// => exp(1e-10) - 1.0 -> 1.000000082740371E-10
```
<!-- /doctest -->

最后两行对比：`exponent = 1e-10` 时，`expm1` 给出的 `1.00000000005E-10` 接近精确值，而 `exp(exponent) - 1.0` 只有约 `1.000000082740371E-10`，有效位明显丢失。

## 版本兼容性

{{Compat java.lang.StrictMath#expm1}}

## 参见

- {{Jref java.lang.StrictMath#exp}} —— e 的幂
- {{Jref java.lang.StrictMath#log1p}} —— ln(1 + x)，同样为小参数优化
- [`StrictMath`](../index.md) —— 这个类型的全部成员
