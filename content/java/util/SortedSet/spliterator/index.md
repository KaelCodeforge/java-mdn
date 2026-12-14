---
title: spliterator()
compat: java.util.SortedSet#spliterator
generated: true
---

# spliterator()

`SortedSet` 的 `spliterator` 是实例方法，不接收参数，返回 `Spliterator<E>`。

```java
public Spliterator<E> spliterator()
```

> 规范原文：Creates a Spliterator over the elements in this sorted set. The Spliterator reports Spliterator#DISTINCT, Spliterator#SORTED and Spliterator#ORDERED. Implementations should document the reporting of additional characteristic values. The spliterator's comparator (see java.util.Spliterator#getComparator()) must be null if the sorted set's comparator (see #comparator()) is null. Otherwise, the splite…

## 返回值

a Spliterator over the elements in this sorted set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SortedSet#spliterator}}

## 参见

- {{Jref java.util.SortedSet#comparator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SortedSet#first}} —— 同类的方法，放在一起看更清楚
- [`SortedSet`](../index.md) —— 这个类型的全部成员