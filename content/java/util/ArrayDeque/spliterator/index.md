---
title: spliterator()
compat: java.util.ArrayDeque#spliterator
generated: true
---

# spliterator()

`ArrayDeque` 的 `spliterator` 是实例方法，不接收参数，返回 `Spliterator<E>`。

```java
public Spliterator<E> spliterator()
```

> 规范原文：Creates a &lt;a href="Spliterator.html#binding"&gt;late-binding&lt;/a&gt; and fail-fast Spliterator over the elements in this deque. The Spliterator reports Spliterator#SIZED, Spliterator#SUBSIZED, Spliterator#ORDERED, and Spliterator#NONNULL. Overriding implementations should document the reporting of additional characteristic values

## 返回值

a Spliterator over the elements in this deque

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ArrayDeque#spliterator}}

## 参见

- {{Jref java.util.ArrayDeque#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ArrayDeque#addFirst}} —— 同类的方法，放在一起看更清楚
- [`ArrayDeque`](../index.md) —— 这个类型的全部成员