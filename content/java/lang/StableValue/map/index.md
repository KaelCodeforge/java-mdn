---
title: map()
compat: java.lang.StableValue#map
generated: true
---

# map()

```java
public static Map<K, V> map(java.util.Set<K> keys, java.util.function.Function<? super K, ? extends V> mapper)
```

## 描述

创建键已确定、值延迟计算的不可变映射

`StableValue` 的 `map` 是静态方法，接收 2 个参数，返回 `Map<K, V>`。

> 规范原文：a new stable map with the provided keys The returned map is an unmodifiable map whose keys are known at construction. The map's values are computed via the provided mapper when they are first accessed (e.g. via Map::get). The provided mapper function is guaranteed to be successfully invoked at most once per key, even in a multi-threaded environment. Competing threads accessing a value already unde…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>keys</code></dt>
<dd>the (non-null) keys in the returned map</dd>
<dt><code>mapper</code></dt>
<dd>to invoke whenever an associated value is first accessed (may return null)</dd>
</dl>

## 返回值

返回 `Map<K, V>`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the provided set of inputs contains a null element | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#map}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员