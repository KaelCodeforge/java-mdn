---
title: entrySet()
compat: java.util.IdentityHashMap#entrySet
generated: true
---

# entrySet()

`IdentityHashMap` 的 `entrySet` 是实例方法，不接收参数，返回 `Set<Map.Entry<K, V>>`。

```java
public Set<Map.Entry<K, V>> entrySet()
```

> 规范原文：Returns a Set view of the mappings contained in this map. Each element in the returned set is a reference-equality-based Map.Entry. The set is backed by the map, so changes to the map are reflected in the set, and vice-versa. If the map is modified while an iteration over the set is in progress, the results of the iteration are undefined. The set supports element removal, which removes the corresp…

## 返回值

a set view of the identity-mappings contained in this map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.IdentityHashMap#entrySet}}

## 参见

- {{Jref java.util.IdentityHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.IdentityHashMap#clone}} —— 同类的方法，放在一起看更清楚
- [`IdentityHashMap`](../index.md) —— 这个类型的全部成员