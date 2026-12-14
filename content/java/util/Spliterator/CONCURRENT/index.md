---
title: CONCURRENT
compat: java.util.Spliterator#CONCURRENT
generated: true
---

# CONCURRENT

`Spliterator` 的 `CONCURRENT` 字段，类型 `int`，不可变，属于类本身。

```java
public static final int CONCURRENT
```

> 规范原文：Characteristic value signifying that the element source may be safely concurrently modified (allowing additions, replacements, and/or removals) by multiple threads without external synchronization. If so, the Spliterator is expected to have a documented policy concerning the impact of modifications during traversal. A top-level Spliterator should not report both CONCURRENT and SIZED, since the fin…

## 字段值

类型 `int`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterator#CONCURRENT}}

## 参见

- {{Jref java.util.Spliterator#DISTINCT}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.Spliterator#IMMUTABLE}} —— 同类的字段，放在一起看更清楚
- [`Spliterator`](../index.md) —— 这个类型的全部成员