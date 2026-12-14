---
title: singletonMap()
compat: java.util.Collections#singletonMap
generated: true
---

# singletonMap()

`Collections` 的 `singletonMap` 是静态方法，接收 2 个参数，返回 `Map<K, V>`。

```java
public static Map<K, V> singletonMap(K, V)
```

> 规范原文：Returns an immutable map, mapping only the specified key to the specified value. The returned map is serializable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;K&gt;</code></dt>
<dd>the class of the map keys</dd>
<dt><code>&lt;V&gt;</code></dt>
<dd>the class of the map values</dd>
<dt><code>key</code></dt>
<dd>the sole key to be stored in the returned map</dd>
<dt><code>value</code></dt>
<dd>the value to which the returned map maps key</dd>
</dl>

## 返回值

an immutable map containing only the specified key-value mapping

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#singletonMap}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员