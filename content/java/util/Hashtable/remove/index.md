---
title: remove()
compat: java.util.Hashtable#remove
generated: true
---

# remove()

`Hashtable` 的 `remove` 是实例方法，接收 1 个参数，返回 `V`，共 2 个重载。

```java
public V remove(Object key)
public boolean remove(Object key, Object value)
```

> 规范原文：Removes the key (and its corresponding value) from this hashtable. This method does nothing if the key is not in the hashtable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the key that needs to be removed</dd>
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

the value to which the key had been mapped in this hashtable, or null if the key did not have a mapping

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the key is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Hashtable#remove-Object, java.util.Hashtable#remove-Object-Object}}

## 参见

- {{Jref java.util.Hashtable#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Hashtable#clone}} —— 同类的方法，放在一起看更清楚
- [`Hashtable`](../index.md) —— 这个类型的全部成员