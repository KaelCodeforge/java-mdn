---
title: cosh()
compat: java.lang.Math#cosh
generated: true
---

# cosh()

`Math` 的 `cosh` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double cosh(double value)
```

> 规范原文：Returns the hyperbolic cosine of a double value. The hyperbolic cosine of x is defined to be (e&lt;sup&gt;x&lt;/sup&gt; + e&lt;sup&gt;-x&lt;/sup&gt;)/2 where e is number. Special cases: &lt;ul&gt; &lt;li&gt;If the argument is NaN, then the result is NaN. &lt;li&gt;If the argument is infinite, then the result is positive infinity. &lt;li&gt;If the argument is zero, then the result is 1.0. &lt;/ul&g…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>The number whose hyperbolic cosine is to be returned</dd>
</dl>

## 返回值

The hyperbolic cosine of x

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#cosh}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员