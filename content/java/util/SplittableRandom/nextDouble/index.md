---
title: nextDouble()
compat: java.util.SplittableRandom#nextDouble
generated: true
---

# nextDouble()

`SplittableRandom` 的 `nextDouble` 是实例方法，不接收参数，返回 `double`，共 3 个重载。

```java
public double nextDouble()
public double nextDouble(double bound)
public double nextDouble(double origin, double bound)
```

> 规范原文：Returns a pseudorandom double value between zero (inclusive) and one (exclusive)

> 其余重载：Returns a pseudorandom double value between 0.0 (inclusive) and the specified bound (exclusive)

> 其余重载：Returns a pseudorandom double value between the specified origin (inclusive) and bound (exclusive)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>bound</code></dt>
<dd>the upper bound (exclusive). Must be positive</dd>
<dt><code>origin</code></dt>
<dd>the least value returned</dd>
</dl>

## 返回值

- a pseudorandom double value between zero (inclusive) and one (exclusive)
- a pseudorandom double value between zero (inclusive) and the bound (exclusive)
- a pseudorandom double value between the origin (inclusive) and the bound (exclusive)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if bound is not positive | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SplittableRandom#nextDouble, java.util.SplittableRandom#nextDouble-double, java.util.SplittableRandom#nextDouble-double-double}}

## 参见

- {{Jref java.util.SplittableRandom#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SplittableRandom#ints}} —— 同类的方法，放在一起看更清楚
- [`SplittableRandom`](../index.md) —— 这个类型的全部成员