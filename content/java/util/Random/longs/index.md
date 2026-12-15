---
title: longs()
compat: java.util.Random#longs
generated: true
---

# longs()

`Random` 的 `longs` 是实例方法，不接收参数，返回 `LongStream`，共 4 个重载。

```java
public LongStream longs()
public LongStream longs(long streamSize)
public LongStream longs(long randomNumberOrigin, long randomNumberBound)
public LongStream longs(long streamSize, long randomNumberOrigin, long randomNumberBound)
```

> 规范原文：Returns an effectively unlimited stream of pseudorandom long values. A pseudorandom long value is generated as if it's the result of calling the method #nextLong()

> 其余重载：Returns a stream producing the given streamSize number of pseudorandom long values. A pseudorandom long value is generated as if it's the result of calling the method #nextLong()

> 其余重载：Returns an effectively unlimited stream of pseudorandom long values, each conforming to the given origin (inclusive) and bound (exclusive). A pseudorandom long value is generated as if it's the result of calling the following method with the origin and bound: &lt;pre&gt; long nextLong(long origin, l…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>streamSize</code></dt>
<dd>the number of values to generate</dd>
<dt><code>randomNumberOrigin</code></dt>
<dd>the origin (inclusive) of each random value</dd>
<dt><code>randomNumberBound</code></dt>
<dd>the bound (exclusive) of each random value</dd>
</dl>

## 返回值

- a stream of pseudorandom long values
- a stream of pseudorandom long values, each with the given origin (inclusive) and bound (exclusive)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if streamSize is less than zero | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#longs, java.util.Random#longs-long, java.util.Random#longs-long-long, java.util.Random#longs-long-long-long}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员