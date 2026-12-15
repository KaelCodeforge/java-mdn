---
title: acos()
compat: java.lang.Math#acos
generated: true
---

# acos()

`Math` 的 `acos` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double acos(double value)
```

> 规范原文：Returns the arc cosine of a value; the returned angle is in the range 0.0 through pi. Special case: &lt;ul&gt;&lt;li&gt;If the argument is NaN or its absolute value is greater than 1, then the result is NaN.&lt;/ul&gt; The computed result must be within 1 ulp of the exact result. Results must be semi-monotonic

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value whose arc cosine is to be returned</dd>
</dl>

## 返回值

the arc cosine of the argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#acos}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员