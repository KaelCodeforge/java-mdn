---
title: indexOfSubList()
compat: java.util.Collections#indexOfSubList
generated: true
---

# indexOfSubList()

`Collections` 的 `indexOfSubList` 是静态方法，接收 2 个参数，返回 `int`。

```java
public static int indexOfSubList(java.util.List<?> source, java.util.List<?> target)
```

> 规范原文：Returns the starting position of the first occurrence of the specified target list within the specified source list, or -1 if there is no such occurrence. More formally, returns the lowest index i such that source.subList(i, i+target.size()).equals(target), or -1 if there is no such index. (Returns -1 if target.size() &gt; source.size()) This implementation uses the "brute force" technique of scan…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>source</code></dt>
<dd>the list in which to search for the first occurrence of target</dd>
<dt><code>target</code></dt>
<dd>the list to search for as a subList of source</dd>
</dl>

## 返回值

the starting position of the first occurrence of the specified target list within the specified source list, or -1 if there is no such occurrence

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#indexOfSubList}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员