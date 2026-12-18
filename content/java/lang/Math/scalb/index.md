---
title: scalb()
compat: java.lang.Math#scalb
---

# scalb()

```java
public static double scalb(double value, int scaleFactor)
public static float scalb(float value, int scaleFactor)
```

## 描述

`Math` 的 **`scalb`** 返回 `value * 2^scaleFactor`：按 2 的整数次幂缩放一个浮点数，就像用一次正确舍入的浮点乘法完成。有 `double` 和 `float` 两个重载。

按指数缩放而不是同 `pow(value, 2)` 相比，舍入误差小且不会出现在二进制中无法精确表示的指数值；它直接对应浮点数的指数位调整。

结果变成非规格化数（次正规数）时可能丢失精度，此时 `scalb(scalb(x, n), -n)` 不一定回到 `x`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要被 2 的幂缩放的数，类型为 <code>double</code> 或 <code>float</code>。</dd>
<dt><code>scaleFactor</code></dt>
<dd>缩放用的 2 的指数，可正可负：正数放大，负数缩小。</dd>
</dl>

## 返回值

返回 `value * 2^scaleFactor` 的舍入结果，类型与 `value` 相同。规则如下：

- 结果的指数落在 `Double.MIN_EXPONENT` 到 `Double.MAX_EXPONENT` 之间时精确计算。
- 结果指数超过上限时返回对应符号的无穷，如 `scalb(1.0, Integer.MAX_VALUE)` 是 `Infinity`。
- 只要结果不是 `NaN`，结果符号与 `value` 相同（包括 `-0.0`、负无穷）。

特殊情况：

| 情况 | 结果 |
|---|---|
| `value` 是 `NaN` | `NaN` |
| `value` 是无穷 | 同号无穷 |
| `value` 是零 | 同号零 |

## 示例

**按 2 的幂缩放**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#scalb-basic -->
```java
System.out.println("Math.scalb(1.5, 3)   -> " + Math.scalb(1.5, 3));
// => Math.scalb(1.5, 3)   -> 12.0
System.out.println("Math.scalb(8.0, -2)  -> " + Math.scalb(8.0, -2));
// => Math.scalb(8.0, -2)  -> 2.0
System.out.println("Math.scalb(1.0, 10)  -> " + Math.scalb(1.0, 10));
// => Math.scalb(1.0, 10)  -> 1024.0
System.out.println("Math.scalb(1.0f, 4)  -> " + Math.scalb(1.0f, 4));
// => Math.scalb(1.0f, 4)  -> 16.0
System.out.println("Math.scalb(0.75f, -2) -> " + Math.scalb(0.75f, -2));
// => Math.scalb(0.75f, -2) -> 0.1875
```
<!-- /doctest -->

**特殊值与溢出、下溢**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#scalb-special -->
```java
System.out.println("Math.scalb(Double.NaN, 3) -> " + Math.scalb(Double.NaN, 3));
// => Math.scalb(Double.NaN, 3) -> NaN
System.out.println("Math.scalb(Double.POSITIVE_INFINITY, -3) -> " + Math.scalb(Double.POSITIVE_INFINITY, -3));
// => Math.scalb(Double.POSITIVE_INFINITY, -3) -> Infinity
System.out.println("Math.scalb(-0.0, 3) -> " + Math.scalb(-0.0, 3));
// => Math.scalb(-0.0, 3) -> -0.0
System.out.println("Math.scalb(Float.NaN, 3) -> " + Math.scalb(Float.NaN, 3));
// => Math.scalb(Float.NaN, 3) -> NaN
System.out.println("Math.scalb(1.0, Integer.MAX_VALUE) -> " + Math.scalb(1.0, Integer.MAX_VALUE));
// => Math.scalb(1.0, Integer.MAX_VALUE) -> Infinity
System.out.println("Math.scalb(1.0, Integer.MIN_VALUE) -> " + Math.scalb(1.0, Integer.MIN_VALUE));
// => Math.scalb(1.0, Integer.MIN_VALUE) -> 0.0
```
<!-- /doctest -->

`scalb(1.0, Integer.MIN_VALUE)` 的指数极小，结果下溢为 `0.0`。

## 版本兼容性

{{Compat java.lang.Math#scalb-double-int, java.lang.Math#scalb-float-int}}

## 参见

- {{Jref java.lang.Math#getExponent-double}} —— 取浮点数的指数部分
- {{Jref java.lang.Math#ulp-double}} —— 相邻两个浮点数之间的间距
- {{Jref java.lang.Math#nextUp-double}} —— 调整一个 ulp
- [`Math`](../index.md) —— 这个类型的全部成员
