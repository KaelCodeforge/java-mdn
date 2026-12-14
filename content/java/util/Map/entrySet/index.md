---
title: entrySet()
compat: java.util.Map#entrySet
generated: true
---

# entrySet()

拿到全部键值对的集合视图，同时要键和值时用它

`Map` 的 `entrySet` 是实例方法，不接收参数，返回 `Set<Map.Entry<K, V>>`。

```java
public abstract Set<Map.Entry<K, V>> entrySet()
```

## 返回值

返回 `Set<Map.Entry<K, V>>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Map#entrySet}}

## 参见

- {{Jref java.util.Map#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Map#compute}} —— 同类的方法，放在一起看更清楚
- [`Map`](../index.md) —— 这个类型的全部成员