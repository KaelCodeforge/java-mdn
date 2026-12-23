---
title: reversed()
compat: java.util.SequencedCollection#reversed
generated: true
---

# reversed()

```java
public abstract SequencedCollection<E> reversed()
```

## 描述

返回逆向遇到顺序的视图

`SequencedCollection` 的 `reversed` 是实例方法，不接收参数，返回 `SequencedCollection<E>`。

> 规范原文：Returns a reverse-ordered &lt;a href="Collection.html#view"&gt;view&lt;/a&gt; of this collection. The encounter order of elements in the returned view is the inverse of the encounter order of elements in this collection. The reverse ordering affects all order-sensitive operations, including those on the view collections of the returned view. If the collection implementation permits modifications t…

## 返回值

a reverse-ordered view of this collection

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SequencedCollection#reversed}}

## 参见

- {{Jref java.util.SequencedCollection#addFirst}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SequencedCollection#addLast}} —— 同类的方法，放在一起看更清楚
- [`SequencedCollection`](../index.md) —— 这个类型的全部成员