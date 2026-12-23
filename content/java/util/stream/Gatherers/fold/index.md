---
title: fold()
compat: java.util.stream.Gatherers#fold
generated: true
---

# fold()

```java
public static Gatherer<T, ?, R> fold(java.util.function.Supplier<R> initial, java.util.function.BiFunction<? super R, ? super T, ? extends R> folder)
```

## 描述

把全部元素按顺序折叠成一个结果

`Gatherers` 的 `fold` 是静态方法，接收 2 个参数，返回 `Gatherer<T, ?, R>`。

> 规范原文：Returns a Gatherer that performs an ordered, reduction-like, transformation for scenarios where no combiner-function can be implemented, or for reductions which are intrinsically order-dependent

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>initial</code></dt>
<dd>the identity value for the fold operation</dd>
<dt><code>folder</code></dt>
<dd>the folding function</dd>
</dl>

## 返回值

a new Gatherer

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if any of the parameters are null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherers#fold}}

## 参见

- {{Jref java.util.stream.Gatherers#mapConcurrent}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherers#scan}} —— 同类的方法，放在一起看更清楚
- [`Gatherers`](../index.md) —— 这个类型的全部成员