---
title: orElseSet()
compat: java.lang.StableValue#orElseSet
generated: true
---

# orElseSet()

```java
public abstract T orElseSet(java.util.function.Supplier<? extends T> supplier)
```

## 描述

返回内容；未设置时先用给定的 Supplier 计算并设置

`StableValue` 的 `orElseSet` 是实例方法，接收 1 个参数，返回 `T`。

> 规范原文：the contents; if unset, first attempts to compute and set the contents using the provided supplier The provided supplier is guaranteed to be invoked at most once if it completes without throwing an exception. If this method is invoked several times with different suppliers, only one of them will be invoked provided it completes without throwing an exception. If the supplier throws an (unchecked) e…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>to be used for computing the contents, if not previously set</dd>
</dl>

## 返回值

返回 `T`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the provided supplier recursively attempts to set this stable value | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#orElseSet}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员