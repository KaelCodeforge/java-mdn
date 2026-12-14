---
title: entrySet()
compat: java.util.EnumMap#entrySet
generated: true
---

# entrySet()

`EnumMap` 的 `entrySet` 是实例方法，不接收参数，返回 `Set<Map.Entry<K, V>>`。

```java
public Set<Map.Entry<K, V>> entrySet()
```

> 规范原文：Returns a Set view of the mappings contained in this map. The returned set obeys the general contract outlined in Map#keySet(). The set's iterator will return the mappings in the order their keys appear in map, which is their natural order (the order in which the enum constants are declared)

## 返回值

a set view of the mappings contained in this enum map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumMap#entrySet}}

## 参见

- {{Jref java.util.EnumMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumMap#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumMap`](../index.md) —— 这个类型的全部成员