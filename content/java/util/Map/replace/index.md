---
title: replace()
compat: java.util.Map#replace
generated: true
---

# replace()

键存在才替换值，或旧值匹配才替换

`Map` 的 `replace` 是实例方法，接收 2 个参数，返回 `V`，共 2 个重载。

```java
public V replace(K key, V value)
public boolean replace(K key, V oldValue, V newValue)
```

> 规范原文：Replaces the entry for the specified key only if it is currently mapped to some value

> 其余重载：Replaces the entry for the specified key only if currently mapped to the specified value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>key with which the specified value is associated</dd>
<dt><code>value</code></dt>
<dd>value to be associated with the specified key</dd>
<dt><code>oldValue</code></dt>
<dd>value expected to be associated with the specified key</dd>
<dt><code>newValue</code></dt>
<dd>value to be associated with the specified key</dd>
</dl>

## 返回值

- the previous value associated with the specified key, or null if there was no mapping for the key. (A null return can also indicate that the map previously associated null with the key, if the impleme…
- true if the value was replaced

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the put operation is not supported by this map (&lt;a href="/java/u… | `UnsupportedOperationException` |
| if the class of the specified key or value prevents it from being stor… | `ClassCastException` |
| if the specified key or value is null, and this map does not permit nu… | `NullPointerException` |
| if some property of the specified key or value prevents it from being… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Map#replace-T-T, java.util.Map#replace-T-T-T}}

## 参见

- {{Jref java.util.Map#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Map#compute}} —— 同类的方法，放在一起看更清楚
- [`Map`](../index.md) —— 这个类型的全部成员