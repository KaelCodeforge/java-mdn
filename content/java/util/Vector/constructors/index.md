---
title: Vector(...)
compat: java.util.Vector#constructors
generated: true
---

# Vector(...)

`Vector` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public Vector()
public Vector(java.util.Collection<? extends E> collection)
public Vector(int initialCapacity)
public Vector(int initialCapacity, int capacityIncrement)
```

> 规范原文：Constructs an empty vector so that its internal data array has size 10 and its standard capacity increment is zero

> 其余重载：Constructs a vector containing the elements of the specified collection, in the order they are returned by the collection's iterator

> 其余重载：Constructs an empty vector with the specified initial capacity and with its capacity increment equal to zero

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>the collection whose elements are to be placed into this vector</dd>
<dt><code>initialCapacity</code></dt>
<dd>the initial capacity of the vector</dd>
<dt><code>capacityIncrement</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified collection is null | `NullPointerException` |
| if the specified initial capacity is negative | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#Vector, java.util.Vector#Vector-Collection, java.util.Vector#Vector-int, java.util.Vector#Vector-int-int}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员