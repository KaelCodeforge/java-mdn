---
title: sequencedEntrySet()
compat: java.util.SequencedMap#sequencedEntrySet
generated: true
---

# sequencedEntrySet()

```java
public SequencedSet<Map.Entry<K, V>> sequencedEntrySet()
```

## 描述

返回按遇到顺序排列的 entrySet 视图

`SequencedMap` 的 `sequencedEntrySet` 是实例方法，不接收参数，返回 `SequencedSet<Map.Entry<K, V>>`。

> 规范原文：Returns a SequencedSet view of this map's entrySet

## 返回值

a SequencedSet view of this map's entrySet

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SequencedMap#sequencedEntrySet}}

## 参见

- {{Jref java.util.SequencedMap#firstEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SequencedMap#lastEntry}} —— 同类的方法，放在一起看更清楚
- [`SequencedMap`](../index.md) —— 这个类型的全部成员