---
title: atan2()
compat: java.lang.Math#atan2
generated: true
---

# atan2()

`Math` 的 `atan2` 是静态方法，接收 2 个参数，返回 `double`。

```java
public static double atan2(double yCoordinate, double xCoordinate)
```

> 规范原文：Returns the angle theta from the conversion of rectangular coordinates (x, y) to polar coordinates (r, theta). This method computes the phase theta by computing an arc tangent of y/x in the range of -pi to pi. Special cases: &lt;ul&gt;&lt;li&gt;If either argument is NaN, then the result is NaN. &lt;li&gt;If the first argument is positive zero and the second argument is positive, or the first argum…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>yCoordinate</code></dt>
<dd>the ordinate coordinate</dd>
<dt><code>xCoordinate</code></dt>
<dd>the abscissa coordinate</dd>
</dl>

## 返回值

the theta component of the point (r, theta) in polar coordinates that corresponds to the point (x, y) in Cartesian coordinates

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#atan2}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员