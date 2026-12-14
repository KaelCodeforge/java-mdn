---
title: emptyMap()
compat: java.util.Collections#emptyMap
generated: true
---

# emptyMap()

`Collections` 的 `emptyMap` 是静态方法，不接收参数，返回 `Map<K, V>`。

```java
public static Map<K, V> emptyMap()
```

> 规范原文：Returns an empty map (immutable). This map is serializable. This example illustrates the type-safe way to obtain an empty map: &lt;pre&gt; Map String, Date s = Collections.emptyMap(); &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;K&gt;</code></dt>
<dd>the class of the map keys</dd>
<dt><code>&lt;V&gt;</code></dt>
<dd>the class of the map values</dd>
</dl>

## 返回值

an empty map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptyMap}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员