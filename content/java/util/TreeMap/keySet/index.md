---
title: keySet()
compat: java.util.TreeMap#keySet
generated: true
---

# keySet()

`TreeMap` 的 `keySet` 是实例方法，不接收参数，返回 `Set<K>`。

```java
public Set<K> keySet()
```

> 规范原文：Returns a Set view of the keys contained in this map. The set's iterator returns the keys in ascending order. The set's spliterator is &lt;a href="Spliterator.html#binding"&gt;late-binding&lt;/a&gt;, fail-fast, and additionally reports Spliterator#SORTED and Spliterator#ORDERED with an encounter order that is ascending key order. The spliterator's comparator (see java.util.Spliterator#getComparato…

## 返回值

返回 `Set<K>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeMap#keySet}}

## 参见

- {{Jref java.util.TreeMap#ceilingEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeMap#ceilingKey}} —— 同类的方法，放在一起看更清楚
- [`TreeMap`](../index.md) —— 这个类型的全部成员