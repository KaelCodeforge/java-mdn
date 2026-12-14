---
title: getExponent()
compat: java.lang.StrictMath#getExponent
generated: true
---

# getExponent()

`StrictMath` 的 `getExponent` 是静态方法，接收 1 个参数，返回 `int`，共 2 个重载。

```java
public static int getExponent(double)
public static int getExponent(float)
```

> 规范原文：Returns the unbiased exponent used in the representation of a double. Special cases: &lt;ul&gt; &lt;li&gt;If the argument is NaN or infinite, then the result is Double#MAX_EXPONENT + 1. &lt;li&gt;If the argument is zero or subnormal, then the result is Double#MIN_EXPONENT -1. &lt;/ul&gt;

> 其余重载：Returns the unbiased exponent used in the representation of a float. Special cases: &lt;ul&gt; &lt;li&gt;If the argument is NaN or infinite, then the result is Float#MAX_EXPONENT + 1. &lt;li&gt;If the argument is zero or subnormal, then the result is Float#MIN_EXPONENT -1. &lt;/ul&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>d</code></dt>
<dd>a double value</dd>
<dt><code>f</code></dt>
<dd>a float value</dd>
</dl>

## 返回值

the unbiased exponent of the argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#getExponent-double, java.lang.StrictMath#getExponent-float}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员