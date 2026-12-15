---
title: intersects()
compat: java.util.BitSet#intersects
generated: true
---

# intersects()

`BitSet` 的 `intersects` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean intersects(java.util.BitSet set)
```

> 规范原文：Returns true if the specified BitSet has any bits set to true that are also set to true in this BitSet

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>set</code></dt>
<dd>BitSet to intersect with</dd>
</dl>

## 返回值

boolean indicating whether this BitSet intersects the specified BitSet

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#intersects}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员