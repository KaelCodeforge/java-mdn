---
title: emptyNavigableSet()
compat: java.util.Collections#emptyNavigableSet
generated: true
---

# emptyNavigableSet()

`Collections` 的 `emptyNavigableSet` 是静态方法，不接收参数，返回 `NavigableSet<E>`。

```java
public static NavigableSet<E> emptyNavigableSet()
```

> 规范原文：Returns an empty navigable set (immutable). This set is serializable. This example illustrates the type-safe way to obtain an empty navigable set: &lt;pre&gt; NavigableSet&lt;String&gt; s = Collections.emptyNavigableSet(); &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>type of elements, if there were any, in the set</dd>
</dl>

## 返回值

the empty navigable set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptyNavigableSet}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员