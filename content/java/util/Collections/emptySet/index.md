---
title: emptySet()
compat: java.util.Collections#emptySet
generated: true
---

# emptySet()

`Collections` 的 `emptySet` 是静态方法，不接收参数，返回 `Set<T>`。

```java
public static Set<T> emptySet()
```

> 规范原文：Returns an empty set (immutable). This set is serializable. Unlike the like-named field, this method is parameterized. This example illustrates the type-safe way to obtain an empty set: &lt;pre&gt; Set String s = Collections.emptySet(); &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the set</dd>
</dl>

## 返回值

the empty set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptySet}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员