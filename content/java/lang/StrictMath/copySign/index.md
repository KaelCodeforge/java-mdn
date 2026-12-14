---
title: copySign()
compat: java.lang.StrictMath#copySign
generated: true
---

# copySign()

`StrictMath` 的 `copySign` 是静态方法，接收 2 个参数，返回 `double`，共 2 个重载。

```java
public static double copySign(double, double)
public static float copySign(float, float)
```

> 规范原文：Returns the natural logarithm of the sum of the argument and 1. Note that for small values x, the result of log1p(x) is much closer to the true result of ln(1 + x) than the floating-point evaluation of log(1.0+x). Special cases: &lt;ul&gt; &lt;li&gt;If the argument is NaN or less than -1, then the result is NaN. &lt;li&gt;If the argument is positive infinity, then the result is positive infinity.…

> 其余重载：Returns the first floating-point argument with the sign of the second floating-point argument. For this method, a NaN sign argument is always treated as if it were positive

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>x</code></dt>
<dd>a value</dd>
<dt><code>magnitude</code></dt>
<dd>the parameter providing the magnitude of the result</dd>
<dt><code>sign</code></dt>
<dd>the parameter providing the sign of the result</dd>
</dl>

## 返回值

- the value ln(x + 1), the natural log of x + 1
- a value with the magnitude of magnitude and the sign of sign

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#copySign-double-double, java.lang.StrictMath#copySign-float-float}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员