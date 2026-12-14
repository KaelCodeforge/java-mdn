---
title: asLifoQueue()
compat: java.util.Collections#asLifoQueue
generated: true
---

# asLifoQueue()

`Collections` 的 `asLifoQueue` 是静态方法，接收 1 个参数，返回 `Queue<T>`。

```java
public static Queue<T> asLifoQueue(java.util.Deque<T>)
```

> 规范原文：Returns a view of a Deque as a Last-in-first-out (Lifo) Queue. Method add is mapped to push, remove is mapped to pop and so on. This view can be useful when you would like to use a method requiring a Queue but you need Lifo ordering. Each method invocation on the queue returned by this method results in exactly one method invocation on the backing deque, with one exception. The addAll method is im…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the deque</dd>
<dt><code>deque</code></dt>
<dd>the deque</dd>
</dl>

## 返回值

the queue

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#asLifoQueue}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#binarySearch-Comparable-T}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员