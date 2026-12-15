---
title: hypot()
compat: java.lang.Math#hypot
generated: true
---

# hypot()

`Math` 的 `hypot` 是静态方法，接收 2 个参数，返回 `double`。

```java
public static double hypot(double value, double other)
```

> 规范原文：Returns sqrt(x&lt;sup&gt;2&lt;/sup&gt; +y&lt;sup&gt;2&lt;/sup&gt;) without intermediate overflow or underflow. Special cases: &lt;ul&gt; &lt;li&gt; If either argument is infinite, then the result is positive infinity. &lt;li&gt; If either argument is NaN and neither argument is infinite, then the result is NaN. &lt;/ul&gt; The computed result must be within 1 ulp of the exact result. If one parame…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a value</dd>
<dt><code>other</code></dt>
<dd>a value</dd>
</dl>

## 返回值

sqrt(x&lt;sup&gt;2&lt;/sup&gt; +y&lt;sup&gt;2&lt;/sup&gt;) without intermediate overflow or underflow

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#hypot}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员