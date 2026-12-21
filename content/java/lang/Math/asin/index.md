---
title: asin()
compat: java.lang.Math#asin
---

# asin()

```java
public static double asin(double value)
```

## 描述

返回一个值的反正弦（arc sine）；返回的角度在 -π/2 到 π/2 之间。特殊情况：

- 如果参数为 `NaN` 或其绝对值大于 1，则结果为 `NaN`。
- 如果参数为零，则结果是与该参数同符号的零。

计算出的结果与精确结果的误差必须在 1 ulp 以内，并且结果必须是半单调的。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求反正弦的值（定义域为 -1 到 1）。</dd>
</dl>

## 返回值

返回 `double` 类型的角度，单位为弧度，范围 `-Math.PI / 2` 到 `Math.PI / 2`。参数为 NaN 或其绝对值大于 1 时返回 NaN；参数为零时返回同符号的零（`asin(-0.0)` 是 `-0.0`）。计算误差在精确结果的 1 ulp 以内，结果半单调。

## 示例

**常见取值**

<!-- doctest java/lang/Math/MathJob015.java#asin-basic -->
```java
{
    System.out.println("asin(0) -> " + Math.asin(0.0));
// => asin(0) -> 0.0
    System.out.println("asin(1) 约等于 PI/2 -> " + fmt(Math.asin(1.0)));
// => asin(1) 约等于 PI/2 -> 1.570796
    System.out.println("asin(-1) 约等于 -PI/2 -> " + fmt(Math.asin(-1.0)));
// => asin(-1) 约等于 -PI/2 -> -1.570796
    System.out.println("asin(0.5) 约等于 PI/6 -> " + fmt(Math.asin(0.5)));
// => asin(0.5) 约等于 PI/6 -> 0.523599
}
```
<!-- /doctest -->

**超出定义域与零的符号**

<!-- doctest java/lang/Math/MathJob015.java#asin-special -->
```java
{
    System.out.println("asin(2) 超出定义域 -> " + Math.asin(2.0));
// => asin(2) 超出定义域 -> NaN
    System.out.println("asin(NaN) -> " + Math.asin(Double.NaN));
// => asin(NaN) -> NaN
    System.out.println("asin(-0.0) 的倒数 -> " + (1.0 / Math.asin(-0.0)));
// => asin(-0.0) 的倒数 -> -Infinity
    System.out.println("asin(0.0) 的倒数 -> " + (1.0 / Math.asin(0.0)));
// => asin(0.0) 的倒数 -> Infinity
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#asin}}

## 参见

- {{Jref java.lang.Math#sin}} —— 正弦函数
- {{Jref java.lang.Math#acos}} —— 反余弦
- {{Jref java.lang.Math#atan}} —— 反正切
- [`Math`](../index.md) —— 这个类型的全部成员
