---
title: atan()
compat: java.lang.Math#atan
---

# atan()

```java
public static double atan(double value)
```

## 描述

返回参数的反正切值（arctan），结果在 -π/2 到 π/2 之间；与 {{Jref java.lang.Math#atan2}} 不同，它只接收一个参数，无法区分象限。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求反正切的值。</dd>
</dl>

## 返回值

返回 `double` 类型的角度，单位为弧度，范围 `-Math.PI / 2` 到 `Math.PI / 2`。参数为 NaN 时返回 NaN；参数为零时返回同符号的零；参数为正负无穷时分别趋近 π/2 与 -π/2。计算误差在精确结果的 1 ulp 以内，结果半单调。

## 示例

**常见取值**

<!-- doctest java/lang/Math/MathJob015.java#atan-basic -->
```java
{
    System.out.println("atan(0) -> " + Math.atan(0.0));
// => atan(0) -> 0.0
    System.out.println("atan(1) 约等于 PI/4 -> " + fmt(Math.atan(1.0)));
// => atan(1) 约等于 PI/4 -> 0.785398
    System.out.println("atan(-1) 约等于 -PI/4 -> " + fmt(Math.atan(-1.0)));
// => atan(-1) 约等于 -PI/4 -> -0.785398
    System.out.println("atan(-0.0) 的倒数 -> " + (1.0 / Math.atan(-0.0)));
// => atan(-0.0) 的倒数 -> -Infinity
}
```
<!-- /doctest -->

**无穷大与 NaN**

<!-- doctest java/lang/Math/MathJob015.java#atan-special -->
```java
{
    System.out.println("atan(+Infinity) 约等于 PI/2 -> " + fmt(Math.atan(Double.POSITIVE_INFINITY)));
// => atan(+Infinity) 约等于 PI/2 -> 1.570796
    System.out.println("atan(-Infinity) 约等于 -PI/2 -> " + fmt(Math.atan(Double.NEGATIVE_INFINITY)));
// => atan(-Infinity) 约等于 -PI/2 -> -1.570796
    System.out.println("atan(NaN) -> " + Math.atan(Double.NaN));
// => atan(NaN) -> NaN
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#atan}}

## 参见

- {{Jref java.lang.Math#atan2}} —— 根据 x、y 坐标求方位角，覆盖全部四个象限
- {{Jref java.lang.Math#tan}} —— 正切函数
- {{Jref java.lang.Math#asin}} —— 反正弦
- [`Math`](../index.md) —— 这个类型的全部成员
