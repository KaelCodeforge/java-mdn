---
title: ulp()
compat: java.lang.StrictMath#ulp
---

# ulp()

```java
public static double ulp(double value)
public static float ulp(float value)
```

## 描述

`StrictMath` 的 **`ulp`** 静态方法返回参数的 **ulp**（unit in the last place，最低有效位单位）大小：一个浮点值与「比它绝对值更大的下一个相邻可表示值」之间的正距离。它用来衡量某个浮点数附近的表示精度，也可以算出某个数加多少才会跳到下一个可表示的值。

对任何非 `NaN` 的 `x`，都有 `ulp(-x) == ulp(x)`，因为 ulp 取的是到「绝对值更大的下一个值」的距离，与符号无关。

对普通规格化数值，ulp 随数值的二进制指数增大而增大，例如 `ulp(1.0)` 是 `2^-52`，`ulp(2.0)` 是它的两倍；因此 `1.0 + ulp(1.0)` 恰好是 `1.0` 之后的下一个可表示值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算 ulp 的浮点值；<code>double</code> 重载接收 <code>double</code>，<code>float</code> 重载接收 <code>float</code>。</dd>
</dl>

## 返回值

参数所在区间的两个相邻可表示浮点数之间的距离，返回类型与参数类型一致（`double` 重载返回 `double`，`float` 重载返回 `float`）。

两个重载的特殊情况一一对应：

| 参数 | `ulp(double)` 返回 | `ulp(float)` 返回 |
|---|---|---|
| `NaN` | `NaN` | `NaN` |
| 正无穷或负无穷 | 正无穷 `Infinity` | 正无穷 `Infinity` |
| 正零或负零 | `Double.MIN_VALUE` | `Float.MIN_VALUE` |
| `±Double.MAX_VALUE` | `2^971`（约 `1.9958403095347198E292`） | 不适用 |
| `±Float.MAX_VALUE` | 不适用 | `2^104`（约 `2.028241E31`） |

## 示例

**double 的 ulp 与相邻可表示值**

<!-- doctest java/lang/StrictMath/StrictMathJob021.java#ulp-double-basic -->
```java
System.out.println("StrictMath.ulp(1.0)  -> " + StrictMath.ulp(1.0));
// => StrictMath.ulp(1.0)  -> 2.220446049250313E-16
System.out.println("StrictMath.ulp(-1.0) -> " + StrictMath.ulp(-1.0));
// => StrictMath.ulp(-1.0) -> 2.220446049250313E-16
System.out.println("StrictMath.ulp(0.5)  -> " + StrictMath.ulp(0.5));
// => StrictMath.ulp(0.5)  -> 1.1102230246251565E-16
System.out.println("StrictMath.ulp(2.0)  -> " + StrictMath.ulp(2.0));
// => StrictMath.ulp(2.0)  -> 4.440892098500626E-16
System.out.println("1.0 + ulp(1.0) -> " + (1.0 + StrictMath.ulp(1.0)));
// => 1.0 + ulp(1.0) -> 1.0000000000000002
System.out.println("ulp(-x) == ulp(x) -> " + (StrictMath.ulp(-1.5) == StrictMath.ulp(1.5)));
// => ulp(-x) == ulp(x) -> true
System.out.println("StrictMath.ulp(1.0) == Math.ulp(1.0) -> " + (StrictMath.ulp(1.0) == Math.ulp(1.0)));
// => StrictMath.ulp(1.0) == Math.ulp(1.0) -> true
```
<!-- /doctest -->

**double 的特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob021.java#ulp-double-special -->
```java
System.out.println("ulp(NaN)              -> " + StrictMath.ulp(Double.NaN));
// => ulp(NaN)              -> NaN
System.out.println("ulp(+Infinity)        -> " + StrictMath.ulp(Double.POSITIVE_INFINITY));
// => ulp(+Infinity)        -> Infinity
System.out.println("ulp(-Infinity)        -> " + StrictMath.ulp(Double.NEGATIVE_INFINITY));
// => ulp(-Infinity)        -> Infinity
System.out.println("ulp(0.0) == Double.MIN_VALUE -> " + (StrictMath.ulp(0.0) == Double.MIN_VALUE));
// => ulp(0.0) == Double.MIN_VALUE -> true
System.out.println("ulp(-0.0) == Double.MIN_VALUE -> " + (StrictMath.ulp(-0.0) == Double.MIN_VALUE));
// => ulp(-0.0) == Double.MIN_VALUE -> true
System.out.println("ulp(Double.MAX_VALUE) -> " + StrictMath.ulp(Double.MAX_VALUE));
// => ulp(Double.MAX_VALUE) -> 1.9958403095347198E292
```
<!-- /doctest -->

**float 的 ulp**

<!-- doctest java/lang/StrictMath/StrictMathJob021.java#ulp-float-basic -->
```java
System.out.println("StrictMath.ulp(1.0f)  -> " + StrictMath.ulp(1.0f));
// => StrictMath.ulp(1.0f)  -> 1.1920929E-7
System.out.println("StrictMath.ulp(-1.0f) -> " + StrictMath.ulp(-1.0f));
// => StrictMath.ulp(-1.0f) -> 1.1920929E-7
System.out.println("StrictMath.ulp(0.5f)  -> " + StrictMath.ulp(0.5f));
// => StrictMath.ulp(0.5f)  -> 5.9604645E-8
System.out.println("StrictMath.ulp(2.0f)  -> " + StrictMath.ulp(2.0f));
// => StrictMath.ulp(2.0f)  -> 2.3841858E-7
System.out.println("1.0f + ulp(1.0f) -> " + (1.0f + StrictMath.ulp(1.0f)));
// => 1.0f + ulp(1.0f) -> 1.0000001
System.out.println("ulp(-x) == ulp(x) -> " + (StrictMath.ulp(-1.5f) == StrictMath.ulp(1.5f)));
// => ulp(-x) == ulp(x) -> true
System.out.println("StrictMath.ulp(1.0f) == Math.ulp(1.0f) -> " + (StrictMath.ulp(1.0f) == Math.ulp(1.0f)));
// => StrictMath.ulp(1.0f) == Math.ulp(1.0f) -> true
```
<!-- /doctest -->

**float 的特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob021.java#ulp-float-special -->
```java
System.out.println("ulp(Float.NaN)              -> " + StrictMath.ulp(Float.NaN));
// => ulp(Float.NaN)              -> NaN
System.out.println("ulp(Float.POSITIVE_INFINITY) -> " + StrictMath.ulp(Float.POSITIVE_INFINITY));
// => ulp(Float.POSITIVE_INFINITY) -> Infinity
System.out.println("ulp(Float.NEGATIVE_INFINITY) -> " + StrictMath.ulp(Float.NEGATIVE_INFINITY));
// => ulp(Float.NEGATIVE_INFINITY) -> Infinity
System.out.println("ulp(0.0f) == Float.MIN_VALUE -> " + (StrictMath.ulp(0.0f) == Float.MIN_VALUE));
// => ulp(0.0f) == Float.MIN_VALUE -> true
System.out.println("ulp(-0.0f) == Float.MIN_VALUE -> " + (StrictMath.ulp(-0.0f) == Float.MIN_VALUE));
// => ulp(-0.0f) == Float.MIN_VALUE -> true
System.out.println("ulp(Float.MAX_VALUE) -> " + StrictMath.ulp(Float.MAX_VALUE));
// => ulp(Float.MAX_VALUE) -> 2.028241E31
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#ulp-double, java.lang.StrictMath#ulp-float}}

## 参见

- {{Jref java.lang.Math#ulp-double}} —— `Math` 中的 `double` 重载
- {{Jref java.lang.Math#ulp-float}} —— `Math` 中的 `float` 重载
- {{Jref java.lang.StrictMath#nextUp-double}} —— 数值更大的下一个可表示值
- {{Jref java.lang.StrictMath#nextAfter-double-double}} —— 朝指定方向的下一个可表示值
- {{Jref java.lang.StrictMath#getExponent-double}} —— 取二进制指数，ulp 的大小由它决定
- [`StrictMath`](../index.md) —— 这个类型的全部成员
