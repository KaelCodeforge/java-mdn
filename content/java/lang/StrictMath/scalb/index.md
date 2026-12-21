---
title: scalb()
compat: java.lang.StrictMath#scalb
---

# scalb()

```java
public static double scalb(double value, int scaleFactor)
public static float scalb(float value, int scaleFactor)
```

## 描述

`StrictMath` 的 **`scalb`** 返回 `value × 2^scaleFactor`，相当于把浮点数的指数整体平移 `scaleFactor` 位，舍入效果等同于一次正确舍入的浮点乘法。

如果结果的指数落在 `MIN_EXPONENT` 与 `MAX_EXPONENT` 之间，答案是精确计算的；如果结果的指数会大于 `MAX_EXPONENT`，返回同符号的无穷。注意结果若为次正规数（subnormal）可能丢失精度：当 `scalb(x, n)` 是次正规数时，`scalb(scalb(x, n), -n)` 不一定等于 `x`。只要结果不是 `NaN`，它的符号就和 `value` 相同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要被 2 的幂缩放的数。</dd>
<dt><code>scaleFactor</code></dt>
<dd>用来缩放 <code>value</code> 的 2 的幂指数，类型为 <code>int</code>。</dd>
</dl>

## 返回值

返回 `value × 2^scaleFactor`，类型与 `value` 相同（`double` 或 `float`）。特殊情况：

| 情况 | 结果 |
|---|---|
| `value` 是 `NaN` | `NaN` |
| `value` 是无穷 | 同符号的无穷 |
| `value` 是零 | 同符号的零 |
| 结果的指数超过最大值 | 同符号的无穷 |
| 结果为次正规数 | 可能损失精度 |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#scalb-basic -->
```java
System.out.println("StrictMath.scalb(1.0, 10)   -> " + StrictMath.scalb(1.0, 10));
// => StrictMath.scalb(1.0, 10)   -> 1024.0
System.out.println("StrictMath.scalb(1.0, -3)   -> " + StrictMath.scalb(1.0, -3));
// => StrictMath.scalb(1.0, -3)   -> 0.125
System.out.println("StrictMath.scalb(0.75, 2)   -> " + StrictMath.scalb(0.75, 2));
// => StrictMath.scalb(0.75, 2)   -> 3.0
System.out.println("StrictMath.scalb(1.5f, 3)   -> " + StrictMath.scalb(1.5f, 3));
// => StrictMath.scalb(1.5f, 3)   -> 12.0
System.out.println("StrictMath.scalb(6.0f, -1)  -> " + StrictMath.scalb(6.0f, -1));
// => StrictMath.scalb(6.0f, -1)  -> 3.0
```
<!-- /doctest -->

**特殊值与溢出**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#scalb-special -->
```java
System.out.println("StrictMath.scalb(Double.NaN, 3) -> " + StrictMath.scalb(Double.NaN, 3));
// => StrictMath.scalb(Double.NaN, 3) -> NaN
System.out.println("StrictMath.scalb(Double.NEGATIVE_INFINITY, 3) -> " + StrictMath.scalb(Double.NEGATIVE_INFINITY, 3));
// => StrictMath.scalb(Double.NEGATIVE_INFINITY, 3) -> -Infinity
System.out.println("StrictMath.scalb(-0.0, 3) -> " + StrictMath.scalb(-0.0, 3) + "，1.0 / 结果 = " + (1.0 / StrictMath.scalb(-0.0, 3)));
// => StrictMath.scalb(-0.0, 3) -> -0.0，1.0 / 结果 = -Infinity
System.out.println("StrictMath.scalb(1.0, 1024) -> " + StrictMath.scalb(1.0, 1024));
// => StrictMath.scalb(1.0, 1024) -> Infinity
System.out.println("StrictMath.scalb(Double.MIN_VALUE, -1) -> " + StrictMath.scalb(Double.MIN_VALUE, -1));
// => StrictMath.scalb(Double.MIN_VALUE, -1) -> 0.0
System.out.println("StrictMath.scalb(Float.MAX_VALUE, 1) -> " + StrictMath.scalb(Float.MAX_VALUE, 1));
// => StrictMath.scalb(Float.MAX_VALUE, 1) -> Infinity
System.out.println("StrictMath.scalb(Float.MIN_VALUE, -1) -> " + StrictMath.scalb(Float.MIN_VALUE, -1));
// => StrictMath.scalb(Float.MIN_VALUE, -1) -> 0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#scalb-double-int, java.lang.StrictMath#scalb-float-int}}

## 参见

- {{Jref java.lang.StrictMath#nextAfter-double-double}} —— 移动一个最低有效位
- {{Jref java.lang.StrictMath#getExponent-double}} —— 取出浮点数的无偏指数
- {{Jref java.lang.StrictMath#pow}} —— 一般的幂运算
- [`StrictMath`](../index.md) —— 这个类型的全部成员
