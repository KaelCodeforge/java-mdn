---
title: values()
compat: java.util.LinkedHashMap#values
generated: true
---

# values()

`LinkedHashMap` 的 `values` 是实例方法，不接收参数，返回 `Collection<V>`。

```java
public Collection<V> values()
```

> 规范原文：Returns a Collection view of the values contained in this map. The collection is backed by the map, so changes to the map are reflected in the collection, and vice-versa. If the map is modified while an iteration over the collection is in progress (except through the iterator's own remove operation), the results of the iteration are undefined. The collection supports element removal, which removes…

## 返回值

a view of the values contained in this map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedHashMap#values}}

## 参见

- {{Jref java.util.LinkedHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedHashMap#containsValue}} —— 同类的方法，放在一起看更清楚
- [`LinkedHashMap`](../index.md) —— 这个类型的全部成员