---
title: emptyList()
compat: java.util.Collections#emptyList
generated: true
---

# emptyList()

`Collections` 的 `emptyList` 是静态方法，不接收参数，返回 `List<T>`。

```java
public static List<T> emptyList()
```

> 规范原文：Returns an empty list (immutable). This list is serializable. This example illustrates the type-safe way to obtain an empty list: &lt;pre&gt; List String s = Collections.emptyList(); &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>type of elements, if there were any, in the list</dd>
</dl>

## 返回值

an empty immutable list

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#emptyList}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员