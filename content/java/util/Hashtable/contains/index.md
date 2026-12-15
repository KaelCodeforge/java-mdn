---
title: contains()
compat: java.util.Hashtable#contains
generated: true
---

# contains()

`Hashtable` 的 `contains` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean contains(Object value)
```

> 规范原文：Tests if some key maps into the specified value in this hashtable. This operation is more expensive than the #containsKey containsKey method. Note that this method is identical in functionality to containsValue, (which is part of the Map interface in the collections framework)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a value to search for</dd>
</dl>

## 返回值

true if and only if some key maps to the value argument in this hashtable as determined by the equals method; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Hashtable#contains}}

## 参见

- {{Jref java.util.Hashtable#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Hashtable#clone}} —— 同类的方法，放在一起看更清楚
- [`Hashtable`](../index.md) —— 这个类型的全部成员