---
title: synchronizedNavigableSet()
compat: java.util.Collections#synchronizedNavigableSet
generated: true
---

# synchronizedNavigableSet()

`Collections` 的 `synchronizedNavigableSet` 是静态方法，接收 1 个参数，返回 `NavigableSet<T>`。

```java
public static NavigableSet<T> synchronizedNavigableSet(java.util.NavigableSet<T>)
```

> 规范原文：Returns a synchronized (thread-safe) navigable set backed by the specified navigable set. In order to guarantee serial access, it is critical that all access to the backing navigable set is accomplished through the returned navigable set (or its views). It is imperative that the user manually synchronize on the returned navigable set when iterating over it or any of its subSet, headSet, or tailSet…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the set</dd>
<dt><code>s</code></dt>
<dd>the navigable set to be "wrapped" in a synchronized navigable set</dd>
</dl>

## 返回值

a synchronized view of the specified navigable set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#synchronizedNavigableSet}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员