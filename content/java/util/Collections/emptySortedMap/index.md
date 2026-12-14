---
title: emptySortedMap()
compat: java.util.Collections#emptySortedMap
generated: true
---

# emptySortedMap()

`Collections` 的 `emptySortedMap` 是静态方法，不接收参数，返回 `SortedMap<K, V>`。

```java
public static SortedMap<K, V> emptySortedMap()
```

> 规范原文：Returns an empty sorted map (immutable). This map is serializable. This example illustrates the type-safe way to obtain an empty map: &lt;pre&gt; SortedMap&lt;String, Date&gt; s = Collections.emptySortedMap(); &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;K&gt;</code></dt>
<dd>the class of the map keys</dd>
<dt><code>&lt;V&gt;</code></dt>
<dd>the class of the map values</dd>
</dl>

## 返回值

an empty sorted map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptySortedMap}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员