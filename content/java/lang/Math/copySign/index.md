---
title: copySign()
compat: java.lang.Math#copySign
generated: true
---

# copySign()

`Math` 的 `copySign` 是静态方法，接收 2 个参数，返回 `double`，共 2 个重载。

```java
public static double copySign(double magnitude, double sign)
public static float copySign(float magnitude, float sign)
```

> 规范原文：Returns the first floating-point argument with the sign of the second floating-point argument. Note that unlike the StrictMath.copySign method, this method does not require NaN sign arguments to be treated as positive values; implementations are permitted to treat some NaN arguments as positive and other NaN arguments as negative to allow greater performance

> 其余重载：Returns the first floating-point argument with the sign of the second floating-point argument. Note that unlike the StrictMath.copySign method, this method does not require NaN sign arguments to be treated as positive values; implementations are permitted to treat some NaN arguments as positive and…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>magnitude</code></dt>
<dd>the parameter providing the magnitude of the result</dd>
<dt><code>sign</code></dt>
<dd>the parameter providing the sign of the result</dd>
</dl>

## 返回值

a value with the magnitude of magnitude and the sign of sign

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#copySign-double-double, java.lang.Math#copySign-float-float}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员