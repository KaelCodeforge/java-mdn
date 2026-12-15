---
title: min()
compat: java.lang.StrictMath#min
generated: true
---

# min()

`StrictMath` 的 `min` 是静态方法，接收 2 个参数，返回 `double`，共 4 个重载。

```java
public static double min(double value, double other)
public static float min(float value, float other)
public static int min(int value, int other)
public static long min(long value, long other)
```

> 规范原文：Returns the smaller of two double values. That is, the result is the value closer to negative infinity. If the arguments have the same value, the result is that same value. If either value is NaN, then the result is NaN. Unlike the numerical comparison operators, this method considers negative zero to be strictly smaller than positive zero. If one argument is positive zero and the other is negativ…

> 其余重载：Returns the smaller of two float values. That is, the result is the value closer to negative infinity. If the arguments have the same value, the result is that same value. If either value is NaN, then the result is NaN. Unlike the numerical comparison operators, this method considers negative zero t…

> 其余重载：Returns the smaller of two int values. That is, the result the argument closer to the value of Integer#MIN_VALUE. If the arguments have the same value, the result is that same value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>an argument</dd>
<dt><code>other</code></dt>
<dd>another argument</dd>
</dl>

## 返回值

the smaller of a and b

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#min-double-double, java.lang.StrictMath#min-float-float, java.lang.StrictMath#min-int-int, java.lang.StrictMath#min-long-long}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员