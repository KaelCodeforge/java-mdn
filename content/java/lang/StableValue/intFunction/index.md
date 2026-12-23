---
title: intFunction()
compat: java.lang.StableValue#intFunction
generated: true
---

# intFunction()

```java
public static IntFunction<R> intFunction(int size, java.util.function.IntFunction<? extends R> underlying)
```

## 描述

创建按允许 int 输入缓存结果的稳定 IntFunction

`StableValue` 的 `intFunction` 是静态方法，接收 2 个参数，返回 `IntFunction<R>`。

> 规范原文：a new stable IntFunction The returned function is a caching function that, for each allowed int input, records the values of the provided underlying function upon being first accessed via the returned function's apply() method. If the returned function is invoked with an input that is not in the range [0, size), an IllegalArgumentException will be thrown. The provided underlying function is guaran…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>size</code></dt>
<dd>the upper bound of the range [0, size) indicating the allowed inputs</dd>
<dt><code>underlying</code></dt>
<dd>IntFunction used to compute cached values</dd>
</dl>

## 返回值

返回 `IntFunction<R>`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the provided size is negative | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#intFunction}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员