---
title: cbrt()
compat: java.lang.Math#cbrt
generated: true
---

# cbrt()

`Math` 的 `cbrt` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double cbrt(double value)
```

> 规范原文：Returns the cube root of a double value. For positive finite x, cbrt(-x) == -cbrt(x); that is, the cube root of a negative value is the negative of the cube root of that value's magnitude. Special cases: &lt;ul&gt; &lt;li&gt;If the argument is NaN, then the result is NaN. &lt;li&gt;If the argument is infinite, then the result is an infinity with the same sign as the argument. &lt;li&gt;If the argu…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a value</dd>
</dl>

## 返回值

the cube root of a

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#cbrt}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员