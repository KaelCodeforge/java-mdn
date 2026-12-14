---
title: emptyListIterator()
compat: java.util.Collections#emptyListIterator
generated: true
---

# emptyListIterator()

`Collections` 的 `emptyListIterator` 是静态方法，不接收参数，返回 `ListIterator<T>`。

```java
public static ListIterator<T> emptyListIterator()
```

> 规范原文：Returns a list iterator that has no elements. More precisely, &lt;ul&gt; &lt;li&gt;hasNext and hasPrevious always return false.&lt;/li&gt; &lt;li&gt;next and ListIterator#previous previous always throw NoSuchElementException.&lt;/li&gt; &lt;li&gt;remove and ListIterator#set set always throw IllegalStateException.&lt;/li&gt; &lt;li&gt;add always throws UnsupportedOperationException.&lt;/li&gt; &lt…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>type of elements, if there were any, in the iterator</dd>
</dl>

## 返回值

an empty list iterator

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptyListIterator}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员