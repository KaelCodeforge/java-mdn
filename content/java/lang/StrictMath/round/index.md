---
title: round()
compat: java.lang.StrictMath#round
generated: true
---

# round()

`StrictMath` 的 `round` 是静态方法，接收 1 个参数，返回 `long`，共 2 个重载。

```java
public static long round(double value)
public static int round(float value)
```

> 规范原文：Returns the closest long to the argument, with ties rounding to positive infinity. Special cases: &lt;ul&gt;&lt;li&gt;If the argument is NaN, the result is 0. &lt;li&gt;If the argument is negative infinity or any value less than or equal to the value of Long.MIN_VALUE, the result is equal to the value of Long.MIN_VALUE. &lt;li&gt;If the argument is positive infinity or any value greater than or eq…

> 其余重载：Returns the closest int to the argument, with ties rounding to positive infinity. Special cases: &lt;ul&gt;&lt;li&gt;If the argument is NaN, the result is 0. &lt;li&gt;If the argument is negative infinity or any value less than or equal to the value of Integer.MIN_VALUE, the result is equal to the v…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a floating-point value to be rounded to a long</dd>
</dl>

## 返回值

- the value of the argument rounded to the nearest long value
- the value of the argument rounded to the nearest int value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#round-double, java.lang.StrictMath#round-float}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员