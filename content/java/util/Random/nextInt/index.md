---
title: nextInt()
compat: java.util.Random#nextInt
generated: true
---

# nextInt()

`Random` 的 `nextInt` 是实例方法，不接收参数，返回 `int`，共 2 个重载。

```java
public int nextInt()
public int nextInt(int bound)
```

> 规范原文：Returns the next pseudorandom, uniformly distributed int value from this random number generator's sequence. The general contract of nextInt is that one int value is pseudorandomly generated and returned. All 2&lt;sup&gt;32&lt;/sup&gt; possible int values are produced with (approximately) equal probability. The method nextInt is implemented by class Random as if by: &lt;pre&gt; public int nextInt(…

> 其余重载：Returns a pseudorandom, uniformly distributed int value between 0 (inclusive) and the specified value (exclusive), drawn from this random number generator's sequence. The general contract of nextInt is that one int value in the specified range is pseudorandomly generated and returned. All bound poss…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>bound</code></dt>
<dd>the upper bound (exclusive). Must be positive</dd>
</dl>

## 返回值

- the next pseudorandom, uniformly distributed int value from this random number generator's sequence
- the next pseudorandom, uniformly distributed int value between zero (inclusive) and bound (exclusive) from this random number generator's sequence

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if bound is not positive | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#nextInt, java.util.Random#nextInt-int}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员