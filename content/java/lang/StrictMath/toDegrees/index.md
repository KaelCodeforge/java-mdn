---
title: toDegrees()
compat: java.lang.StrictMath#toDegrees
generated: true
---

# toDegrees()

`StrictMath` 的 `toDegrees` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double toDegrees(double angleRadians)
```

> 规范原文：Converts an angle measured in radians to an approximately equivalent angle measured in degrees. The conversion from radians to degrees is generally inexact; users should not expect cos(toRadians(90.0)) to exactly equal 0.0

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>angleRadians</code></dt>
<dd>an angle, in radians</dd>
</dl>

## 返回值

the measurement of the angle angrad in degrees

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#toDegrees}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员