---
title: pollFirstEntry()
compat: java.util.SequencedMap#pollFirstEntry
generated: true
---

# pollFirstEntry()

```java
public Map.Entry<K, V> pollFirstEntry()
```

## 描述

移除并返回第一个键值对，为空时返回 null

`SequencedMap` 的 `pollFirstEntry` 是实例方法，不接收参数，返回 `Map.Entry<K, V>`。

> 规范原文：Removes and returns the first key-value mapping in this map, or null if the map is empty (optional operation)

## 返回值

the removed first entry of this map, or null if this map is empty

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this collection implementation does not support this operation | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SequencedMap#pollFirstEntry}}

## 参见

- {{Jref java.util.SequencedMap#firstEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SequencedMap#lastEntry}} —— 同类的方法，放在一起看更清楚
- [`SequencedMap`](../index.md) —— 这个类型的全部成员