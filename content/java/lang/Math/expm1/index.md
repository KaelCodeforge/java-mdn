---
title: expm1()
compat: java.lang.Math#expm1
generated: true
---

# expm1()

`Math` 的 `expm1` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double expm1(double exponent)
```

> 规范原文：Returns e&lt;sup&gt;x&lt;/sup&gt; -1. Note that for values of x near 0, the exact sum of expm1(x) + 1 is much closer to the true result of e&lt;sup&gt;x&lt;/sup&gt; than exp(x). Special cases: &lt;ul&gt; &lt;li&gt;If the argument is NaN, the result is NaN. &lt;li&gt;If the argument is positive infinity, then the result is positive infinity. &lt;li&gt;If the argument is negative infinity, then the…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>exponent</code></dt>
<dd>the exponent to raise e to in the computation of e&lt;sup&gt;x&lt;/sup&gt; -1</dd>
</dl>

## 返回值

the value e&lt;sup&gt;x&lt;/sup&gt; - 1

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#expm1}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员