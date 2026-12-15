---
title: andNot()
compat: java.util.BitSet#andNot
generated: true
---

# andNot()

`BitSet` 的 `andNot` 是实例方法，接收 1 个参数。

```java
public void andNot(java.util.BitSet set)
```

> 规范原文：Clears all of the bits in this BitSet whose corresponding bit is set in the specified BitSet

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>set</code></dt>
<dd>the BitSet with which to mask this BitSet</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#andNot}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#cardinality}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员