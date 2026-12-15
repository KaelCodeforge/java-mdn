---
title: getOrDefault()
compat: java.util.Map#getOrDefault
generated: true
---

# getOrDefault()

按键取值，没有映射时给一个默认值

`Map` 的 `getOrDefault` 是实例方法，接收 2 个参数，返回 `V`。

```java
public V getOrDefault(Object key, V defaultValue)
```

> 规范原文：Returns the value to which the specified key is mapped, or defaultValue if this map contains no mapping for the key

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the key whose associated value is to be returned</dd>
<dt><code>defaultValue</code></dt>
<dd>the default mapping of the key</dd>
</dl>

## 返回值

the value to which the specified key is mapped, or defaultValue if this map contains no mapping for the key

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the key is of an inappropriate type for this map (&lt;a href="/java… | `ClassCastException` |
| if the specified key is null and this map does not permit null keys (&… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Map#getOrDefault}}

## 参见

- {{Jref java.util.Map#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Map#compute}} —— 同类的方法，放在一起看更清楚
- [`Map`](../index.md) —— 这个类型的全部成员