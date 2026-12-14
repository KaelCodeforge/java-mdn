---
title: nextLong()
compat: java.util.Random#nextLong
generated: true
---

# nextLong()

`Random` 的 `nextLong` 是实例方法，不接收参数，返回 `long`。

```java
public long nextLong()
```

> 规范原文：Returns the next pseudorandom, uniformly distributed long value from this random number generator's sequence. The general contract of nextLong is that one long value is pseudorandomly generated and returned. The method nextLong is implemented by class Random as if by: &lt;pre&gt; public long nextLong() { return ((long)next(32) &lt;&lt; 32) + next(32); }&lt;/pre&gt; Because class Random uses a seed…

## 返回值

the next pseudorandom, uniformly distributed long value from this random number generator's sequence

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#nextLong}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员