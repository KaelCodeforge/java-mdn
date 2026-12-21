---
title: log1p()
compat: java.lang.Math#log1p
---

# log1p()

```java
public static double log1p(double value)
```

## 描述

`Math` 的 **`log1p`** 返回 `ln(1 + value)`，即参数加 1 后的自然对数。它的意义在于小参数时的精度：当 `x` 很小时，直接算 `log(1.0 + x)` 会因为 `1.0 + x` 在浮点表示里丢掉 `x` 的低位而损失精度，`log1p(x)` 则是专门为此设计的。

典型用法是计算 `ln(1 + r)`，例如连续复利、微小变化率的对数，`r` 通常只有 `1e-16` 到 `1e-3` 量级。此时 `log1p` 与 `log(1.0 + x)` 的结果可能截然不同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要加 1 后取自然对数的值 <code>x</code>；有效实数范围是 <code>x &gt;= -1</code>，小于 <code>-1</code> 时结果按特殊值规则为 <code>NaN</code>。</dd>
</dl>

## 返回值

返回 `ln(x + 1)`，类型是 `double`。计算结果必须在精确结果的 1 ulp 以内，并且半单调。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` 或小于 `-1` | `NaN` |
| `Double.POSITIVE_INFINITY` | `Double.POSITIVE_INFINITY` |
| `-1.0` | `Double.NEGATIVE_INFINITY` |
| `+0.0` 或 `-0.0` | 与参数同号的零（`-0.0` 返回 `-0.0`） |

## 示例

**小参数时的精度优势**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#log1p-basic -->
```java
System.out.println("Math.log1p(0.0) -> " + Math.log1p(0.0));
// => Math.log1p(0.0) -> 0.0
System.out.println("Math.log1p(Math.E - 1.0) -> " + Math.log1p(Math.E - 1.0));
// => Math.log1p(Math.E - 1.0) -> 1.0
double tiny = 1e-16;
System.out.println("x = 1e-16：Math.log(1.0 + x) -> " + Math.log(1.0 + tiny));
// => x = 1e-16：Math.log(1.0 + x) -> 0.0
System.out.println("x = 1e-16：Math.log1p(x)     -> " + Math.log1p(tiny));
// => x = 1e-16：Math.log1p(x)     -> 1.0E-16
```
<!-- /doctest -->

`x = 1e-16` 时，`1.0 + x` 舍入回 `1.0`，所以 `log(1.0 + x)` 得到 `0.0`；`log1p(x)` 正确保留了 `1.0E-16`。

**特殊值**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#log1p-special -->
```java
System.out.println("Math.log1p(-1.0) -> " + Math.log1p(-1.0));
// => Math.log1p(-1.0) -> -Infinity
System.out.println("Math.log1p(-2.0) -> " + Math.log1p(-2.0));
// => Math.log1p(-2.0) -> NaN
System.out.println("Math.log1p(-0.0) -> " + Math.log1p(-0.0));
// => Math.log1p(-0.0) -> -0.0
System.out.println("Math.log1p(Double.POSITIVE_INFINITY) -> " + Math.log1p(Double.POSITIVE_INFINITY));
// => Math.log1p(Double.POSITIVE_INFINITY) -> Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#log1p}}

## 参见

- {{Jref java.lang.Math#log}} —— 自然对数 ln(x)
- {{Jref java.lang.Math#expm1}} —— 对应的指数版本 e^x - 1
- {{Jref java.lang.Math#log10}} —— 以 10 为底的对数
- [`Math`](../index.md) —— 这个类型的全部成员
