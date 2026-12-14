---
title: singletonList()
compat: java.util.Collections#singletonList
generated: true
---

# singletonList()

`Collections` 的 `singletonList` 是静态方法，接收 1 个参数，返回 `List<T>`。

```java
public static List<T> singletonList(T)
```

> 规范原文：Returns an immutable list containing only the specified object. The returned list is serializable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the list</dd>
<dt><code>o</code></dt>
<dd>the sole object to be stored in the returned list</dd>
</dl>

## 返回值

an immutable list containing only the specified object

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#singletonList}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员