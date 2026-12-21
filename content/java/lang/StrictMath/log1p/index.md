---
title: log1p()
compat: java.lang.StrictMath#log1p
---

# log1p()

```java
public static double log1p(double value)
```

## 描述

`StrictMath` 的 **`log1p(double)`** 返回 `1 + value` 的自然对数，即 ln(1 + x)。

它按 `fdlibm` 算法计算，结果跨平台逐位一致，计算结果在精确结果的 1 ulp 以内，并且半单调。当 `value` 很小（接近 0）时，直接写 `log(1.0 + x)` 会因为 `1.0 + x` 的舍入而丢失精度，甚至把 `x` 整个吃掉变成 `log(1.0) == 0.0`；`log1p` 专门避免了这一步，结果更接近真实的 ln(1 + x)。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算 ln(1 + x) 的 <code>x</code>，类型为 <code>double</code>。</dd>
</dl>

## 返回值

返回 `value + 1` 的自然对数，类型是 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或小于 `-1` | `NaN` |
| `Double.POSITIVE_INFINITY` | `Double.POSITIVE_INFINITY` |
| `-1.0` | `Double.NEGATIVE_INFINITY` |
| `+0.0` 或 `-0.0` | 与参数同符号的零 |
| `Math.E - 1.0` | 接近 `1.0` |

## 示例

**基本用法与小参数的精度优势**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#log1p-basic -->
```java
System.out.println("StrictMath.log1p(0.0) -> " + StrictMath.log1p(0.0));
// => StrictMath.log1p(0.0) -> 0.0
System.out.println("StrictMath.log1p(Math.E - 1.0) -> " + StrictMath.log1p(Math.E - 1.0));
// => StrictMath.log1p(Math.E - 1.0) -> 1.0
double tiny = 1e-16;
System.out.println("x = 1e-16：StrictMath.log(1.0 + x) -> " + StrictMath.log(1.0 + tiny));
// => x = 1e-16：StrictMath.log(1.0 + x) -> 0.0
System.out.println("x = 1e-16：StrictMath.log1p(x)     -> " + StrictMath.log1p(tiny));
// => x = 1e-16：StrictMath.log1p(x)     -> 1.0E-16
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#log1p-special -->
```java
System.out.println("StrictMath.log1p(-1.0) -> " + StrictMath.log1p(-1.0));
// => StrictMath.log1p(-1.0) -> -Infinity
System.out.println("StrictMath.log1p(-2.0) -> " + StrictMath.log1p(-2.0));
// => StrictMath.log1p(-2.0) -> NaN
System.out.println("StrictMath.log1p(-0.0) -> " + StrictMath.log1p(-0.0));
// => StrictMath.log1p(-0.0) -> -0.0
System.out.println("StrictMath.log1p(Double.POSITIVE_INFINITY) -> " + StrictMath.log1p(Double.POSITIVE_INFINITY));
// => StrictMath.log1p(Double.POSITIVE_INFINITY) -> Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#log1p}}

## 参见

- {{Jref java.lang.StrictMath#log}} —— 自然对数
- {{Jref java.lang.StrictMath#log10}} —— 常用对数（以 10 为底）
- {{Jref java.lang.StrictMath#expm1}} —— 计算 e^x - 1，同样针对小参数
- [`StrictMath`](../index.md) —— 这个类型的全部成员
