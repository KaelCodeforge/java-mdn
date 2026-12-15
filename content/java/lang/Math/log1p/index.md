---
title: log1p()
compat: java.lang.Math#log1p
generated: true
---

# log1p()

`Math` 的 `log1p` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double log1p(double value)
```

> 规范原文：Returns the natural logarithm of the sum of the argument and 1. Note that for small values x, the result of log1p(x) is much closer to the true result of ln(1 + x) than the floating-point evaluation of log(1.0+x). Special cases: &lt;ul&gt; &lt;li&gt;If the argument is NaN or less than -1, then the result is NaN. &lt;li&gt;If the argument is positive infinity, then the result is positive infinity.…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a value</dd>
</dl>

## 返回值

the value ln(x + 1), the natural log of x + 1

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#log1p}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员