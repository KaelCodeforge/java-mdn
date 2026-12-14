---
title: reverseOrder()
compat: java.util.Collections#reverseOrder
generated: true
---

# reverseOrder()

`Collections` 的 `reverseOrder` 是静态方法，不接收参数，返回 `Comparator<T>`，共 2 个重载。

```java
public static Comparator<T> reverseOrder()
public static Comparator<T> reverseOrder(java.util.Comparator<T>)
```

> 规范原文：Returns a comparator that imposes the reverse of the natural ordering on a collection of objects that implement the Comparable interface. (The natural ordering is the ordering imposed by the objects' own compareTo method.) This enables a simple idiom for sorting (or maintaining) collections (or arrays) of objects that implement the Comparable interface in reverse-natural-order. For example, suppos…

> 其余重载：Returns a comparator that imposes the reverse ordering of the specified comparator. If the specified comparator is null, this method is equivalent to #reverseOrder() (in other words, it returns a comparator that imposes the reverse of the natural ordering on a collection of objects that implement th…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects compared by the comparator</dd>
<dt><code>cmp</code></dt>
<dd>a comparator who's ordering is to be reversed by the returned comparator or null</dd>
</dl>

## 返回值

- A comparator that imposes the reverse of the natural ordering on a collection of objects that implement the Comparable interface
- A comparator that imposes the reverse ordering of the specified comparator

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#reverseOrder, java.util.Collections#reverseOrder-Comparator}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员