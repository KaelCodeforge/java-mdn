---
title: Hashtable(...)
compat: java.util.Hashtable#constructors
generated: true
---

# Hashtable(...)

`Hashtable` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public Hashtable()
public Hashtable(java.util.Map<? extends K, ? extends V> map)
public Hashtable(int initialCapacity)
public Hashtable(int initialCapacity, float loadFactor)
```

> 规范原文：Constructs a new, empty hashtable with a default initial capacity (11) and load factor (0.75)

> 其余重载：use serialVersionUID from 早期发行版 for interoperability

> 其余重载：Constructs a new, empty hashtable with the specified initial capacity and default load factor (0.75)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>map</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>initialCapacity</code></dt>
<dd>the initial capacity of the hashtable</dd>
<dt><code>loadFactor</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Hashtable#Hashtable, java.util.Hashtable#Hashtable-MapextendsK-extendsV, java.util.Hashtable#Hashtable-int, java.util.Hashtable#Hashtable-int-float}}

## 参见

- {{Jref java.util.Hashtable#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Hashtable#clone}} —— 同类的方法，放在一起看更清楚
- [`Hashtable`](../index.md) —— 这个类型的全部成员