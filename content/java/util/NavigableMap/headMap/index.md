---
title: headMap()
compat: java.util.NavigableMap#headMap
generated: true
---

# headMap()

`NavigableMap` 的 `headMap` 是实例方法，接收 1 个参数，返回 `SortedMap<K, V>`，共 2 个重载。

```java
public abstract SortedMap<K, V> headMap(K toKey)
public abstract NavigableMap<K, V> headMap(K toKey, boolean inclusive)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>toKey</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>inclusive</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `SortedMap<K, V>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.NavigableMap#headMap-T, java.util.NavigableMap#headMap-T-boolean}}

## 参见

- {{Jref java.util.NavigableMap#ceilingEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.NavigableMap#ceilingKey}} —— 同类的方法，放在一起看更清楚
- [`NavigableMap`](../index.md) —— 这个类型的全部成员