---
title: max()
compat: java.lang.StrictMath#max
generated: true
---

# max()

`StrictMath` 的 `max` 是静态方法，接收 2 个参数，返回 `double`，共 4 个重载。

```java
public static double max(double value, double other)
public static float max(float value, float other)
public static int max(int value, int other)
public static long max(long value, long other)
```

> 规范原文：Returns the greater of two double values. That is, the result is the argument closer to positive infinity. If the arguments have the same value, the result is that same value. If either value is NaN, then the result is NaN. Unlike the numerical comparison operators, this method considers negative zero to be strictly smaller than positive zero. If one argument is positive zero and the other negativ…

> 其余重载：Returns the greater of two float values. That is, the result is the argument closer to positive infinity. If the arguments have the same value, the result is that same value. If either value is NaN, then the result is NaN. Unlike the numerical comparison operators, this method considers negative zer…

> 其余重载：Returns the greater of two int values. That is, the result is the argument closer to the value of Integer#MAX_VALUE. If the arguments have the same value, the result is that same value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>an argument</dd>
<dt><code>other</code></dt>
<dd>another argument</dd>
</dl>

## 返回值

the larger of a and b

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#max-double-double, java.lang.StrictMath#max-float-float, java.lang.StrictMath#max-int-int, java.lang.StrictMath#max-long-long}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员