---
title: remove()
compat: java.util.EnumMap#remove
generated: true
---

# remove()

`EnumMap` 的 `remove` 是实例方法，接收 1 个参数，返回 `V`。

```java
public V remove(Object key)
```

> 规范原文：Removes the mapping for this key from this map if present

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the key whose mapping is to be removed from the map</dd>
</dl>

## 返回值

the previous value associated with specified key, or null if there was no entry for key. (A null return can also indicate that the map previously associated null with the specified key.)

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumMap#remove}}

## 参见

- {{Jref java.util.EnumMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumMap#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumMap`](../index.md) —— 这个类型的全部成员