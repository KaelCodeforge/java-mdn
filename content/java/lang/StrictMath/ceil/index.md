---
title: ceil()
compat: java.lang.StrictMath#ceil
generated: true
---

# ceil()

`StrictMath` 的 `ceil` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double ceil(double value)
```

> 规范原文：Returns the smallest (closest to negative infinity) double value that is greater than or equal to the argument and is equal to a mathematical integer. Special cases: &lt;ul&gt;&lt;li&gt;If the argument value is already equal to a mathematical integer, then the result is the same as the argument. &lt;li&gt;If the argument is NaN or an infinity or positive zero or negative zero, then the result is t…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a value</dd>
</dl>

## 返回值

the smallest (closest to negative infinity) floating-point value that is greater than or equal to the argument and is equal to a mathematical integer

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#ceil}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员