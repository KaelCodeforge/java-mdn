---
title: IdentityHashMap(...)
compat: java.util.IdentityHashMap#constructors
generated: true
---

# IdentityHashMap(...)

`IdentityHashMap` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public IdentityHashMap()
public IdentityHashMap(java.util.Map<? extends K, ? extends V> map)
public IdentityHashMap(int expectedMaxSize)
```

> 规范原文：Constructs a new, empty identity hash map with a default expected maximum size (21)

> 其余重载：Constructs a new, empty map with the specified expected maximum size. Putting more than the expected number of key-value mappings into the map may cause the internal data structure to grow, which may be somewhat time-consuming

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>map</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>expectedMaxSize</code></dt>
<dd>the expected maximum size of the map</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if expectedMaxSize is negative | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.IdentityHashMap#IdentityHashMap, java.util.IdentityHashMap#IdentityHashMap-MapextendsK-extendsV, java.util.IdentityHashMap#IdentityHashMap-int}}

## 参见

- {{Jref java.util.IdentityHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.IdentityHashMap#clone}} —— 同类的方法，放在一起看更清楚
- [`IdentityHashMap`](../index.md) —— 这个类型的全部成员