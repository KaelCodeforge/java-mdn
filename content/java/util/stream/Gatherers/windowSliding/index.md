---
title: windowSliding()
compat: java.util.stream.Gatherers#windowSliding
generated: true
---

# windowSliding()

```java
public static Gatherer<TR, ?, List<TR>> windowSliding(int windowSize)
```

## 描述

把元素按固定大小切成逐元素滑动的重叠窗口列表

`Gatherers` 的 `windowSliding` 是静态方法，接收 1 个参数，返回 `Gatherer<TR, ?, List<TR>>`。

> 规范原文：Returns a Gatherer that gathers elements into windows -- encounter-ordered groups of elements -- of a given size, where each subsequent window includes all elements of the previous window except for the least recent, and adds the next element in the stream. If the stream is empty then no window will be produced. If the size of the stream is smaller than the window size then only one window will be…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>windowSize</code></dt>
<dd>the size of the windows</dd>
</dl>

## 返回值

a new gatherer which groups elements into sliding windows

## 异常

| 情况 | 抛出的异常 |
|---|---|
| when windowSize is less than 1 | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherers#windowSliding}}

## 参见

- {{Jref java.util.stream.Gatherers#fold}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherers#mapConcurrent}} —— 同类的方法，放在一起看更清楚
- [`Gatherers`](../index.md) —— 这个类型的全部成员