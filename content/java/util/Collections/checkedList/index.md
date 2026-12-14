---
title: checkedList()
compat: java.util.Collections#checkedList
generated: true
---

# checkedList()

`Collections` 的 `checkedList` 是静态方法，接收 2 个参数，返回 `List<E>`。

```java
public static List<E> checkedList(java.util.List<E>, Class<E>)
```

> 规范原文：Returns a dynamically typesafe view of the specified list. Any attempt to insert an element of the wrong type will result in an immediate ClassCastException. Assuming a list contains no incorrectly typed elements prior to the time a dynamically typesafe view is generated, and that all subsequent access to the list takes place through the view, it is guaranteed that the list cannot contain an incor…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>the class of the objects in the list</dd>
<dt><code>list</code></dt>
<dd>the list for which a dynamically typesafe view is to be returned</dd>
<dt><code>type</code></dt>
<dd>the type of element that list is permitted to hold</dd>
</dl>

## 返回值

a dynamically typesafe view of the specified list

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#checkedList}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员