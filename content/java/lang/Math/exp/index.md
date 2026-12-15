---
title: exp()
compat: java.lang.Math#exp
generated: true
---

# exp()

`Math` 的 `exp` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double exp(double exponent)
```

> 规范原文：Returns Euler's number e raised to the power of a double value. Special cases: &lt;ul&gt;&lt;li&gt;If the argument is NaN, the result is NaN. &lt;li&gt;If the argument is positive infinity, then the result is positive infinity. &lt;li&gt;If the argument is negative infinity, then the result is positive zero.&lt;/ul&gt; The computed result must be within 1 ulp of the exact result. Results must be s…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>exponent</code></dt>
<dd>the exponent to raise e to</dd>
</dl>

## 返回值

the value e&lt;sup&gt;a&lt;/sup&gt;, where e is the base of the natural logarithms

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#exp}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员