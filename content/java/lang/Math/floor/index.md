---
title: floor()
compat: java.lang.Math#floor
---

# floor()

```java
public static double floor(double value)
```

## 描述

向下取整：返回小于或等于参数、且等于某个数学整数的最大 `double` 值（最接近正无穷的那个）。特殊情况：

- 如果参数值已经等于某个数学整数，则结果与参数相同。
- 如果参数为 `NaN`、无穷大、正零或负零，则结果与参数相同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要向下取整的值。</dd>
</dl>

## 返回值

返回 `double` 类型的最大整数值。特殊情况：参数本身已经是数学整数时返回原值；参数为 NaN、无穷大、正零或负零时也原样返回。

## 示例

**正数与负数的取整**

<!-- doctest java/lang/Math/MathJob015.java#floor-basic -->
```java
{
    System.out.println("floor(2.9) -> " + Math.floor(2.9));
// => floor(2.9) -> 2.0
    System.out.println("floor(2.0) -> " + Math.floor(2.0));
// => floor(2.0) -> 2.0
    System.out.println("floor(-2.1) -> " + Math.floor(-2.1));
// => floor(-2.1) -> -3.0
    System.out.println("floor(-2.0) -> " + Math.floor(-2.0));
// => floor(-2.0) -> -2.0
    System.out.println("floor(1.0 / 3) -> " + Math.floor(1.0 / 3));
// => floor(1.0 / 3) -> 0.0
}
```
<!-- /doctest -->

**负零、极小负数与特殊值**

<!-- doctest java/lang/Math/MathJob015.java#floor-special -->
```java
{
    System.out.println("floor(-0.0) 的倒数 -> " + (1.0 / Math.floor(-0.0)));
// => floor(-0.0) 的倒数 -> -Infinity
    System.out.println("floor(-1e-10) -> " + Math.floor(-1e-10));
// => floor(-1e-10) -> -1.0
    System.out.println("floor(NaN) -> " + Math.floor(Double.NaN));
// => floor(NaN) -> NaN
    System.out.println("floor(-Infinity) -> " + Math.floor(Double.NEGATIVE_INFINITY));
// => floor(-Infinity) -> -Infinity
    System.out.println("floor(5) -> " + Math.floor(5.0));
// => floor(5) -> 5.0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#floor}}

## 参见

- {{Jref java.lang.Math#ceil}} —— 向上取整
- {{Jref java.lang.Math#rint}} —— 取最接近的整数
- {{Jref java.lang.Math#floorDiv-int-int}} —— 整数版的向下取整除法
- [`Math`](../index.md) —— 这个类型的全部成员
