---
title: nextBoolean()
compat: java.util.Random#nextBoolean
generated: true
---

# nextBoolean()

`Random` 的 `nextBoolean` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean nextBoolean()
```

> 规范原文：Returns the next pseudorandom, uniformly distributed boolean value from this random number generator's sequence. The general contract of nextBoolean is that one boolean value is pseudorandomly generated and returned. The values true and false are produced with (approximately) equal probability. The method nextBoolean is implemented by class Random as if by: &lt;pre&gt; public boolean nextBoolean()…

## 返回值

the next pseudorandom, uniformly distributed boolean value from this random number generator's sequence

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#nextBoolean}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员