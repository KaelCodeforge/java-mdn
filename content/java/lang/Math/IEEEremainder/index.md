---
title: IEEEremainder()
compat: java.lang.Math#IEEEremainder
generated: true
---

# IEEEremainder()

`Math` 的 `IEEEremainder` 是静态方法，接收 2 个参数，返回 `double`。

```java
public static double IEEEremainder(double dividend, double divisor)
```

> 规范原文：Computes the remainder operation on two arguments as prescribed by the IEEE 754 standard. The remainder value is mathematically equal to f1 - f2 n, where n is the mathematical integer closest to the exact mathematical value of the quotient f1/f2, and if two mathematical integers are equally close to f1/f2, then n is the integer that is even. If the remainder is zero, its sign is the same as the si…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>the dividend</dd>
<dt><code>divisor</code></dt>
<dd>the divisor</dd>
</dl>

## 返回值

the remainder when f1 is divided by f2

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#IEEEremainder}}

## 参见

- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#acos}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员