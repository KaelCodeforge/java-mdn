---
title: emptySortedSet()
compat: java.util.Collections#emptySortedSet
generated: true
---

# emptySortedSet()

`Collections` 的 `emptySortedSet` 是静态方法，不接收参数，返回 `SortedSet<E>`。

```java
public static SortedSet<E> emptySortedSet()
```

> 规范原文：Returns an empty sorted set (immutable). This set is serializable. This example illustrates the type-safe way to obtain an empty sorted set: &lt;pre&gt; SortedSet&lt;String&gt; s = Collections.emptySortedSet(); &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>type of elements, if there were any, in the set</dd>
</dl>

## 返回值

the empty sorted set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptySortedSet}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员