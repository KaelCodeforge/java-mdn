---
title: xor()
compat: java.util.BitSet#xor
generated: true
---

# xor()

`BitSet` 的 `xor` 是实例方法，接收 1 个参数。

```java
public void xor(java.util.BitSet set)
```

> 规范原文：Performs a logical XOR of this bit set with the bit set argument. This bit set is modified so that a bit in it has the value true if and only if one of the following statements holds: &lt;ul&gt; &lt;li&gt;The bit initially has the value true, and the corresponding bit in the argument has the value false. &lt;li&gt;The bit initially has the value false, and the corresponding bit in the argument has…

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

{{Compat java.util.BitSet#xor}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员