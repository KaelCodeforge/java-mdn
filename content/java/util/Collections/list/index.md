---
title: list()
compat: java.util.Collections#list
generated: true
---

# list()

`Collections` 的 `list` 是静态方法，接收 1 个参数，返回 `ArrayList<T>`。

```java
public static ArrayList<T> list(java.util.Enumeration<T>)
```

> 规范原文：Returns an array list containing the elements returned by the specified enumeration in the order they are returned by the enumeration. This method provides interoperability between legacy APIs that return enumerations and new APIs that require collections

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects returned by the enumeration</dd>
<dt><code>e</code></dt>
<dd>enumeration providing elements for the returned array list</dd>
</dl>

## 返回值

an array list containing the elements returned by the specified enumeration

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#list}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员