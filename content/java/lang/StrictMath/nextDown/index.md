---
title: nextDown()
compat: java.lang.StrictMath#nextDown
generated: true
---

# nextDown()

`StrictMath` 的 `nextDown` 是静态方法，接收 1 个参数，返回 `double`，共 2 个重载。

```java
public static double nextDown(double)
public static float nextDown(float)
```

> 规范原文：Returns the floating-point value adjacent to d in the direction of negative infinity. This method is semantically equivalent to nextAfter(d, Double.NEGATIVE_INFINITY); however, a nextDown implementation may run faster than its equivalent nextAfter call. Special Cases: &lt;ul&gt; &lt;li&gt; If the argument is NaN, the result is NaN. &lt;li&gt; If the argument is negative infinity, the result is neg…

> 其余重载：Returns the floating-point value adjacent to f in the direction of negative infinity. This method is semantically equivalent to nextAfter(f, Float.NEGATIVE_INFINITY); however, a nextDown implementation may run faster than its equivalent nextAfter call. Special Cases: &lt;ul&gt; &lt;li&gt; If the arg…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>d</code></dt>
<dd>starting floating-point value</dd>
<dt><code>f</code></dt>
<dd>starting floating-point value</dd>
</dl>

## 返回值

The adjacent floating-point value closer to negative infinity

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#nextDown-double, java.lang.StrictMath#nextDown-float}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员