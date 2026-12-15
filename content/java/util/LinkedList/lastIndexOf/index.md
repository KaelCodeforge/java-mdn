---
title: lastIndexOf()
compat: java.util.LinkedList#lastIndexOf
generated: true
---

# lastIndexOf()

`LinkedList` 的 `lastIndexOf` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int lastIndexOf(Object object)
```

> 规范原文：Returns the index of the last occurrence of the specified element in this list, or -1 if this list does not contain the element. More formally, returns the highest index i such that (o==null ? get(i)==null : o.equals(get(i))), or -1 if there is no such index

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>element to search for</dd>
</dl>

## 返回值

the index of the last occurrence of the specified element in this list, or -1 if this list does not contain the element

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedList#lastIndexOf}}

## 参见

- {{Jref java.util.LinkedList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedList#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`LinkedList`](../index.md) —— 这个类型的全部成员