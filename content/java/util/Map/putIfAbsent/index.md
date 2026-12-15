---
title: putIfAbsent()
compat: java.util.Map#putIfAbsent
generated: true
---

# putIfAbsent()

键还没有映射时才放，返回键当前的值

`Map` 的 `putIfAbsent` 是实例方法，接收 2 个参数，返回 `V`。

```java
public V putIfAbsent(K key, V value)
```

> 规范原文：If the specified key is not already associated with a value (or is mapped to null) associates it with the given value and returns null, else returns the current value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>key with which the specified value is to be associated</dd>
<dt><code>value</code></dt>
<dd>value to be associated with the specified key</dd>
</dl>

## 返回值

the previous value associated with the specified key, or null if there was no mapping for the key. (A null return can also indicate that the map previously associated null with the key, if the implementation supports null values.)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the put operation is not supported by this map (&lt;a href="/java/u… | `UnsupportedOperationException` |
| if the key or value is of an inappropriate type for this map (&lt;a hr… | `ClassCastException` |
| if the specified key or value is null, and this map does not permit nu… | `NullPointerException` |
| if some property of the specified key or value prevents it from being… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Map#putIfAbsent}}

## 参见

- {{Jref java.util.Map#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Map#compute}} —— 同类的方法，放在一起看更清楚
- [`Map`](../index.md) —— 这个类型的全部成员