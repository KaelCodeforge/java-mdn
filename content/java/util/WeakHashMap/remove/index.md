---
title: remove()
compat: java.util.WeakHashMap#remove
generated: true
---

# remove()

`WeakHashMap` 的 `remove` 是实例方法，接收 1 个参数，返回 `V`。

```java
public V remove(Object key)
```

> 规范原文：Removes the mapping for a key from this weak hash map if it is present. More formally, if this map contains a mapping from key k to value v such that (key==null ? k==null : key.equals(k)), that mapping is removed. (The map can contain at most one such mapping.) Returns the value to which this map previously associated the key, or null if the map contained no mapping for the key. A return value of…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>key whose mapping is to be removed from the map</dd>
</dl>

## 返回值

the previous value associated with key, or null if there was no mapping for key

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.WeakHashMap#remove}}

## 参见

- {{Jref java.util.WeakHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.WeakHashMap#containsKey}} —— 同类的方法，放在一起看更清楚
- [`WeakHashMap`](../index.md) —— 这个类型的全部成员