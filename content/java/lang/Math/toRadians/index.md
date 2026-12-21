---
title: toRadians()
compat: java.lang.Math#toRadians
---

# toRadians()

```java
public static double toRadians(double angleDegrees)
```

## 描述

`Math.toRadians(double)` 把以度计量的角度换算成近似等价的、以弧度计量的角度。

三角函数（`sin`、`cos`、`tan` 等）的参数都以弧度为单位，日常说的「90 度」先过一遍 `toRadians` 再交给它们。从度到弧度的换算通常是不精确的，结果只是近似值。

## 参数

<dl class="api-list">
<dt><code>angleDegrees</code></dt>
<dd>以度表示的角度。</dd>
</dl>

## 返回值

角度 `angleDegrees` 换算成弧度后的度量值，类型 `double`。`180.0` 换算为 `Math.PI`。换算在浮点上有舍入误差，例如 `Math.cos(Math.toRadians(90.0))` 并不精确等于 `0.0`。

## 示例

<!-- doctest java/lang/Math/MathJob017.java#toRadians-basic -->
```java
System.out.println("toRadians(180.0) == Math.PI: " + (Math.toRadians(180.0) == Math.PI));
// => toRadians(180.0) == Math.PI: true
System.out.println("toRadians(90.0)  == Math.PI / 2: " + (Math.toRadians(90.0) == Math.PI / 2));
// => toRadians(90.0)  == Math.PI / 2: true
System.out.println("toRadians(360.0) == 2 * Math.PI: " + (Math.toRadians(360.0) == 2 * Math.PI));
// => toRadians(360.0) == 2 * Math.PI: true
System.out.println("toRadians(0.0)  = " + Math.toRadians(0.0));
// => toRadians(0.0)  = 0.0
System.out.println("toRadians(-45.0) 约 " + (Math.round(Math.toRadians(-45.0) * 10000) / 10000.0));
// => toRadians(-45.0) 约 -0.7854
System.out.println("cos(toRadians(90.0)) 精确等于 0.0? " + (Math.cos(Math.toRadians(90.0)) == 0.0));
// => cos(toRadians(90.0)) 精确等于 0.0? false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#toRadians}}

## 参见

- {{Jref java.lang.Math#toDegrees}} —— 反方向换算：弧度到度
- {{Jref java.lang.Math#PI}} —— 圆周率常量，`toRadians(180.0)` 的结果
- {{Jref java.lang.Math#cos}} —— 以弧度为参数的三角函数
- [`Math`](../index.md) —— 这个类型的全部成员
