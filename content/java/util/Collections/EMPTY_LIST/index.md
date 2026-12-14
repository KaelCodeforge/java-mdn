---
title: EMPTY_LIST
compat: java.util.Collections#EMPTY_LIST
generated: true
---

# EMPTY_LIST

`Collections` 的 `EMPTY_LIST` 字段，类型 `List`，不可变，属于类本身。

```java
public static final List EMPTY_LIST
```

> 规范原文：Returns an empty navigable set (immutable). This set is serializable. This example illustrates the type-safe way to obtain an empty navigable set: &lt;pre&gt; NavigableSet&lt;String&gt; s = Collections.emptyNavigableSet(); &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>type of elements, if there were any, in the set</dd>
</dl>

## 字段值

类型 `List`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#EMPTY_LIST}}

## 参见

- {{Jref java.util.Collections#EMPTY_MAP}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.Collections#EMPTY_SET}} —— 同类的字段，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员