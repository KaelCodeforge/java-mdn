---
title: where()
compat: java.lang.ScopedValue#where
generated: true
---

# where()

`ScopedValue` 的 `where` 是静态方法，接收 2 个参数，返回 `ScopedValue.Carrier`。

```java
public static ScopedValue.Carrier where(ScopedValue<T> key, T value)
```

> 规范原文：Returns a new Carrier with the mappings from this carrier plus a new mapping from key to value. If this carrier already has a mapping for the scoped value key then it will map to the new value. The current carrier is immutable, so it is not changed by this method

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the ScopedValue key</dd>
<dt><code>value</code></dt>
<dd>the value, can be null</dd>
</dl>

## 返回值

a new Carrier with the mappings from this carrier plus the new mapping

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ScopedValue#where}}

## 参见

- {{Jref java.lang.ScopedValue#get}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ScopedValue#hashCode}} —— 同类的方法，放在一起看更清楚
- [`ScopedValue`](../index.md) —— 这个类型的全部成员