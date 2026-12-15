---
title: remove()
compat: java.util.Map#remove
generated: true
---

# remove()

按键删，或键和值都匹配才删

`Map` 的 `remove` 是实例方法，接收 1 个参数，返回 `V`，共 2 个重载。

```java
public abstract V remove(Object key)
public boolean remove(Object key, Object value)
```

> 规范原文：Removes the entry for the specified key only if it is currently mapped to the specified value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>key with which the specified value is associated</dd>
<dt><code>value</code></dt>
<dd>value expected to be associated with the specified key</dd>
</dl>

## 返回值

true if the value was removed

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the remove operation is not supported by this map (&lt;a href="/jav… | `UnsupportedOperationException` |
| if the key or value is of an inappropriate type for this map (&lt;a hr… | `ClassCastException` |
| if the specified key or value is null, and this map does not permit nu… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Map#remove-Object, java.util.Map#remove-Object-Object}}

## 参见

- {{Jref java.util.Map#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Map#compute}} —— 同类的方法，放在一起看更清楚
- [`Map`](../index.md) —— 这个类型的全部成员