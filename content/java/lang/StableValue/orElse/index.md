---
title: orElse()
compat: java.lang.StableValue#orElse
generated: true
---

# orElse()

```java
public abstract T orElse(T other)
```

## 描述

返回内容，未设置则返回给定的替代值

`StableValue` 的 `orElse` 是实例方法，接收 1 个参数，返回 `T`。

> 规范原文：the contents if set, otherwise, returns the provided other value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>to return if the contents is not set</dd>
</dl>

## 返回值

返回 `T`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#orElse}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员