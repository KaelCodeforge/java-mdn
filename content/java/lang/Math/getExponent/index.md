---
title: getExponent()
compat: java.lang.Math#getExponent
---

# getExponent()

```java
public static int getExponent(double value)
public static int getExponent(float value)
```

## 描述

返回 `float` 或 `double` 参数的内部表示所使用的**无偏指数**（unbiased exponent），即去掉浮点格式的指数偏移量之后的值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取指数的浮点值。</dd>
</dl>

## 返回值

返回 `int` 类型的无偏指数。对普通规格化数，`getExponent(1.0)` 是 0、`getExponent(8.0)` 是 3、`getExponent(0.5)` 是 -1。特殊情况：

- 参数为 NaN 或无穷大时，返回对应类型的 `MAX_EXPONENT + 1`：`float` 为 128，`double` 为 1024。
- 参数为零或次正规数时，返回 `MIN_EXPONENT - 1`：`float` 为 -127，`double` 为 -1023。

## 示例

**规格化数的指数**

<!-- doctest java/lang/Math/MathJob015.java#getExponent-basic -->
```java
{
    System.out.println("getExponent(1.0) -> " + Math.getExponent(1.0));
// => getExponent(1.0) -> 0
    System.out.println("getExponent(8.0) -> " + Math.getExponent(8.0));
// => getExponent(8.0) -> 3
    System.out.println("getExponent(0.5) -> " + Math.getExponent(0.5));
// => getExponent(0.5) -> -1
    System.out.println("getExponent(3.0) -> " + Math.getExponent(3.0));
// => getExponent(3.0) -> 1
    System.out.println("getExponent(1.0f) -> " + Math.getExponent(1.0f));
// => getExponent(1.0f) -> 0
    System.out.println("getExponent(8.0f) -> " + Math.getExponent(8.0f));
// => getExponent(8.0f) -> 3
    System.out.println("getExponent(0.25f) -> " + Math.getExponent(0.25f));
// => getExponent(0.25f) -> -2
}
```
<!-- /doctest -->

**零、次正规数、NaN 与无穷大**

<!-- doctest java/lang/Math/MathJob015.java#getExponent-special -->
```java
{
    System.out.println("double 0.0 -> " + Math.getExponent(0.0));
// => double 0.0 -> -1023
    System.out.println("Double.MIN_EXPONENT - 1 -> " + (Double.MIN_EXPONENT - 1));
// => Double.MIN_EXPONENT - 1 -> -1023
    System.out.println("double NaN -> " + Math.getExponent(Double.NaN));
// => double NaN -> 1024
    System.out.println("double Infinity -> " + Math.getExponent(Double.POSITIVE_INFINITY));
// => double Infinity -> 1024
    System.out.println("float 0.0f -> " + Math.getExponent(0.0f));
// => float 0.0f -> -127
    System.out.println("float NaN -> " + Math.getExponent(Float.NaN));
// => float NaN -> 128
    System.out.println("float Infinity -> " + Math.getExponent(Float.NEGATIVE_INFINITY));
// => float Infinity -> 128
    System.out.println("次正规数 Double.MIN_VALUE -> " + Math.getExponent(Double.MIN_VALUE));
// => 次正规数 Double.MIN_VALUE -> -1023
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#getExponent-double, java.lang.Math#getExponent-float}}

## 参见

- {{Jref java.lang.Math#scalb-double-int}} —— 用指数缩放浮点数
- {{Jref java.lang.Math#ulp-double}} —— 相邻浮点数的间距
- [`Math`](../index.md) —— 这个类型的全部成员
