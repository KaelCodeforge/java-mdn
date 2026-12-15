---
title: TreeMap(...)
compat: java.util.TreeMap#constructors
generated: true
---

# TreeMap(...)

`TreeMap` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public TreeMap()
public TreeMap(java.util.Comparator<? super K> comparator)
public TreeMap(java.util.Map<? extends K, ? extends V> map)
public TreeMap(java.util.SortedMap<K, ? extends V> map)
```

> 规范原文：The number of structural modifications to the tree

> 其余重载：Constructs a new, empty tree map, ordered according to the given comparator. All keys inserted into the map must be mutually comparable by the given comparator: comparator.compare(k1, k2) must not throw a ClassCastException for any keys k1 and k2 in the map. If the user attempts to put a key into th…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>the comparator that will be used to order this map. If null, the ordering of the keys will…</dd>
<dt><code>map</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeMap#TreeMap, java.util.TreeMap#TreeMap-Comparator, java.util.TreeMap#TreeMap-MapextendsK-extendsV, java.util.TreeMap#TreeMap-SortedMapK-extendsV}}

## 参见

- {{Jref java.util.TreeMap#ceilingEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeMap#ceilingKey}} —— 同类的方法，放在一起看更清楚
- [`TreeMap`](../index.md) —— 这个类型的全部成员