---
title: unmodifiableCollection()
compat: java.util.Collections#unmodifiableCollection
generated: true
---

# unmodifiableCollection()

`Collections` 的 `unmodifiableCollection` 是静态方法，接收 1 个参数，返回 `Collection<T>`。

```java
public static Collection<T> unmodifiableCollection(java.util.Collection<? extends T>)
```

> 规范原文：Returns an unmodifiable view of the specified collection. This method allows modules to provide users with "read-only" access to internal collections. Query operations on the returned collection "read through" to the specified collection, and attempts to modify the returned collection, whether direct or via its iterator, result in an UnsupportedOperationException. The returned collection does not…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the collection</dd>
<dt><code>c</code></dt>
<dd>the collection for which an unmodifiable view is to be returned</dd>
</dl>

## 返回值

an unmodifiable view of the specified collection

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#unmodifiableCollection}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员