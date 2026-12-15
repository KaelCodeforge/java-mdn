---
title: contains()
compat: java.util.HashSet#contains
generated: true
---

# contains()

`HashSet` 的 `contains` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean contains(Object object)
```

> 规范原文：Returns true if this set contains the specified element. More formally, returns true if and only if this set contains an element e such that (o==null ? e==null : o.equals(e))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>element whose presence in this set is to be tested</dd>
</dl>

## 返回值

true if this set contains the specified element

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HashSet#contains}}

## 参见

- {{Jref java.util.HashSet#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HashSet#clear}} —— 同类的方法，放在一起看更清楚
- [`HashSet`](../index.md) —— 这个类型的全部成员