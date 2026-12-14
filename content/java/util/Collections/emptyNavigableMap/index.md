---
title: emptyNavigableMap()
compat: java.util.Collections#emptyNavigableMap
generated: true
---

# emptyNavigableMap()

`Collections` 的 `emptyNavigableMap` 是静态方法，不接收参数，返回 `NavigableMap<K, V>`。

```java
public static NavigableMap<K, V> emptyNavigableMap()
```

> 规范原文：Returns an empty navigable map (immutable). This map is serializable. This example illustrates the type-safe way to obtain an empty map: &lt;pre&gt; NavigableMap&lt;String, Date&gt; s = Collections.emptyNavigableMap(); &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;K&gt;</code></dt>
<dd>the class of the map keys</dd>
<dt><code>&lt;V&gt;</code></dt>
<dd>the class of the map values</dd>
</dl>

## 返回值

an empty navigable map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptyNavigableMap}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员