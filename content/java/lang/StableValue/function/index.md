---
title: function()
compat: java.lang.StableValue#function
generated: true
---

# function()

```java
public static Function<T, R> function(java.util.Set<? extends T> inputs, java.util.function.Function<? super T, ? extends R> underlying)
```

## 描述

创建按允许输入集合缓存结果的稳定函数

`StableValue` 的 `function` 是静态方法，接收 2 个参数，返回 `Function<T, R>`。

> 规范原文：a new stable Function The returned function is a caching function that, for each allowed input in the given set of inputs, records the values of the provided underlying function upon being first accessed via the returned function's apply() method. If the returned function is invoked with an input that is not in inputs, an IllegalArgumentException will be thrown. The provided underlying function is…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>inputs</code></dt>
<dd>the set of (non-null) allowed input values</dd>
<dt><code>underlying</code></dt>
<dd>Function used to compute cached values</dd>
</dl>

## 返回值

返回 `Function<T, R>`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the provided set of inputs contains a null element | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#function}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#hashCode}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员