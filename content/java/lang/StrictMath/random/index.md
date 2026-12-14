---
title: random()
compat: java.lang.StrictMath#random
generated: true
---

# random()

`StrictMath` 的 `random` 是静态方法，不接收参数，返回 `double`。

```java
public static double random()
```

> 规范原文：Returns a double value with a positive sign, greater than or equal to 0.0 and less than 1.0. Returned values are chosen pseudorandomly with (approximately) uniform distribution from that range. When this method is first called, it creates a single new pseudorandom-number generator, exactly as if by the expression &lt;blockquote&gt;new java.util.Random()&lt;/blockquote&gt; This new pseudorandom-num…

## 返回值

a pseudorandom double greater than or equal to 0.0 and less than 1.0

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#random}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员