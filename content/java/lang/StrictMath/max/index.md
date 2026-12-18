---
title: max()
compat: java.lang.StrictMath#max
---

# max()

```java
public static double max(double value, double other)
public static float max(float value, float other)
public static int max(int value, int other)
public static long max(long value, long other)
```

## 描述

`StrictMath` 的 **`max`** 返回两个参数中较大的那个，共有 `int`、`long`、`float`、`double` 四个重载。

对整数来说就是“取较大值”，和 `value >= other ? value : other` 等价。对 `float` / `double` 有两处和 `>` 运算符不同：**任一参数是 `NaN` 时结果就是 `NaN`**；**`-0.0` 严格小于 `+0.0`**。写浮点比较时如果直接手写三元表达式，很容易在这两点上写错。`StrictMath.max` 直接委托给 `Math.max`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个参数，类型为 <code>int</code>、<code>long</code>、<code>float</code> 或 <code>double</code>。</dd>
<dt><code>other</code></dt>
<dd>第二个参数，类型与 <code>value</code> 相同。</dd>
</dl>

## 返回值

返回两个参数中较大者（更接近正无穷的那个），类型与参数相同。两个参数相等时返回该值。各重载的特殊情况：

| 情况 | 结果 |
|---|---|
| `float` / `double` 任一参数为 `NaN` | `NaN` |
| `float` / `double` 参数分别是 `-0.0` 和 `+0.0` | `+0.0`（`-0.0` 被视为严格小于 `+0.0`） |
| `float` / `double` 有 `+Infinity` | `+Infinity`（除非另一个是 `NaN`） |
| `int` / `long` | 数值较大的那个，没有 `NaN` 或有符号零的问题 |

## 示例

**各类型的取大值**

<!-- doctest java/lang/StrictMath/StrictMathMinMaxSignumDemo.java#max-basic -->
```java
System.out.println("StrictMath.max(3, 7)        -> " + StrictMath.max(3, 7));
// => StrictMath.max(3, 7)        -> 7
System.out.println("StrictMath.max(-3L, -7L)    -> " + StrictMath.max(-3L, -7L));
// => StrictMath.max(-3L, -7L)    -> -3
System.out.println("StrictMath.max(2.5f, 2.5f)  -> " + StrictMath.max(2.5f, 2.5f));
// => StrictMath.max(2.5f, 2.5f)  -> 2.5
System.out.println("StrictMath.max(-1.5, -2.5)  -> " + StrictMath.max(-1.5, -2.5));
// => StrictMath.max(-1.5, -2.5)  -> -1.5
```
<!-- /doctest -->

**NaN 与正负零**

<!-- doctest java/lang/StrictMath/StrictMathMinMaxSignumDemo.java#max-nan-zero -->
```java
System.out.println("StrictMath.max(1.0, Double.NaN) -> " + StrictMath.max(1.0, Double.NaN));
// => StrictMath.max(1.0, Double.NaN) -> NaN
System.out.println("StrictMath.max(Double.NaN, 1.0) -> " + StrictMath.max(Double.NaN, 1.0));
// => StrictMath.max(Double.NaN, 1.0) -> NaN
System.out.println("StrictMath.max(Float.NaN, 1.0f) -> " + StrictMath.max(Float.NaN, 1.0f));
// => StrictMath.max(Float.NaN, 1.0f) -> NaN
double z = StrictMath.max(0.0, -0.0);
System.out.println("StrictMath.max(0.0, -0.0) -> " + z + "，1.0 / 结果 = " + (1.0 / z));
// => StrictMath.max(0.0, -0.0) -> 0.0，1.0 / 结果 = Infinity
z = StrictMath.max(-0.0, 0.0);
System.out.println("StrictMath.max(-0.0, 0.0) -> " + z + "，1.0 / 结果 = " + (1.0 / z));
// => StrictMath.max(-0.0, 0.0) -> 0.0，1.0 / 结果 = Infinity
System.out.println("StrictMath.max(Double.NEGATIVE_INFINITY, -1.0) -> " + StrictMath.max(Double.NEGATIVE_INFINITY, -1.0));
// => StrictMath.max(Double.NEGATIVE_INFINITY, -1.0) -> -1.0
```
<!-- /doctest -->

正负零那两行通过 `1.0 / 结果` 判断符号：结果若是 `+0.0`，倒数就是 `Infinity`；若是 `-0.0`，倒数是 `-Infinity`。

## 版本兼容性

{{Compat java.lang.StrictMath#max-double-double, java.lang.StrictMath#max-float-float, java.lang.StrictMath#max-int-int, java.lang.StrictMath#max-long-long}}

## 参见

- {{Jref java.lang.StrictMath#min-double-double}} —— 取较小值，特殊值规则对称
- {{Jref java.lang.StrictMath#signum-double}} —— 判断浮点数的正负零与 `NaN`
- {{Jref java.lang.StrictMath#abs-double}} —— 取绝对值
- [`StrictMath`](../index.md) —— 这个类型的全部成员
