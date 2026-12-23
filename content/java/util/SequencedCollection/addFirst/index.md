---
title: addFirst()
compat: java.util.SequencedCollection#addFirst
generated: true
---

# addFirst()

```java
public void addFirst(E element)
```

## 描述

把元素加为集合的第一个元素

`SequencedCollection` 的 `addFirst` 是实例方法，接收 1 个参数。

> 规范原文：Adds an element as the first element of this collection (optional operation). After this operation completes normally, the given element will be a member of this collection, and it will be the first element in encounter order

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>the element to be added</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified element is null and this collection does not permit n… | `NullPointerException` |
| if this collection implementation does not support this operation | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SequencedCollection#addFirst}}

## 参见

- {{Jref java.util.SequencedCollection#addLast}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SequencedCollection#getFirst}} —— 同类的方法，放在一起看更清楚
- [`SequencedCollection`](../index.md) —— 这个类型的全部成员