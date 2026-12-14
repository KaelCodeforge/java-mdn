---
title: emptyEnumeration()
compat: java.util.Collections#emptyEnumeration
generated: true
---

# emptyEnumeration()

`Collections` 的 `emptyEnumeration` 是静态方法，不接收参数，返回 `Enumeration<T>`。

```java
public static Enumeration<T> emptyEnumeration()
```

> 规范原文：Returns an enumeration that has no elements. More precisely, &lt;ul&gt; &lt;li&gt;hasMoreElements always returns false.&lt;/li&gt; &lt;li&gt; nextElement always throws NoSuchElementException.&lt;/li&gt; &lt;/ul&gt; Implementations of this method are permitted, but not required, to return the same object from multiple invocations

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the enumeration</dd>
</dl>

## 返回值

an empty enumeration

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptyEnumeration}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员