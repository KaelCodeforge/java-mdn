---
title: values()
compat: java.util.TreeMap#values
generated: true
---

# values()

`TreeMap` 的 `values` 是实例方法，不接收参数，返回 `Collection<V>`。

```java
public Collection<V> values()
```

> 规范原文：Returns a Collection view of the values contained in this map. The collection's iterator returns the values in ascending order of the corresponding keys. The collection's spliterator is &lt;a href="Spliterator.html#binding"&gt;late-binding&lt;/a&gt;, fail-fast, and additionally reports Spliterator#ORDERED with an encounter order that is ascending order of the corresponding keys. The collection is…

## 返回值

返回 `Collection<V>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeMap#values}}

## 参见

- {{Jref java.util.TreeMap#ceilingEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeMap#ceilingKey}} —— 同类的方法，放在一起看更清楚
- [`TreeMap`](../index.md) —— 这个类型的全部成员