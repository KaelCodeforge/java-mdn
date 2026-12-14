---
title: HashSet(...)
compat: java.util.HashSet#constructors
generated: true
---

# HashSet(...)

`HashSet` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public HashSet()
public HashSet(java.util.Collection<? extends E>)
public HashSet(int)
public HashSet(int, float)
```

> 规范原文：This class implements the Set interface, backed by a hash table (actually a HashMap instance). It makes no guarantees as to the iteration order of the set; in particular, it does not guarantee that the order will remain constant over time. This class permits the null element. This class offers constant time performance for the basic operations (add, remove, contains and size), assuming the hash fu…

> 其余重载：Constructs a new set containing the elements in the specified collection. The HashMap is created with default load factor (0.75) and an initial capacity sufficient to contain the elements in the specified collection

> 其余重载：Constructs a new, empty set; the backing HashMap instance has the specified initial capacity and default load factor (0.75)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>the type of elements maintained by this set</dd>
<dt><code>c</code></dt>
<dd>the collection whose elements are to be placed into this set</dd>
<dt><code>initialCapacity</code></dt>
<dd>the initial capacity of the hash table</dd>
<dt><code>loadFactor</code></dt>
<dd>the load factor of the hash map</dd>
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

{{Compat java.util.HashSet#HashSet, java.util.HashSet#HashSet-Collection, java.util.HashSet#HashSet-int, java.util.HashSet#HashSet-int-float}}

## 参见

- {{Jref java.util.HashSet#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HashSet#clear}} —— 同类的方法，放在一起看更清楚
- [`HashSet`](../index.md) —— 这个类型的全部成员