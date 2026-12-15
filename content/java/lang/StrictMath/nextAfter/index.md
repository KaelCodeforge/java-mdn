---
title: nextAfter()
compat: java.lang.StrictMath#nextAfter
generated: true
---

# nextAfter()

`StrictMath` 的 `nextAfter` 是静态方法，接收 2 个参数，返回 `double`，共 2 个重载。

```java
public static double nextAfter(double start, double direction)
public static float nextAfter(float start, double direction)
```

> 规范原文：Returns the floating-point number adjacent to the first argument in the direction of the second argument. If both arguments compare as equal the second argument is returned. Special cases: &lt;ul&gt; &lt;li&gt; If either argument is a NaN, then NaN is returned. &lt;li&gt; If both arguments are signed zeros, direction is returned unchanged (as implied by the requirement of returning the second argu…

> 其余重载：Returns the floating-point number adjacent to the first argument in the direction of the second argument. If both arguments compare as equal a value equivalent to the second argument is returned. Special cases: &lt;ul&gt; &lt;li&gt; If either argument is a NaN, then NaN is returned. &lt;li&gt; If bo…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>start</code></dt>
<dd>starting floating-point value</dd>
<dt><code>direction</code></dt>
<dd>value indicating which of start's neighbors or start should be returned</dd>
</dl>

## 返回值

The floating-point number adjacent to start in the direction of direction

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#nextAfter-double-double, java.lang.StrictMath#nextAfter-float-double}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员