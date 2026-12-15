---
title: floorMod()
compat: java.lang.StrictMath#floorMod
generated: true
---

# floorMod()

`StrictMath` 的 `floorMod` 是静态方法，接收 2 个参数，共 2 个重载。

```java
public static int floorMod(int dividend, int divisor)
public static long floorMod(long dividend, long divisor)
```

> 规范原文：Returns the floor modulus of the int arguments. The floor modulus is x - (floorDiv(x, y) * y), has the same sign as the divisor y, and is in the range of -abs(y) &lt; r &lt; +abs(y). The relationship between floorDiv and floorMod is such that: &lt;ul&gt; &lt;li&gt;floorDiv(x, y) * y + floorMod(x, y) == x &lt;/ul&gt; See Math.floorMod for examples and a comparison to the % operator

> 其余重载：Returns the floor modulus of the long arguments. The floor modulus is x - (floorDiv(x, y) * y), has the same sign as the divisor y, and is in the range of -abs(y) &lt; r &lt; +abs(y). The relationship between floorDiv and floorMod is such that: &lt;ul&gt; &lt;li&gt;floorDiv(x, y) * y + floorMod(x, y…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>the dividend</dd>
<dt><code>divisor</code></dt>
<dd>the divisor</dd>
</dl>

## 返回值

the floor modulus x - (floorDiv(x, y) * y)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the divisor y is zero | `ArithmeticException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#floorMod-int-int, java.lang.StrictMath#floorMod-long-long}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员