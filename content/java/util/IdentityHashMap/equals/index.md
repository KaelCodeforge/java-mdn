---
title: equals()
compat: java.util.IdentityHashMap#equals
generated: true
---

# equals()

`IdentityHashMap` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Compares the specified object with this map for equality. Returns true if the given object is also a map and the two maps represent identical object-reference mappings. More formally, this map is equal to another map m if and only if this.entrySet().equals(m.entrySet()). Owing to the reference-equality-based semantics of this map it is possible that the symmetry and transitivity requirements of th…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>object to be compared for equality with this map</dd>
</dl>

## 返回值

true if the specified object is equal to this map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.IdentityHashMap#equals}}

## 参见

- {{Jref java.util.IdentityHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.IdentityHashMap#clone}} —— 同类的方法，放在一起看更清楚
- [`IdentityHashMap`](../index.md) —— 这个类型的全部成员