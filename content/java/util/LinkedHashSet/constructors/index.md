---
title: LinkedHashSet(...)
compat: java.util.LinkedHashSet#constructors
generated: true
---

# LinkedHashSet(...)

`LinkedHashSet` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public LinkedHashSet()
public LinkedHashSet(java.util.Collection<? extends E> collection)
public LinkedHashSet(int initialCapacity)
public LinkedHashSet(int initialCapacity, float loadFactor)
```

> 规范原文：Constructs a new, empty linked hash set with the default initial capacity (16) and load factor (0.75)

> 其余重载：Constructs a new linked hash set with the same elements as the specified collection. The linked hash set is created with an initial capacity sufficient to hold the elements in the specified collection and the default load factor (0.75)

> 其余重载：Constructs a new, empty linked hash set with the specified initial capacity and the default load factor (0.75)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>the collection whose elements are to be placed into this set</dd>
<dt><code>initialCapacity</code></dt>
<dd>the initial capacity of the LinkedHashSet</dd>
<dt><code>loadFactor</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified collection is null | `NullPointerException` |
| if the initial capacity is less than zero | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedHashSet#LinkedHashSet, java.util.LinkedHashSet#LinkedHashSet-Collection, java.util.LinkedHashSet#LinkedHashSet-int, java.util.LinkedHashSet#LinkedHashSet-int-float}}

## 参见

- {{Jref java.util.LinkedHashSet#spliterator}} —— 同类的方法，放在一起看更清楚
- [`LinkedHashSet`](../index.md) —— 这个类型的全部成员