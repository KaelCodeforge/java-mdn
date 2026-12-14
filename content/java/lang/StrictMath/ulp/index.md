---
title: ulp()
compat: java.lang.StrictMath#ulp
generated: true
---

# ulp()

`StrictMath` 的 `ulp` 是静态方法，接收 1 个参数，返回 `double`，共 2 个重载。

```java
public static double ulp(double)
public static float ulp(float)
```

> 规范原文：Returns the size of an ulp of the argument. An ulp, unit in the last place, of a double value is the positive distance between this floating-point value and the double value next larger in magnitude. Note that for non-NaN x, ulp(-x) == ulp(x). Special Cases: &lt;ul&gt; &lt;li&gt; If the argument is NaN, then the result is NaN. &lt;li&gt; If the argument is positive or negative infinity, then the r…

> 其余重载：Returns the size of an ulp of the argument. An ulp, unit in the last place, of a float value is the positive distance between this floating-point value and the float value next larger in magnitude. Note that for non-NaN x, ulp(-x) == ulp(x). Special Cases: &lt;ul&gt; &lt;li&gt; If the argument is Na…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>d</code></dt>
<dd>the floating-point value whose ulp is to be returned</dd>
<dt><code>f</code></dt>
<dd>the floating-point value whose ulp is to be returned</dd>
</dl>

## 返回值

the size of an ulp of the argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#ulp-double, java.lang.StrictMath#ulp-float}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员