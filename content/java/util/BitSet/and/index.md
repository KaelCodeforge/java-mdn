---
title: and()
compat: java.util.BitSet#and
generated: true
---

# and()

`BitSet` 的 `and` 是实例方法，接收 1 个参数。

```java
public void and(java.util.BitSet set)
```

> 规范原文：Performs a logical AND of this target bit set with the argument bit set. This bit set is modified so that each bit in it has the value true if and only if it both initially had the value true and the corresponding bit in the bit set argument also had the value true

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>set</code></dt>
<dd>a bit set</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#and}}

## 参见

- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#cardinality}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员