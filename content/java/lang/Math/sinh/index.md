---
title: sinh()
compat: java.lang.Math#sinh
generated: true
---

# sinh()

`Math` 的 `sinh` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double sinh(double value)
```

> 规范原文：Returns the hyperbolic sine of a double value. The hyperbolic sine of x is defined to be (e&lt;sup&gt;x&lt;/sup&gt; - e&lt;sup&gt;-x&lt;/sup&gt;)/2 where e is number. Special cases: &lt;ul&gt; &lt;li&gt;If the argument is NaN, then the result is NaN. &lt;li&gt;If the argument is infinite, then the result is an infinity with the same sign as the argument. &lt;li&gt;If the argument is zero, then the…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>The number whose hyperbolic sine is to be returned</dd>
</dl>

## 返回值

The hyperbolic sine of x

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#sinh}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员