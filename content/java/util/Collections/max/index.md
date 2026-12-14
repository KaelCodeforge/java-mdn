---
title: max()
compat: java.util.Collections#max
generated: true
---

# max()

`Collections` 的 `max` 是静态方法，接收 1 个参数，返回 `T`，共 2 个重载。

```java
public static T max(java.util.Collection<? extends T>)
public static T max(java.util.Collection<? extends T>, java.util.Comparator<? super T>)
```

> 规范原文：Returns the maximum element of the given collection, according to the natural ordering of its elements. All elements in the collection must implement the Comparable interface. Furthermore, all elements in the collection must be mutually comparable (that is, e1.compareTo(e2) must not throw a ClassCastException for any elements e1 and e2 in the collection). This method iterates over the entire colle…

> 其余重载：Returns the maximum element of the given collection, according to the order induced by the specified comparator. All elements in the collection must be mutually comparable by the specified comparator (that is, comp.compare(e1, e2) must not throw a ClassCastException for any elements e1 and e2 in the…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the collection</dd>
<dt><code>coll</code></dt>
<dd>the collection whose maximum element is to be determined</dd>
<dt><code>comp</code></dt>
<dd>the comparator with which to determine the maximum element. A null value indicates that th…</dd>
</dl>

## 返回值

- the maximum element of the given collection, according to the natural ordering of its elements
- the maximum element of the given collection, according to the specified comparator

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the collection contains elements that are not mutually comparable (… | `ClassCastException` |
| if the collection is empty | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#max-Collection, java.util.Collections#max-Collection-Comparator}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员