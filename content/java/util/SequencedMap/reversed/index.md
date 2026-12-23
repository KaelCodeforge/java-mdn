---
title: reversed()
compat: java.util.SequencedMap#reversed
generated: true
---

# reversed()

```java
public abstract SequencedMap<K, V> reversed()
```

## 描述

返回逆向遇到顺序的视图

`SequencedMap` 的 `reversed` 是实例方法，不接收参数，返回 `SequencedMap<K, V>`。

> 规范原文：Returns a reverse-ordered &lt;a href="Collection.html#view"&gt;view&lt;/a&gt; of this map. The encounter order of mappings in the returned view is the inverse of the encounter order of mappings in this map. The reverse ordering affects all order-sensitive operations, including those on the view collections of the returned view. If the implementation permits modifications to this view, the modifica…

## 返回值

a reverse-ordered view of this map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SequencedMap#reversed}}

## 参见

- {{Jref java.util.SequencedMap#firstEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SequencedMap#lastEntry}} —— 同类的方法，放在一起看更清楚
- [`SequencedMap`](../index.md) —— 这个类型的全部成员