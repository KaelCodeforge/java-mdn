---
title: log10()
compat: java.lang.StrictMath#log10
---

# log10()

```java
public static double log10(double value)
```

## 描述

`StrictMath` 的 **`log10(double)`** 返回 `double` 值的常用对数（以 10 为底）。

它按 `fdlibm` 算法计算，结果跨平台逐位一致，计算结果在精确结果的 1 ulp 以内，并且半单调；与 `Math.log10` 的语义相同。相比用 `log(value) / log(10.0)` 换算，它直接按 10 为底计算，并且保证当 `value` 恰好等于 10 的整数次幂 `10^n` 时，结果就是精确的整数 `n`。科学计数法、数量级换算、分贝计算里常用。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取以 10 为底对数的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回 `value` 的以 10 为底对数，类型是 `double`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或小于 `0` | `NaN` |
| `Double.POSITIVE_INFINITY` | `Double.POSITIVE_INFINITY` |
| `+0.0` 或 `-0.0` | `Double.NEGATIVE_INFINITY` |
| `10` 的整数次幂 `10^n` | 精确的 `n`，如 `log10(1000.0)` 为 `3.0` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#log10-basic -->
```java
System.out.println("StrictMath.log10(1000.0) -> " + StrictMath.log10(1000.0));
// => StrictMath.log10(1000.0) -> 3.0
System.out.println("StrictMath.log10(0.01)   -> " + StrictMath.log10(0.01));
// => StrictMath.log10(0.01)   -> -2.0
System.out.println("StrictMath.log10(1.0)    -> " + StrictMath.log10(1.0));
// => StrictMath.log10(1.0)    -> 0.0
System.out.println("StrictMath.log10(2.0)    -> " + StrictMath.log10(2.0));
// => StrictMath.log10(2.0)    -> 0.3010299956639812
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#log10-special -->
```java
System.out.println("StrictMath.log10(0.0)  -> " + StrictMath.log10(0.0));
// => StrictMath.log10(0.0)  -> -Infinity
System.out.println("StrictMath.log10(-0.0) -> " + StrictMath.log10(-0.0));
// => StrictMath.log10(-0.0) -> -Infinity
System.out.println("StrictMath.log10(-1.0) -> " + StrictMath.log10(-1.0));
// => StrictMath.log10(-1.0) -> NaN
System.out.println("StrictMath.log10(Double.NaN) -> " + StrictMath.log10(Double.NaN));
// => StrictMath.log10(Double.NaN) -> NaN
System.out.println("StrictMath.log10(Double.POSITIVE_INFINITY) -> " + StrictMath.log10(Double.POSITIVE_INFINITY));
// => StrictMath.log10(Double.POSITIVE_INFINITY) -> Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#log10}}

## 参见

- {{Jref java.lang.StrictMath#log}} —— 自然对数（以 e 为底）
- {{Jref java.lang.StrictMath#log1p}} —— 计算 ln(1 + x)，小参数时更精确
- {{Jref java.lang.StrictMath#pow}} —— 幂运算，10 的幂可用 `pow(10, n)`
- [`StrictMath`](../index.md) —— 这个类型的全部成员
