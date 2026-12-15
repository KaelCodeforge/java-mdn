---
title: log10()
compat: java.lang.Math#log10
generated: true
---

# log10()

`Math` 的 `log10` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double log10(double value)
```

> 规范原文：Returns the base 10 logarithm of a double value. Special cases: &lt;ul&gt;&lt;li&gt;If the argument is NaN or less than zero, then the result is NaN. &lt;li&gt;If the argument is positive infinity, then the result is positive infinity. &lt;li&gt;If the argument is positive zero or negative zero, then the result is negative infinity. &lt;li&gt; If the argument is equal to 10&lt;sup&gt;n&lt;/sup&gt…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a value</dd>
</dl>

## 返回值

the base 10 logarithm of a

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#log10}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员