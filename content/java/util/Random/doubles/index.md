---
title: doubles()
compat: java.util.Random#doubles
generated: true
---

# doubles()

`Random` 的 `doubles` 是实例方法，不接收参数，返回 `DoubleStream`，共 4 个重载。

```java
public DoubleStream doubles()
public DoubleStream doubles(double randomNumberOrigin, double randomNumberBound)
public DoubleStream doubles(long streamSize)
public DoubleStream doubles(long streamSize, double randomNumberOrigin, double randomNumberBound)
```

> 规范原文：Returns an effectively unlimited stream of pseudorandom double values, each between zero (inclusive) and one (exclusive). A pseudorandom double value is generated as if it's the result of calling the method #nextDouble()

> 其余重载：Returns an effectively unlimited stream of pseudorandom double values, each conforming to the given origin (inclusive) and bound (exclusive). A pseudorandom double value is generated as if it's the result of calling the following method with the origin and bound: &lt;pre&gt; double nextDouble(double…

> 其余重载：Returns a stream producing the given streamSize number of pseudorandom double values, each between zero (inclusive) and one (exclusive). A pseudorandom double value is generated as if it's the result of calling the method #nextDouble()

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

{{Compat java.util.Random#doubles, java.util.Random#doubles-double-double, java.util.Random#doubles-long, java.util.Random#doubles-long-double-double}}

## 参见

- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#longs}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员