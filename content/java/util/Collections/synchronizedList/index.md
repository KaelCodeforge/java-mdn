---
title: synchronizedList()
compat: java.util.Collections#synchronizedList
generated: true
---

# synchronizedList()

`Collections` 的 `synchronizedList` 是静态方法，接收 1 个参数，返回 `List<T>`。

```java
public static List<T> synchronizedList(java.util.List<T>)
```

> 规范原文：Returns a synchronized (thread-safe) list backed by the specified list. In order to guarantee serial access, it is critical that all access to the backing list is accomplished through the returned list. It is imperative that the user manually synchronize on the returned list when iterating over it: &lt;pre&gt; List list = Collections.synchronizedList(new ArrayList()); ... synchronized (list) { Ite…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the list</dd>
<dt><code>list</code></dt>
<dd>the list to be "wrapped" in a synchronized list</dd>
</dl>

## 返回值

a synchronized view of the specified list

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#synchronizedList}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员