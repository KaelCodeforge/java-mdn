---
title: nextGaussian()
compat: java.util.Random#nextGaussian
generated: true
---

# nextGaussian()

`Random` 的 `nextGaussian` 是实例方法，不接收参数，返回 `double`。

```java
public double nextGaussian()
```

> 规范原文：Returns the next pseudorandom, Gaussian ("normally") distributed double value with mean 0.0 and standard deviation 1.0 from this random number generator's sequence. The general contract of nextGaussian is that one double value, chosen from (approximately) the usual normal distribution with mean 0.0 and standard deviation 1.0, is pseudorandomly generated and returned. The method nextGaussian is imp…

## 返回值

the next pseudorandom, Gaussian ("normally") distributed double value with mean 0.0 and standard deviation 1.0 from this random number generator's sequence

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#nextGaussian}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员