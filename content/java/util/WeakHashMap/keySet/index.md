---
title: keySet()
compat: java.util.WeakHashMap#keySet
generated: true
---

# keySet()

`WeakHashMap` 的 `keySet` 是实例方法，不接收参数，返回 `Set<K>`。

```java
public Set<K> keySet()
```

> 规范原文：Returns a Set view of the keys contained in this map. The set is backed by the map, so changes to the map are reflected in the set, and vice-versa. If the map is modified while an iteration over the set is in progress (except through the iterator's own remove operation), the results of the iteration are undefined. The set supports element removal, which removes the corresponding mapping from the m…

## 返回值

返回 `Set<K>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.WeakHashMap#keySet}}

## 参见

- {{Jref java.util.WeakHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.WeakHashMap#containsKey}} —— 同类的方法，放在一起看更清楚
- [`WeakHashMap`](../index.md) —— 这个类型的全部成员