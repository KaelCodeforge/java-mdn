---
title: floorMod()
compat: java.lang.Math#floorMod
generated: true
---

# floorMod()

`Math` 的 `floorMod` 是静态方法，接收 2 个参数，共 2 个重载。

```java
public static int floorMod(int dividend, int divisor)
public static long floorMod(long dividend, long divisor)
```

> 规范原文：Returns the floor modulus of the int arguments. The floor modulus is x - (floorDiv(x, y) * y), has the same sign as the divisor y, and is in the range of -abs(y) &lt; r &lt; +abs(y). The relationship between floorDiv and floorMod is such that: &lt;ul&gt; &lt;li&gt;floorDiv(x, y) * y + floorMod(x, y) == x &lt;/ul&gt; The difference in values between floorMod and the % operator is due to the differe…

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

{{Compat java.lang.Math#floorMod-int-int, java.lang.Math#floorMod-long-long}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员