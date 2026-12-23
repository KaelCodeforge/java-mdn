---
title: mapConcurrent()
compat: java.util.stream.Gatherers#mapConcurrent
generated: true
---

# mapConcurrent()

```java
public static Gatherer<T, ?, R> mapConcurrent(int maxConcurrency, java.util.function.Function<? super T, ? extends R> mapper)
```

## 描述

以限定的最大并发度并发地对元素应用映射函数

`Gatherers` 的 `mapConcurrent` 是静态方法，接收 2 个参数，返回 `Gatherer<T, ?, R>`。

> 规范原文：An operation which executes a function concurrently with a configured level of max concurrency, using &lt;a href="/java.base/java/lang/Thread.html#virtual-threads"&gt;virtual threads&lt;/a&gt;. This operation preserves the ordering of the stream

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>maxConcurrency</code></dt>
<dd>the maximum concurrency desired</dd>
<dt><code>mapper</code></dt>
<dd>a function to be executed concurrently</dd>
</dl>

## 返回值

a new Gatherer

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if maxConcurrency is less than 1 | `IllegalArgumentException` |
| if mapper is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherers#mapConcurrent}}

## 参见

- {{Jref java.util.stream.Gatherers#fold}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherers#scan}} —— 同类的方法，放在一起看更清楚
- [`Gatherers`](../index.md) —— 这个类型的全部成员