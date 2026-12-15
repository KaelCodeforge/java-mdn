---
title: spliteratorUnknownSize()
compat: java.util.Spliterators#spliteratorUnknownSize
generated: true
---

# spliteratorUnknownSize()

`Spliterators` 的 `spliteratorUnknownSize` 是静态方法，接收 2 个参数，返回 `Spliterator<T>`，共 4 个重载。

```java
public static Spliterator<T> spliteratorUnknownSize(java.util.Iterator<? extends T> iterator, int characteristics)
public static Spliterator.OfDouble spliteratorUnknownSize(java.util.PrimitiveIterator.OfDouble iterator, int characteristics)
public static Spliterator.OfInt spliteratorUnknownSize(java.util.PrimitiveIterator.OfInt iterator, int characteristics)
public static Spliterator.OfLong spliteratorUnknownSize(java.util.PrimitiveIterator.OfLong iterator, int characteristics)
```

> 规范原文：Creates a Spliterator using a given Iterator as the source of elements, with no initial size estimate. The spliterator is not &lt;a href="Spliterator.html#binding"&gt;late-binding&lt;/a&gt;, inherits the fail-fast properties of the iterator, and implements trySplit to permit limited parallelism. Traversal of elements should be accomplished through the spliterator. The behaviour of splitting and tr…

> 其余重载：Creates a Spliterator.OfInt using a given IntStream.IntIterator as the source of elements, with no initial size estimate. The spliterator is not &lt;a href="Spliterator.html#binding"&gt;late-binding&lt;/a&gt;, inherits the fail-fast properties of the iterator, and implements trySplit to permit limit…

> 其余重载：Creates a Spliterator.OfLong using a given LongStream.LongIterator as the source of elements, with no initial size estimate. The spliterator is not &lt;a href="Spliterator.html#binding"&gt;late-binding&lt;/a&gt;, inherits the fail-fast properties of the iterator, and implements trySplit to permit li…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>iterator</code></dt>
<dd>The iterator for the source</dd>
<dt><code>characteristics</code></dt>
<dd>Characteristics of this spliterator's source or elements (SIZED and SUBSIZED, if supplied…</dd>
</dl>

## 返回值

A spliterator from an iterator

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the given iterator is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterators#spliteratorUnknownSize-Iterator-int, java.util.Spliterators#spliteratorUnknownSize-PrimitiveIteratorOfDouble-int, java.util.Spliterators#spliteratorUnknownSize-PrimitiveIteratorOfInt-int, java.util.Spliterators#spliteratorUnknownSize-PrimitiveIteratorOfLong-int}}

## 参见

- {{Jref java.util.Spliterators#emptyDoubleSpliterator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Spliterators#emptyIntSpliterator}} —— 同类的方法，放在一起看更清楚
- [`Spliterators`](../index.md) —— 这个类型的全部成员