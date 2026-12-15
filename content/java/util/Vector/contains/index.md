---
title: contains()
compat: java.util.Vector#contains
generated: true
---

# contains()

`Vector` 的 `contains` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean contains(Object object)
```

> 规范原文：Returns true if this vector contains the specified element. More formally, returns true if and only if this vector contains at least one element e such that (o==null ? e==null : o.equals(e))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>element whose presence in this vector is to be tested</dd>
</dl>

## 返回值

true if this vector contains the specified element

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#contains}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员