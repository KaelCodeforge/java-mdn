---
title: nextDouble()
compat: java.util.Random#nextDouble
generated: true
---

# nextDouble()

`Random` 的 `nextDouble` 是实例方法，不接收参数，返回 `double`。

```java
public double nextDouble()
```

> 规范原文：Returns the next pseudorandom, uniformly distributed double value between 0.0 and 1.0 from this random number generator's sequence. The general contract of nextDouble is that one double value, chosen (approximately) uniformly from the range 0.0d (inclusive) to 1.0d (exclusive), is pseudorandomly generated and returned. The method nextDouble is implemented by class Random as if by: &lt;pre&gt; publ…

## 返回值

the next pseudorandom, uniformly distributed double value between 0.0 and 1.0 from this random number generator's sequence

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#nextDouble}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员