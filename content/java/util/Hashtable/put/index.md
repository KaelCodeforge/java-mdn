---
title: put()
compat: java.util.Hashtable#put
generated: true
---

# put()

`Hashtable` 的 `put` 是实例方法，接收 2 个参数，返回 `V`。

```java
public V put(K key, V value)
```

> 规范原文：Maps the specified key to the specified value in this hashtable. Neither the key nor the value can be null. The value can be retrieved by calling the get method with a key that is equal to the original key

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the hashtable key</dd>
<dt><code>value</code></dt>
<dd>the value</dd>
</dl>

## 返回值

the previous value of the specified key in this hashtable, or null if it did not have one

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Hashtable#put}}

## 参见

- {{Jref java.util.Hashtable#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Hashtable#clone}} —— 同类的方法，放在一起看更清楚
- [`Hashtable`](../index.md) —— 这个类型的全部成员