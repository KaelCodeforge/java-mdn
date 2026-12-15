---
title: LinkedHashMap(...)
compat: java.util.LinkedHashMap#constructors
generated: true
---

# LinkedHashMap(...)

`LinkedHashMap` 的构造器重载组，共 5 个重载，参数形状见下面的签名块。

```java
public LinkedHashMap()
public LinkedHashMap(java.util.Map<? extends K, ? extends V> map)
public LinkedHashMap(int initialCapacity)
public LinkedHashMap(int initialCapacity, float loadFactor)
public LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder)
```

> 规范原文：Constructs an empty insertion-ordered LinkedHashMap instance with the default initial capacity (16) and load factor (0.75)

> 其余重载：Constructs an empty insertion-ordered LinkedHashMap instance with the specified initial capacity and a default load factor (0.75)

> 其余重载：Constructs an empty insertion-ordered LinkedHashMap instance with the specified initial capacity and load factor

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>map</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>initialCapacity</code></dt>
<dd>the initial capacity</dd>
<dt><code>loadFactor</code></dt>
<dd>the load factor</dd>
<dt><code>accessOrder</code></dt>
<dd>the ordering mode - true for access-order, false for insertion-order</dd>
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

{{Compat java.util.LinkedHashMap#LinkedHashMap, java.util.LinkedHashMap#LinkedHashMap-MapextendsK-extendsV, java.util.LinkedHashMap#LinkedHashMap-int, java.util.LinkedHashMap#LinkedHashMap-int-float, java.util.LinkedHashMap#LinkedHashMap-int-float-boolean}}

## 参见

- {{Jref java.util.LinkedHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedHashMap#containsValue}} —— 同类的方法，放在一起看更清楚
- [`LinkedHashMap`](../index.md) —— 这个类型的全部成员