---
title: acos()
compat: java.lang.Math#acos
---

# acos()

```java
public static double acos(double value)
```

## 描述

返回参数的反余弦值（arccos），即余弦值等于该参数的角度，结果在 `0.0` 到 π 之间。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求反余弦的值（弧度制下的余弦值，定义域为 -1 到 1）。</dd>
</dl>

## 返回值

返回 `double` 类型的角度，单位为弧度，范围 `0.0` 到 `Math.PI`。参数为 NaN 或其绝对值大于 1 时返回 NaN。计算误差在精确结果的 1 ulp 以内，且结果半单调（semi-monotonic）。

## 示例

**常见取值**

<!-- doctest java/lang/Math/MathJob015.java#acos-basic -->
```java
{
    System.out.println("acos(1) -> " + Math.acos(1.0));
// => acos(1) -> 0.0
    System.out.println("acos(0) 约等于 PI/2 -> " + fmt(Math.acos(0.0)));
// => acos(0) 约等于 PI/2 -> 1.570796
    System.out.println("acos(-1) 约等于 PI -> " + fmt(Math.acos(-1.0)));
// => acos(-1) 约等于 PI -> 3.141593
    System.out.println("acos(0.5) 约等于 PI/3 -> " + fmt(Math.acos(0.5)));
// => acos(0.5) 约等于 PI/3 -> 1.047198
}
```
<!-- /doctest -->

**超出定义域与 NaN**

<!-- doctest java/lang/Math/MathJob015.java#acos-special -->
```java
{
    System.out.println("acos(2) 超出定义域 -> " + Math.acos(2.0));
// => acos(2) 超出定义域 -> NaN
    System.out.println("acos(-2) 超出定义域 -> " + Math.acos(-2.0));
// => acos(-2) 超出定义域 -> NaN
    System.out.println("acos(NaN) -> " + Math.acos(Double.NaN));
// => acos(NaN) -> NaN
    System.out.println("结果在 [0, PI] 内 -> " + (Math.acos(-0.5) >= 0 && Math.acos(-0.5) <= Math.PI));
// => 结果在 [0, PI] 内 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#acos}}

## 参见

- {{Jref java.lang.Math#cos}} —— 余弦函数
- {{Jref java.lang.Math#asin}} —— 反正弦
- {{Jref java.lang.Math#atan2}} —— 两参数反正切
- [`Math`](../index.md) —— 这个类型的全部成员
