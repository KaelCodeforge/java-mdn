---
title: values()
compat: java.util.EnumMap#values
generated: true
---

# values()

`EnumMap` 的 `values` 是实例方法，不接收参数，返回 `Collection<V>`。

```java
public Collection<V> values()
```

> 规范原文：Returns a Collection view of the values contained in this map. The returned collection obeys the general contract outlined in Map#values(). The collection's iterator will return the values in the order their corresponding keys appear in map, which is their natural order (the order in which the enum constants are declared)

## 返回值

a collection view of the values contained in this map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumMap#values}}

## 参见

- {{Jref java.util.EnumMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumMap#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumMap`](../index.md) —— 这个类型的全部成员