---
title: tanh()
compat: java.lang.Math#tanh
generated: true
---

# tanh()

`Math` 的 `tanh` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double tanh(double value)
```

> 规范原文：Returns the hyperbolic tangent of a double value. The hyperbolic tangent of x is defined to be (e&lt;sup&gt;x&lt;/sup&gt; - e&lt;sup&gt;-x&lt;/sup&gt;)/(e&lt;sup&gt;x&lt;/sup&gt; + e&lt;sup&gt;-x&lt;/sup&gt;), in other words, Math#sinh sinh(x)/cosh(x). Note that the absolute value of the exact tanh is always less than 1. Special cases: &lt;ul&gt; &lt;li&gt;If the argument is NaN, then the result i…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>The number whose hyperbolic tangent is to be returned</dd>
</dl>

## 返回值

The hyperbolic tangent of x

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#tanh}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员