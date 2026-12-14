---
title: nextFloat()
compat: java.util.Random#nextFloat
generated: true
---

# nextFloat()

`Random` 的 `nextFloat` 是实例方法，不接收参数，返回 `float`。

```java
public float nextFloat()
```

> 规范原文：Returns the next pseudorandom, uniformly distributed float value between 0.0 and 1.0 from this random number generator's sequence. The general contract of nextFloat is that one float value, chosen (approximately) uniformly from the range 0.0f (inclusive) to 1.0f (exclusive), is pseudorandomly generated and returned. All 2&lt;sup&gt;24&lt;/sup&gt; possible float values of the form m x 2&lt;sup&gt;-…

## 返回值

the next pseudorandom, uniformly distributed float value between 0.0 and 1.0 from this random number generator's sequence

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#nextFloat}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员