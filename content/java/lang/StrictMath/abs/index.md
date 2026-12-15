---
title: abs()
compat: java.lang.StrictMath#abs
generated: true
---

# abs()

`StrictMath` 的 `abs` 是静态方法，接收 1 个参数，返回 `double`，共 4 个重载。

```java
public static double abs(double value)
public static float abs(float value)
public static int abs(int value)
public static long abs(long value)
```

> 规范原文：Returns the absolute value of a double value. If the argument is not negative, the argument is returned. If the argument is negative, the negation of the argument is returned. Special cases: &lt;ul&gt;&lt;li&gt;If the argument is positive zero or negative zero, the result is positive zero. &lt;li&gt;If the argument is infinite, the result is positive infinity. &lt;li&gt;If the argument is NaN, the…

> 其余重载：Returns the absolute value of a float value. If the argument is not negative, the argument is returned. If the argument is negative, the negation of the argument is returned. Special cases: &lt;ul&gt;&lt;li&gt;If the argument is positive zero or negative zero, the result is positive zero. &lt;li&gt…

> 其余重载：Returns the absolute value of an int value. If the argument is not negative, the argument is returned. If the argument is negative, the negation of the argument is returned. Note that if the argument is equal to the value of Integer#MIN_VALUE, the most negative representable int value, the result is…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the argument whose absolute value is to be determined</dd>
</dl>

## 返回值

the absolute value of the argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#abs-double, java.lang.StrictMath#abs-float, java.lang.StrictMath#abs-int, java.lang.StrictMath#abs-long}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#acos}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员