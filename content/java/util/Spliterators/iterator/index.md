---
title: iterator()
compat: java.util.Spliterators#iterator
generated: true
---

# iterator()

`Spliterators` 的 `iterator` 是静态方法，接收 1 个参数，返回 `Iterator<T>`，共 4 个重载。

```java
public static Iterator<T> iterator(java.util.Spliterator<? extends T>)
public static PrimitiveIterator.OfDouble iterator(java.util.Spliterator.OfDouble)
public static PrimitiveIterator.OfInt iterator(java.util.Spliterator.OfInt)
public static PrimitiveIterator.OfLong iterator(java.util.Spliterator.OfLong)
```

> 规范原文：Creates an Iterator from a Spliterator. Traversal of elements should be accomplished through the iterator. The behaviour of traversal is undefined if the spliterator is operated after the iterator is returned

> 其余重载：Creates an PrimitiveIterator.OfInt from a Spliterator.OfInt. Traversal of elements should be accomplished through the iterator. The behaviour of traversal is undefined if the spliterator is operated after the iterator is returned

> 其余重载：Creates an PrimitiveIterator.OfLong from a Spliterator.OfLong. Traversal of elements should be accomplished through the iterator. The behaviour of traversal is undefined if the spliterator is operated after the iterator is returned

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>Type of elements</dd>
<dt><code>spliterator</code></dt>
<dd>The spliterator</dd>
</dl>

## 返回值

An iterator

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the given spliterator is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterators#iterator-Spliterator, java.util.Spliterators#iterator-SpliteratorOfDouble, java.util.Spliterators#iterator-SpliteratorOfInt, java.util.Spliterators#iterator-SpliteratorOfLong}}

## 参见

- {{Jref java.util.Spliterators#emptyDoubleSpliterator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Spliterators#emptyIntSpliterator}} —— 同类的方法，放在一起看更清楚
- [`Spliterators`](../index.md) —— 这个类型的全部成员