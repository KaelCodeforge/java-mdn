---
title: keySet()
compat: java.util.IdentityHashMap#keySet
generated: true
---

# keySet()

`IdentityHashMap` 的 `keySet` 是实例方法，不接收参数，返回 `Set<K>`。

```java
public Set<K> keySet()
```

> 规范原文：Returns an identity-based set view of the keys contained in this map. The set is backed by the map, so changes to the map are reflected in the set, and vice-versa. If the map is modified while an iteration over the set is in progress, the results of the iteration are undefined. The set supports element removal, which removes the corresponding mapping from the map, via the Iterator.remove, Set.remo…

## 返回值

an identity-based set view of the keys contained in this map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.IdentityHashMap#keySet}}

## 参见

- {{Jref java.util.IdentityHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.IdentityHashMap#clone}} —— 同类的方法，放在一起看更清楚
- [`IdentityHashMap`](../index.md) —— 这个类型的全部成员