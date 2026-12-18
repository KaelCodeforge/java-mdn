---
title: min()
compat: java.lang.Math#min
---

# min()

```java
public static double min(double value, double other)
public static float min(float value, float other)
public static int min(int value, int other)
public static long min(long value, long other)
```

## 描述

`Math` 的 **`min`** 返回两个参数中较小的那个，共有 `int`、`long`、`float`、`double` 四个重载。

对整数来说就是“取较小值”。对 `float` / `double` 有两处和 `<` 运算符不同：**任一参数是 `NaN` 时结果就是 `NaN`**；**`-0.0` 严格小于 `+0.0`**，所以 `min(+0.0, -0.0)` 返回 `-0.0`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个参数，类型为 <code>int</code>、<code>long</code>、<code>float</code> 或 <code>double</code>。</dd>
<dt><code>other</code></dt>
<dd>第二个参数，类型与 <code>value</code> 相同。</dd>
</dl>

## 返回值

返回两个参数中较小者（更接近负无穷的那个），类型与参数相同。两个参数相等时返回该值。各重载的特殊情况：

| 情况 | 结果 |
|---|---|
| `float` / `double` 任一参数为 `NaN` | `NaN` |
| `float` / `double` 参数分别是 `-0.0` 和 `+0.0` | `-0.0`（`-0.0` 被视为严格小于 `+0.0`） |
| `float` / `double` 有 `-Infinity` | `-Infinity`（除非另一个是 `NaN`） |
| `int` / `long` | 数值较小的那个，没有 `NaN` 或有符号零的问题 |

## 示例

**各类型的取小值**

<!-- doctest java/lang/Math/MathMinMaxSignumDemo.java#min-basic -->
```java
System.out.println("Math.min(3, 7)         -> " + Math.min(3, 7));
// => Math.min(3, 7)         -> 3
System.out.println("Math.min(-1, -5)       -> " + Math.min(-1, -5));
// => Math.min(-1, -5)       -> -5
System.out.println("Math.min(3L, 7L)       -> " + Math.min(3L, 7L));
// => Math.min(3L, 7L)       -> 3
System.out.println("Math.min(1.5f, 2.5f)   -> " + Math.min(1.5f, 2.5f));
// => Math.min(1.5f, 2.5f)   -> 1.5
System.out.println("Math.min(1.5, 2.5)     -> " + Math.min(1.5, 2.5));
// => Math.min(1.5, 2.5)     -> 1.5
```
<!-- /doctest -->

**NaN 与正负零**

<!-- doctest java/lang/Math/MathMinMaxSignumDemo.java#min-nan-zero -->
```java
System.out.println("Math.min(Double.NaN, 1.0) -> " + Math.min(Double.NaN, 1.0));
// => Math.min(Double.NaN, 1.0) -> NaN
System.out.println("Math.min(1.0, Float.NaN)  -> " + Math.min(1.0, Float.NaN));
// => Math.min(1.0, Float.NaN)  -> NaN
double minNegZero = Math.min(0.0, -0.0);
System.out.println("Math.min(0.0, -0.0) 打印为 " + minNegZero + "，1.0 / 结果 -> " + (1.0 / minNegZero));
// => Math.min(0.0, -0.0) 打印为 -0.0，1.0 / 结果 -> -Infinity
float minNegZeroF = Math.min(0.0f, -0.0f);
System.out.println("Math.min(0.0f, -0.0f) 1.0f / 结果 -> " + (1.0f / minNegZeroF));
// => Math.min(0.0f, -0.0f) 1.0f / 结果 -> -Infinity
```
<!-- /doctest -->

最后两行通过 `1.0 / 结果` 判断符号：返回 `-0.0` 时倒数是 `-Infinity`，返回 `+0.0` 时倒数是 `Infinity`。

## 版本兼容性

{{Compat java.lang.Math#min-double-double, java.lang.Math#min-float-float, java.lang.Math#min-int-int, java.lang.Math#min-long-long}}

## 参见

- {{Jref java.lang.Math#max-double-double}} —— 取较大值，特殊值规则对称
- {{Jref java.lang.Math#signum-double}} —— 判断浮点数的正负零与 `NaN`
- {{Jref java.lang.Math#abs-double}} —— 取绝对值
- [`Math`](../index.md) —— 这个类型的全部成员
