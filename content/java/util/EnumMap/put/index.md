---
title: put()
compat: java.util.EnumMap#put
generated: true
---

# put()

`EnumMap` 的 `put` 是实例方法，接收 2 个参数，返回 `V`。

```java
public V put(K key, V value)
```

> 规范原文：Associates the specified value with the specified key in this map. If the map previously contained a mapping for this key, the old value is replaced

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the key with which the specified value is to be associated</dd>
<dt><code>value</code></dt>
<dd>the value to be associated with the specified key</dd>
</dl>

## 返回值

the previous value associated with specified key, or null if there was no mapping for key. (A null return can also indicate that the map previously associated null with the specified key.)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified key is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumMap#put}}

## 参见

- {{Jref java.util.EnumMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumMap#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumMap`](../index.md) —— 这个类型的全部成员