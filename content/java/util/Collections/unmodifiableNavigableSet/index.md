---
title: unmodifiableNavigableSet()
compat: java.util.Collections#unmodifiableNavigableSet
generated: true
---

# unmodifiableNavigableSet()

`Collections` 的 `unmodifiableNavigableSet` 是静态方法，接收 1 个参数，返回 `NavigableSet<T>`。

```java
public static NavigableSet<T> unmodifiableNavigableSet(java.util.NavigableSet<T>)
```

> 规范原文：Returns an unmodifiable view of the specified navigable set. This method allows modules to provide users with "read-only" access to internal navigable sets. Query operations on the returned navigable set "read through" to the specified navigable set. Attempts to modify the returned navigable set, whether direct, via its iterator, or via its subSet, headSet, or tailSet views, result in an Unsupport…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the set</dd>
<dt><code>s</code></dt>
<dd>the navigable set for which an unmodifiable view is to be returned</dd>
</dl>

## 返回值

an unmodifiable view of the specified navigable set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#unmodifiableNavigableSet}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员