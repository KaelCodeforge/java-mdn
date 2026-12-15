---
title: ints()
compat: java.util.Random#ints
generated: true
---

# ints()

`Random` 的 `ints` 是实例方法，不接收参数，返回 `IntStream`，共 4 个重载。

```java
public IntStream ints()
public IntStream ints(int randomNumberOrigin, int randomNumberBound)
public IntStream ints(long streamSize)
public IntStream ints(long streamSize, int randomNumberOrigin, int randomNumberBound)
```

> 规范原文：Returns an effectively unlimited stream of pseudorandom int values. A pseudorandom int value is generated as if it's the result of calling the method #nextInt()

> 其余重载：Returns an effectively unlimited stream of pseudorandom int values, each conforming to the given origin (inclusive) and bound (exclusive). A pseudorandom int value is generated as if it's the result of calling the following method with the origin and bound: &lt;pre&gt; int nextInt(int origin, int bo…

> 其余重载：Returns a stream producing the given streamSize number of pseudorandom int values. A pseudorandom int value is generated as if it's the result of calling the method #nextInt()

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>randomNumberOrigin</code></dt>
<dd>the origin (inclusive) of each random value</dd>
<dt><code>randomNumberBound</code></dt>
<dd>the bound (exclusive) of each random value</dd>
<dt><code>streamSize</code></dt>
<dd>the number of values to generate</dd>
</dl>

## 返回值

- a stream of pseudorandom int values
- a stream of pseudorandom int values, each with the given origin (inclusive) and bound (exclusive)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if randomNumberOrigin is greater than or equal to randomNumberBound | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#ints, java.util.Random#ints-int-int, java.util.Random#ints-long, java.util.Random#ints-long-int-int}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#longs}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员