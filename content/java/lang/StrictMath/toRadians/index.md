---
title: toRadians()
compat: java.lang.StrictMath#toRadians
generated: true
---

# toRadians()

`StrictMath` 的 `toRadians` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double toRadians(double value)
```

> 规范原文：Returns the arc tangent of a value; the returned angle is in the range -pi/2 through pi/2. Special cases: &lt;ul&gt;&lt;li&gt;If the argument is NaN, then the result is NaN. &lt;li&gt;If the argument is zero, then the result is a zero with the same sign as the argument.&lt;/ul&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value whose arc tangent is to be returned</dd>
</dl>

## 返回值

the arc tangent of the argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#toRadians}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员