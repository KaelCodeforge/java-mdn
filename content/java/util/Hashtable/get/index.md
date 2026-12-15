---
title: get()
compat: java.util.Hashtable#get
generated: true
---

# get()

`Hashtable` 的 `get` 是实例方法，接收 1 个参数，返回 `V`。

```java
public V get(Object key)
```

> 规范原文：Returns the value to which the specified key is mapped, or null if this map contains no mapping for the key. More formally, if this map contains a mapping from a key k to a value v such that (key.equals(k)), then this method returns v; otherwise it returns null. (There can be at most one such mapping.)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the key whose associated value is to be returned</dd>
</dl>

## 返回值

the value to which the specified key is mapped, or null if this map contains no mapping for the key

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified key is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Hashtable#get}}

## 参见

- {{Jref java.util.Hashtable#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Hashtable#clone}} —— 同类的方法，放在一起看更清楚
- [`Hashtable`](../index.md) —— 这个类型的全部成员