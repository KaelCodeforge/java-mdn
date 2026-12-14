---
title: checkedQueue()
compat: java.util.Collections#checkedQueue
generated: true
---

# checkedQueue()

`Collections` 的 `checkedQueue` 是静态方法，接收 2 个参数，返回 `Queue<E>`。

```java
public static Queue<E> checkedQueue(java.util.Queue<E>, Class<E>)
```

> 规范原文：Returns a dynamically typesafe view of the specified queue. Any attempt to insert an element of the wrong type will result in an immediate ClassCastException. Assuming a queue contains no incorrectly typed elements prior to the time a dynamically typesafe view is generated, and that all subsequent access to the queue takes place through the view, it is guaranteed that the queue cannot contain an i…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>the class of the objects in the queue</dd>
<dt><code>queue</code></dt>
<dd>the queue for which a dynamically typesafe view is to be returned</dd>
<dt><code>type</code></dt>
<dd>the type of element that queue is permitted to hold</dd>
</dl>

## 返回值

a dynamically typesafe view of the specified queue

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#checkedQueue}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员