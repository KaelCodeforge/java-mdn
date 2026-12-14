---
title: IMMUTABLE
compat: java.util.Spliterator#IMMUTABLE
generated: true
---

# IMMUTABLE

`Spliterator` 的 `IMMUTABLE` 字段，类型 `int`，不可变，属于类本身。

```java
public static final int IMMUTABLE
```

> 规范原文：Characteristic value signifying that the element source cannot be structurally modified; that is, elements cannot be added, replaced, or removed, so such changes cannot occur during traversal. A Spliterator that does not report IMMUTABLE or CONCURRENT is expected to have a documented policy (for example throwing ConcurrentModificationException) concerning structural interference detected during tr…

## 字段值

类型 `int`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterator#IMMUTABLE}}

## 参见

- {{Jref java.util.Spliterator#CONCURRENT}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.Spliterator#DISTINCT}} —— 同类的字段，放在一起看更清楚
- [`Spliterator`](../index.md) —— 这个类型的全部成员