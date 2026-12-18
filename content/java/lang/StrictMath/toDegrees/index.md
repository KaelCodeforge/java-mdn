---
title: toDegrees()
compat: java.lang.StrictMath#toDegrees
---

# toDegrees()

```java
public static double toDegrees(double angleRadians)
```

## 描述

`StrictMath` 的 **`toDegrees(double)`** 把以弧度表示的角近似换算成以度表示的角。

换算公式是 `弧度 × 180 / π`。由于 π 和换算系数都无法用 IEEE 754 浮点数精确表示，弧度到度的转换一般是不精确的；官方特别提醒不要指望 `cos(toRadians(90.0))` 恰好等于 `0.0`。该方法声明为 `strictfp`，结果在所有平台上一致。

## 参数

<dl class="api-list">
<dt><code>angleRadians</code></dt>
<dd>以弧度表示的角度。</dd>
</dl>

## 返回值

返回 `angleRadians` 以度表示的近似值，类型为 `double`。∞ 按比例换算仍是同符号的无穷，`NaN` 仍是 `NaN`，`±0.0` 仍是同符号的零。因为换算不精确，对 `toDegrees` 的结果再调用 `toRadians` 得到的可能不再与原值逐位相等。

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#toDegrees-basic -->
```java
System.out.println("StrictMath.toDegrees(StrictMath.PI)      -> " + StrictMath.toDegrees(StrictMath.PI));
// => StrictMath.toDegrees(StrictMath.PI)      -> 180.0
System.out.println("StrictMath.toDegrees(StrictMath.PI / 2)  -> " + StrictMath.toDegrees(StrictMath.PI / 2));
// => StrictMath.toDegrees(StrictMath.PI / 2)  -> 90.0
System.out.println("StrictMath.toDegrees(1.0)                -> " + StrictMath.toDegrees(1.0));
// => StrictMath.toDegrees(1.0)                -> 57.29577951308232
System.out.println("StrictMath.toDegrees(0.0)                -> " + StrictMath.toDegrees(0.0));
// => StrictMath.toDegrees(0.0)                -> 0.0
System.out.println("StrictMath.toDegrees(Double.NaN)         -> " + StrictMath.toDegrees(Double.NaN));
// => StrictMath.toDegrees(Double.NaN)         -> NaN
```
<!-- /doctest -->

**换算并不精确**

<!-- doctest java/lang/StrictMath/StrictMathLogTrigDemo.java#toDegrees-roundtrip -->
```java
System.out.println("cos(toRadians(90.0)) -> " + StrictMath.cos(StrictMath.toRadians(90.0)));
// => cos(toRadians(90.0)) -> 6.123233995736766E-17
System.out.println("toRadians(toDegrees(1.0)) -> " + StrictMath.toRadians(StrictMath.toDegrees(1.0)));
// => toRadians(toDegrees(1.0)) -> 1.0
System.out.println("StrictMath.toDegrees(StrictMath.toRadians(180.0)) -> " + StrictMath.toDegrees(StrictMath.toRadians(180.0)));
// => StrictMath.toDegrees(StrictMath.toRadians(180.0)) -> 180.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#toDegrees}}

## 参见

- {{Jref java.lang.StrictMath#toRadians}} —— 把度换算成弧度
- {{Jref java.lang.StrictMath#cos}} —— 余弦，接受弧度
- {{Jref java.lang.StrictMath#PI}} —— 圆周率常量
- [`StrictMath`](../index.md) —— 这个类型的全部成员
