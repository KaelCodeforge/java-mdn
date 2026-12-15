---
title: spliterator()
compat: java.util.Spliterators#spliterator
generated: true
---

# spliterator()

`Spliterators` 的 `spliterator` 是静态方法，接收 2 个参数，返回 `Spliterator<T>`，共 13 个重载。

```java
public static Spliterator<T> spliterator(java.util.Collection<? extends T> collection, int characteristics)
public static Spliterator<T> spliterator(java.util.Iterator<? extends T> iterator, long size, int characteristics)
public static Spliterator<T> spliterator(Object[] array, int additionalCharacteristics)
public static Spliterator<T> spliterator(Object[] array, int fromIndex, int toIndex, int additionalCharacteristics)
public static Spliterator.OfDouble spliterator(java.util.PrimitiveIterator.OfDouble iterator, long size, int characteristics)
public static Spliterator.OfInt spliterator(java.util.PrimitiveIterator.OfInt iterator, long size, int characteristics)
public static Spliterator.OfLong spliterator(java.util.PrimitiveIterator.OfLong iterator, long size, int characteristics)
public static Spliterator.OfDouble spliterator(double[] array, int additionalCharacteristics)
```

共 13 个重载，上面列的是前 8 个，其余形状同类。

> 规范原文：Creates a Spliterator using the given collection's java.util.Collection#iterator() as the source of elements, and reporting its java.util.Collection#size() as its initial size. The spliterator is &lt;a href="Spliterator.html#binding"&gt;late-binding&lt;/a&gt;, inherits the fail-fast properties of the collection's iterator, and implements trySplit to permit limited parallelism

> 其余重载：Creates a Spliterator using a given Iterator as the source of elements, and with a given initially reported size. The spliterator is not &lt;a href="Spliterator.html#binding"&gt;late-binding&lt;/a&gt;, inherits the fail-fast properties of the iterator, and implements trySplit to permit limited paral…

> 其余重载：Creates a Spliterator covering the elements of a given array, using a customized set of spliterator characteristics. This method is provided as an implementation convenience for Spliterators which store portions of their elements in arrays, and need fine control over Spliterator characteristics. Mos…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>The collection</dd>
<dt><code>characteristics</code></dt>
<dd>Characteristics of this spliterator's source or elements. The characteristics SIZED and SU…</dd>
<dt><code>iterator</code></dt>
<dd>The iterator for the source</dd>
<dt><code>size</code></dt>
<dd>The number of elements in the source, to be reported as initial estimateSize</dd>
<dt><code>array</code></dt>
<dd>The array, assumed to be unmodified during use</dd>
<dt><code>additionalCharacteristics</code></dt>
<dd>Additional spliterator characteristics of this spliterator's source or elements beyond SIZ…</dd>
<dt><code>fromIndex</code></dt>
<dd>The least index (inclusive) to cover</dd>
<dt><code>toIndex</code></dt>
<dd>One past the greatest index to cover</dd>
</dl>

## 返回值

- A spliterator from an iterator
- A spliterator for an array

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the given collection is null | `NullPointerException` |
| if fromIndex is negative, toIndex is less than fromIndex, or toIndex i… | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterators#spliterator-Collection-int, java.util.Spliterators#spliterator-Iterator-long-int, java.util.Spliterators#spliterator-Object-int, java.util.Spliterators#spliterator-Object-int-int-int, java.util.Spliterators#spliterator-PrimitiveIteratorOfDouble-long-int, java.util.Spliterators#spliterator-PrimitiveIteratorOfInt-long-int, java.util.Spliterators#spliterator-PrimitiveIteratorOfLong-long-int, java.util.Spliterators#spliterator-double-int, java.util.Spliterators#spliterator-double-int-int-int, java.util.Spliterators#spliterator-int-int, java.util.Spliterators#spliterator-int-int-int-int, java.util.Spliterators#spliterator-long-int, java.util.Spliterators#spliterator-long-int-int-int}}

## 参见

- {{Jref java.util.Spliterators#emptyDoubleSpliterator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Spliterators#emptyIntSpliterator}} —— 同类的方法，放在一起看更清楚
- [`Spliterators`](../index.md) —— 这个类型的全部成员