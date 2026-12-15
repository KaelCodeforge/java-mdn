---
title: doubles()
compat: java.util.SplittableRandom#doubles
generated: true
---

# doubles()

`SplittableRandom` 的 `doubles` 是实例方法，不接收参数，返回 `DoubleStream`，共 4 个重载。

```java
public DoubleStream doubles()
public DoubleStream doubles(double randomNumberOrigin, double randomNumberBound)
public DoubleStream doubles(long streamSize)
public DoubleStream doubles(long streamSize, double randomNumberOrigin, double randomNumberBound)
```

> 规范原文：Returns an effectively unlimited stream of pseudorandom double values from this generator and/or one split from it; each value is between zero (inclusive) and one (exclusive)

> 其余重载：Returns an effectively unlimited stream of pseudorandom double values from this generator and/or one split from it; each value conforms to the given origin (inclusive) and bound (exclusive)

> 其余重载：Returns a stream producing the given streamSize number of pseudorandom double values from this generator and/or one split from it; each value is between zero (inclusive) and one (exclusive)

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

- a stream of pseudorandom double values
- a stream of pseudorandom double values, each with the given origin (inclusive) and bound (exclusive)
- a stream of double values

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if randomNumberOrigin is greater than or equal to randomNumberBound | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SplittableRandom#doubles, java.util.SplittableRandom#doubles-double-double, java.util.SplittableRandom#doubles-long, java.util.SplittableRandom#doubles-long-double-double}}

## 参见

- {{Jref java.util.SplittableRandom#ints}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SplittableRandom#longs}} —— 同类的方法，放在一起看更清楚
- [`SplittableRandom`](../index.md) —— 这个类型的全部成员