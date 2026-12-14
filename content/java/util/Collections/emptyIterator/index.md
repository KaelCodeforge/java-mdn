---
title: emptyIterator()
compat: java.util.Collections#emptyIterator
generated: true
---

# emptyIterator()

`Collections` 的 `emptyIterator` 是静态方法，不接收参数，返回 `Iterator<T>`。

```java
public static Iterator<T> emptyIterator()
```

> 规范原文：Returns an iterator that has no elements. More precisely, &lt;ul&gt; &lt;li&gt;hasNext always returns false.&lt;/li&gt; &lt;li&gt;next always throws NoSuchElementException.&lt;/li&gt; &lt;li&gt;remove always throws IllegalStateException.&lt;/li&gt; &lt;/ul&gt; Implementations of this method are permitted, but not required, to return the same object from multiple invocations

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>type of elements, if there were any, in the iterator</dd>
</dl>

## 返回值

an empty iterator

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptyIterator}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员