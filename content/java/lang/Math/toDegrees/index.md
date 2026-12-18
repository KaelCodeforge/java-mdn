---
title: toDegrees()
compat: java.lang.Math#toDegrees
---

# toDegrees()

```java
public static double toDegrees(double angleRadians)
```

## 描述

`Math.toDegrees(double)` 把以弧度计量的角度换算成近似等价的、以度计量的角度。

从弧度到度的换算通常是不精确的：不要指望 `Math.cos(Math.toRadians(90.0))` 恰好等于 `0.0`。需要比较时留出误差范围，或改用 `Math.toDegrees` / `Math.toRadians` 的方向判断。

## 参数

<dl class="api-list">
<dt><code>angleRadians</code></dt>
<dd>以弧度表示的角度。</dd>
</dl>

## 返回值

角度 `angleRadians` 换算成度后的度量值，类型 `double`。`Math.PI` 换算为 `180.0`。换算在浮点上有舍入误差，结果只是近似值。

## 示例

<!-- doctest java/lang/Math/MathJob017.java#toDegrees-basic -->
```java
System.out.println("toDegrees(Math.PI) = " + Math.toDegrees(Math.PI));
// => toDegrees(Math.PI) = 180.0
System.out.println("toDegrees(Math.PI / 2) = " + Math.toDegrees(Math.PI / 2));
// => toDegrees(Math.PI / 2) = 90.0
System.out.println("toDegrees(Math.PI / 6) 约 " + (Math.round(Math.toDegrees(Math.PI / 6) * 10000) / 10000.0));
// => toDegrees(Math.PI / 6) 约 30.0
System.out.println("toDegrees(0.0) = " + Math.toDegrees(0.0));
// => toDegrees(0.0) = 0.0
System.out.println("toDegrees(toRadians(37.5)) 约 " + (Math.round(Math.toDegrees(Math.toRadians(37.5)) * 10000) / 10000.0));
// => toDegrees(toRadians(37.5)) 约 37.5
System.out.println("cos(toRadians(90.0)) 精确等于 0.0? " + (Math.cos(Math.toRadians(90.0)) == 0.0));
// => cos(toRadians(90.0)) 精确等于 0.0? false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#toDegrees}}

## 参见

- {{Jref java.lang.Math#toRadians}} —— 反方向换算：度到弧度
- {{Jref java.lang.Math#PI}} —— 弧度的 π 常量，`Math.PI` 弧度就是 180 度
- [`Math`](../index.md) —— 这个类型的全部成员
