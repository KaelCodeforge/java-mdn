---
title: scalb()
compat: java.lang.StrictMath#scalb
generated: true
---

# scalb()

`StrictMath` 的 `scalb` 是静态方法，接收 2 个参数，返回 `double`，共 2 个重载。

```java
public static double scalb(double, int)
public static float scalb(float, int)
```

> 规范原文：Returns d 2&lt;sup&gt;scaleFactor&lt;/sup&gt; rounded as if performed by a single correctly rounded floating-point multiply to a member of the double value set. See the Java Language Specification for a discussion of floating-point value sets. If the exponent of the result is between Double#MIN_EXPONENT and Double#MAX_EXPONENT, the answer is calculated exactly. If the exponent of the result would…

> 其余重载：Returns f 2&lt;sup&gt;scaleFactor&lt;/sup&gt; rounded as if performed by a single correctly rounded floating-point multiply to a member of the float value set. See the Java Language Specification for a discussion of floating-point value sets. If the exponent of the result is between Float#MIN_EXPONE…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>d</code></dt>
<dd>number to be scaled by a power of two</dd>
<dt><code>scaleFactor</code></dt>
<dd>power of 2 used to scale d</dd>
<dt><code>f</code></dt>
<dd>number to be scaled by a power of two</dd>
</dl>

## 返回值

- d 2&lt;sup&gt;scaleFactor&lt;/sup&gt;
- f 2&lt;sup&gt;scaleFactor&lt;/sup&gt;

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#scalb-double-int, java.lang.StrictMath#scalb-float-int}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员