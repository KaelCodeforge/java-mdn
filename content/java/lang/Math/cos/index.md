---
title: cos()
compat: java.lang.Math#cos
---

# cos()

```java
public static double cos(double value)
```

## 描述

返回角度的三角余弦值，角度以弧度为单位。

特殊情况：如果参数是 `NaN` 或无穷大，则结果为 `NaN`。

计算结果的误差必须在精确结果的 1 ulp 以内，并且结果必须满足半单调性（semi-monotonic）。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>以弧度表示的角度。</dd>
</dl>

## 返回值

返回 `double` 类型的余弦值，范围在 -1 到 1 之间。参数为 NaN 或正负无穷大时返回 NaN。计算误差在精确结果的 1 ulp 以内，结果半单调。

## 示例

**常见角度**

<!-- doctest java/lang/Math/MathJob015.java#cos-basic -->
```java
{
    System.out.println("cos(0) -> " + Math.cos(0.0));
// => cos(0) -> 1.0
    System.out.println("cos(PI) -> " + Math.cos(Math.PI));
// => cos(PI) -> -1.0
    System.out.println("cos(PI/3) 约等于 0.5 -> " + fmt(Math.cos(Math.PI / 3)));
// => cos(PI/3) 约等于 0.5 -> 0.500000
    System.out.println("cos(PI/2) 接近 0 -> " + (Math.abs(Math.cos(Math.PI / 2)) < 1e-15));
// => cos(PI/2) 接近 0 -> true
    System.out.println("cos(2*PI) -> " + Math.cos(2 * Math.PI));
// => cos(2*PI) -> 1.0
}
```
<!-- /doctest -->

**NaN 与无穷大**

<!-- doctest java/lang/Math/MathJob015.java#cos-special -->
```java
{
    System.out.println("cos(NaN) -> " + Math.cos(Double.NaN));
// => cos(NaN) -> NaN
    System.out.println("cos(Infinity) -> " + Math.cos(Double.POSITIVE_INFINITY));
// => cos(Infinity) -> NaN
    System.out.println("cos(-Infinity) -> " + Math.cos(Double.NEGATIVE_INFINITY));
// => cos(-Infinity) -> NaN
    System.out.println("cos(-1) == cos(1) -> " + (Math.cos(-1.0) == Math.cos(1.0)));
// => cos(-1) == cos(1) -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#cos}}

## 参见

- {{Jref java.lang.Math#sin}} —— 正弦函数
- {{Jref java.lang.Math#acos}} —— 反余弦
- {{Jref java.lang.Math#toRadians}} —— 角度转弧度
- {{Jref java.lang.Math#PI}} —— 圆周率常量
- [`Math`](../index.md) —— 这个类型的全部成员
