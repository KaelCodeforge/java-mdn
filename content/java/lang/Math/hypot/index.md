---
title: hypot()
compat: java.lang.Math#hypot
---

# hypot()

```java
public static double hypot(double value, double other)
```

## 描述

返回 `sqrt(x^2 + y^2)`，中间计算不会溢出或下溢。它常用于已知两条直角边求斜边，或者由直角坐标求极坐标中的半径。

即使两个参数都很大（如 `1e200`）或都很小（如 `1e-200`），结果也不会因为平方溢出或下溢而变成无穷大或 0。

计算误差在精确结果的 1 ulp 以内；固定其中一个参数时，结果关于另一个参数半单调。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>一个直角边长度（规范中的 x）。</dd>
<dt><code>other</code></dt>
<dd>另一个直角边长度（规范中的 y）。</dd>
</dl>

## 返回值

返回 `double` 类型的 `sqrt(value^2 + other^2)`。

特殊情况：

- 任一参数为无穷大时，结果是正无穷大（即使另一个参数是 NaN）。
- 没有无穷大、但任一参数为 NaN 时，结果是 NaN。

## 示例

**基本用法**

<!-- doctest java/lang/Math/MathJob015.java#hypot-basic -->
```java
{
    System.out.println("hypot(3, 4) -> " + Math.hypot(3.0, 4.0));
// => hypot(3, 4) -> 5.0
    System.out.println("hypot(5, 12) -> " + Math.hypot(5.0, 12.0));
// => hypot(5, 12) -> 13.0
    System.out.println("hypot(-3, -4) -> " + Math.hypot(-3.0, -4.0));
// => hypot(-3, -4) -> 5.0
    System.out.println("hypot(0, 0) -> " + Math.hypot(0.0, 0.0));
// => hypot(0, 0) -> 0.0
    System.out.println("hypot(1, 1) 约等于 sqrt(2) -> " + fmt(Math.hypot(1.0, 1.0)));
// => hypot(1, 1) 约等于 sqrt(2) -> 1.414214
}
```
<!-- /doctest -->

**避免溢出、下溢及特殊值**

<!-- doctest java/lang/Math/MathJob015.java#hypot-special -->
```java
{
    System.out.println("大数不溢出 -> " + String.format(Locale.ROOT, "%.4e", Math.hypot(1e200, 1e200)));
// => 大数不溢出 -> 1.4142e+200
    System.out.println("小数不下溢 -> " + String.format(Locale.ROOT, "%.4e", Math.hypot(1e-200, 1e-200)));
// => 小数不下溢 -> 1.4142e-200
    System.out.println("任一为无穷 -> " + Math.hypot(Double.POSITIVE_INFINITY, 1.0));
// => 任一为无穷 -> Infinity
    System.out.println("无穷优先于 NaN -> " + Math.hypot(Double.POSITIVE_INFINITY, Double.NaN));
// => 无穷优先于 NaN -> Infinity
    System.out.println("无无穷时 NaN 传播 -> " + Math.hypot(Double.NaN, 1.0));
// => 无无穷时 NaN 传播 -> NaN
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#hypot}}

## 参见

- {{Jref java.lang.Math#sqrt}} —— 平方根
- {{Jref java.lang.Math#atan2}} —— 求同一组坐标的角度
- {{Jref java.lang.Math#pow}} —— 任意次幂
- [`Math`](../index.md) —— 这个类型的全部成员
