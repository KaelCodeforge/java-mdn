---
title: containsValue()
compat: java.util.TreeMap#containsValue
generated: true
---

# containsValue()

`TreeMap` 的 `containsValue` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean containsValue(Object value)
```

> 规范原文：Returns true if this map maps one or more keys to the specified value. More formally, returns true if and only if this map contains at least one mapping to a value v such that (value==null ? v==null : value.equals(v)). This operation will probably require time linear in the map size for most implementations

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>value whose presence in this map is to be tested</dd>
</dl>

## 返回值

true if a mapping to value exists; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeMap#containsValue}}

## 参见

- {{Jref java.util.TreeMap#ceilingEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeMap#ceilingKey}} —— 同类的方法，放在一起看更清楚
- [`TreeMap`](../index.md) —— 这个类型的全部成员