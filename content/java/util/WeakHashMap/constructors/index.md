---
title: WeakHashMap(...)
compat: java.util.WeakHashMap#constructors
generated: true
---

# WeakHashMap(...)

`WeakHashMap` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public WeakHashMap()
public WeakHashMap(java.util.Map<? extends K, ? extends V> map)
public WeakHashMap(int initialCapacity)
public WeakHashMap(int initialCapacity, float loadFactor)
```

> 规范原文：Constructs a new, empty WeakHashMap with the default initial capacity (16) and load factor (0.75)

> 其余重载：Constructs a new, empty WeakHashMap with the given initial capacity and the default load factor (0.75)

> 其余重载：Constructs a new, empty WeakHashMap with the given initial capacity and the given load factor

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>map</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>initialCapacity</code></dt>
<dd>The initial capacity of the WeakHashMap</dd>
<dt><code>loadFactor</code></dt>
<dd>The load factor of the WeakHashMap</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the initial capacity is negative | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.WeakHashMap#WeakHashMap, java.util.WeakHashMap#WeakHashMap-MapextendsK-extendsV, java.util.WeakHashMap#WeakHashMap-int, java.util.WeakHashMap#WeakHashMap-int-float}}

## 参见

- {{Jref java.util.WeakHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.WeakHashMap#containsKey}} —— 同类的方法，放在一起看更清楚
- [`WeakHashMap`](../index.md) —— 这个类型的全部成员