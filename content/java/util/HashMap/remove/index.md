---
title: remove()
compat: java.util.HashMap#remove
generated: true
---

# remove()

`HashMap` 的 `remove` 是实例方法，接收 1 个参数，返回 `V`，共 2 个重载。

```java
public V remove(Object key)
public boolean remove(Object key, Object value)
```

> 规范原文：Removes the mapping for the specified key from this map if present

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>key whose mapping is to be removed from the map</dd>
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

the previous value associated with key, or null if there was no mapping for key. (A null return can also indicate that the map previously associated null with key.)

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HashMap#remove-Object, java.util.HashMap#remove-Object-Object}}

## 参见

- {{Jref java.util.HashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HashMap#clone}} —— 同类的方法，放在一起看更清楚
- [`HashMap`](../index.md) —— 这个类型的全部成员