---
title: add()
compat: java.util.HashSet#add
generated: true
---

# add()

`HashSet` 的 `add` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean add(E element)
```

> 规范原文：Adds the specified element to this set if it is not already present. More formally, adds the specified element e to this set if this set contains no element e2 such that (e==null ? e2==null : e.equals(e2)). If this set already contains the element, the call leaves the set unchanged and returns false

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>element to be added to this set</dd>
</dl>

## 返回值

true if this set did not already contain the specified element

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HashSet#add}}

## 参见

- {{Jref java.util.HashSet#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HashSet#clone}} —— 同类的方法，放在一起看更清楚
- [`HashSet`](../index.md) —— 这个类型的全部成员