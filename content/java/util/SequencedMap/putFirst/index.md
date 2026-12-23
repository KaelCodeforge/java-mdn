---
title: putFirst()
compat: java.util.SequencedMap#putFirst
generated: true
---

# putFirst()

```java
public V putFirst(K key, V value)
```

## 描述

把键值对放到映射的最前面

`SequencedMap` 的 `putFirst` 是实例方法，接收 2 个参数，返回 `V`。

> 规范原文：Inserts the given mapping into the map if it is not already present, or replaces the value of a mapping if it is already present (optional operation). After this operation completes normally, the given mapping will be present in this map, and it will be the first mapping in this map's encounter order

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the key</dd>
<dt><code>value</code></dt>
<dd>the value</dd>
</dl>

## 返回值

the value previously associated with k, or null if none

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this collection implementation does not support this operation | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SequencedMap#putFirst}}

## 参见

- {{Jref java.util.SequencedMap#firstEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SequencedMap#lastEntry}} —— 同类的方法，放在一起看更清楚
- [`SequencedMap`](../index.md) —— 这个类型的全部成员