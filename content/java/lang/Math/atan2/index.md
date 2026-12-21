---
title: atan2()
compat: java.lang.Math#atan2
---

# atan2()

```java
public static double atan2(double yCoordinate, double xCoordinate)
```

## 描述

把直角坐标 `(x, y)` 转换成极坐标 `(r, θ)` 时，计算其中的角度分量 θ：对 `y / x` 求反正切，但会根据两个参数的符号确定象限，结果范围是 -π 到 π。

计算误差在精确结果的 2 ulp 以内，结果半单调。

## 参数

<dl class="api-list">
<dt><code>yCoordinate</code></dt>
<dd>纵坐标。</dd>
<dt><code>xCoordinate</code></dt>
<dd>横坐标。</dd>
</dl>

## 返回值

返回 `double` 类型的角度 θ（弧度），范围 `-Math.PI` 到 `Math.PI`。参数顺序是 `y` 在前、`x` 在后。特殊情况：

- 任一参数为 NaN，结果为 NaN。
- `y` 为正零且 `x` 为正，或 `y` 为正有限值且 `x` 为正无穷，结果为正零；`y` 为负零时对应结果为负零。
- `y` 为正零且 `x` 为负，或 `y` 为正有限值且 `x` 为负无穷，结果为最接近 π 的 `double`；`y` 为负零时结果为最接近 -π 的值。
- `y` 为正且 `x` 为正零或负零，或 `y` 为正无穷且 `x` 为有限值，结果为最接近 π/2 的值；`y` 为负时结果为最接近 -π/2 的值。
- 两参数均为正无穷时结果为最接近 π/4 的值；`y` 为正无穷、`x` 为负无穷时是 3π/4；`y` 为负无穷、`x` 为正无穷时是 -π/4；两者均为负无穷时是 -3π/4。

## 示例

**四个象限的角度**

<!-- doctest java/lang/Math/MathJob015.java#atan2-basic -->
```java
{
    System.out.println("atan2(1, 1) 约等于 PI/4 -> " + fmt(Math.atan2(1.0, 1.0)));
// => atan2(1, 1) 约等于 PI/4 -> 0.785398
    System.out.println("atan2(1, 0) 约等于 PI/2 -> " + fmt(Math.atan2(1.0, 0.0)));
// => atan2(1, 0) 约等于 PI/2 -> 1.570796
    System.out.println("atan2(1, -1) 约等于 3*PI/4 -> " + fmt(Math.atan2(1.0, -1.0)));
// => atan2(1, -1) 约等于 3*PI/4 -> 2.356194
    System.out.println("atan2(0, 1) -> " + Math.atan2(0.0, 1.0));
// => atan2(0, 1) -> 0.0
    System.out.println("atan2(1, 0) == PI / 2 -> "
            + (Math.atan2(1.0, 0.0) == Math.PI / 2));
// => atan2(1, 0) == PI / 2 -> true
}
```
<!-- /doctest -->

**坐标轴与无穷大上的边界**

<!-- doctest java/lang/Math/MathJob015.java#atan2-special -->
```java
{
    System.out.println("atan2(0.0, -1.0) 约等于 PI -> " + fmt(Math.atan2(0.0, -1.0)));
// => atan2(0.0, -1.0) 约等于 PI -> 3.141593
    System.out.println("atan2(-0.0, -1.0) 约等于 -PI -> " + fmt(Math.atan2(-0.0, -1.0)));
// => atan2(-0.0, -1.0) 约等于 -PI -> -3.141593
    System.out.println("atan2(0.0, 0.0) -> " + Math.atan2(0.0, 0.0));
// => atan2(0.0, 0.0) -> 0.0
    System.out.println("atan2(1, +Infinity) -> " + Math.atan2(1.0, Double.POSITIVE_INFINITY));
// => atan2(1, +Infinity) -> 0.0
    System.out.println("atan2(+Infinity, +Infinity) 约等于 PI/4 -> "
            + fmt(Math.atan2(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY)));
// => atan2(+Infinity, +Infinity) 约等于 PI/4 -> 0.785398
    System.out.println("atan2(NaN, 1) -> " + Math.atan2(Double.NaN, 1.0));
// => atan2(NaN, 1) -> NaN
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#atan2}}

## 参见

- {{Jref java.lang.Math#atan}} —— 单参数反正切
- {{Jref java.lang.Math#hypot}} —— 计算极坐标中的半径 r
- {{Jref java.lang.Math#sin}} —— 正弦函数
- [`Math`](../index.md) —— 这个类型的全部成员
