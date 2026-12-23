---
title: list()
compat: java.lang.StableValue#list
generated: true
---

# list()

```java
public static List<E> list(int size, java.util.function.IntFunction<? extends E> mapper)
```

## 描述

创建给定大小、元素延迟计算的不可变列表

`StableValue` 的 `list` 是静态方法，接收 2 个参数，返回 `List<E>`。

> 规范原文：a new stable list with the provided size The returned list is an unmodifiable list with the provided size. The list's elements are computed via the provided mapper when they are first accessed (e.g. via List::get). The provided mapper function is guaranteed to be successfully invoked at most once per list index, even in a multi-threaded environment. Competing threads accessing an element already u…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>size</code></dt>
<dd>the size of the returned list</dd>
<dt><code>mapper</code></dt>
<dd>to invoke whenever an element is first accessed (may return null)</dd>
</dl>

## 返回值

返回 `List<E>`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the provided size is negative | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#list}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员