---
title: SORTED
compat: java.util.Spliterator#SORTED
generated: true
---

# SORTED

`Spliterator` 的 `SORTED` 字段，类型 `int`，不可变，属于类本身。

```java
public static final int SORTED
```

> 规范原文：Characteristic value signifying that encounter order follows a defined sort order. If so, method #getComparator() returns the associated Comparator, or null if all elements are Comparable and are sorted by their natural ordering. A Spliterator that reports SORTED must also report ORDERED

## 字段值

类型 `int`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterator#SORTED}}

## 参见

- {{Jref java.util.Spliterator#CONCURRENT}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.Spliterator#DISTINCT}} —— 同类的字段，放在一起看更清楚
- [`Spliterator`](../index.md) —— 这个类型的全部成员