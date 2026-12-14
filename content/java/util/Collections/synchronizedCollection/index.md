---
title: synchronizedCollection()
compat: java.util.Collections#synchronizedCollection
generated: true
---

# synchronizedCollection()

`Collections` 的 `synchronizedCollection` 是静态方法，接收 1 个参数，返回 `Collection<T>`。

```java
public static Collection<T> synchronizedCollection(java.util.Collection<T>)
```

> 规范原文：Returns a synchronized (thread-safe) collection backed by the specified collection. In order to guarantee serial access, it is critical that all access to the backing collection is accomplished through the returned collection. It is imperative that the user manually synchronize on the returned collection when traversing it via Iterator, Spliterator or Stream: &lt;pre&gt; Collection c = Collections…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the collection</dd>
<dt><code>c</code></dt>
<dd>the collection to be "wrapped" in a synchronized collection</dd>
</dl>

## 返回值

a synchronized view of the specified collection

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#synchronizedCollection}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员