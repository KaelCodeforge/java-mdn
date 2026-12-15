---
title: pow()
compat: java.lang.Math#pow
generated: true
---

# pow()

`Math` 的 `pow` 是静态方法，接收 2 个参数，返回 `double`。

```java
public static double pow(double value, double exponent)
```

> 规范原文：Returns the value of the first argument raised to the power of the second argument. Special cases: &lt;ul&gt;&lt;li&gt;If the second argument is positive or negative zero, then the result is 1.0. &lt;li&gt;If the second argument is 1.0, then the result is the same as the first argument. &lt;li&gt;If the second argument is NaN, then the result is NaN. &lt;li&gt;If the first argument is NaN and the…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the base</dd>
<dt><code>exponent</code></dt>
<dd>the exponent</dd>
</dl>

## 返回值

the value a&lt;sup&gt;b&lt;/sup&gt;

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#pow}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员