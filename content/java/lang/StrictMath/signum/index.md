---
title: signum()
compat: java.lang.StrictMath#signum
generated: true
---

# signum()

`StrictMath` 的 `signum` 是静态方法，接收 1 个参数，返回 `double`，共 2 个重载。

```java
public static double signum(double)
public static float signum(float)
```

> 规范原文：Returns the signum function of the argument; zero if the argument is zero, 1.0 if the argument is greater than zero, -1.0 if the argument is less than zero. Special Cases: &lt;ul&gt; &lt;li&gt; If the argument is NaN, then the result is NaN. &lt;li&gt; If the argument is positive zero or negative zero, then the result is the same as the argument. &lt;/ul&gt;

> 其余重载：Returns the signum function of the argument; zero if the argument is zero, 1.0f if the argument is greater than zero, -1.0f if the argument is less than zero. Special Cases: &lt;ul&gt; &lt;li&gt; If the argument is NaN, then the result is NaN. &lt;li&gt; If the argument is positive zero or negative…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>d</code></dt>
<dd>the floating-point value whose signum is to be returned</dd>
<dt><code>f</code></dt>
<dd>the floating-point value whose signum is to be returned</dd>
</dl>

## 返回值

the signum function of the argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#signum-double, java.lang.StrictMath#signum-float}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员