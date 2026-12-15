---
title: get()
compat: java.util.BitSet#get
generated: true
---

# get()

`BitSet` 的 `get` 是实例方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public boolean get(int bitIndex)
public BitSet get(int fromIndex, int toIndex)
```

> 规范原文：Returns the value of the bit with the specified index. The value is true if the bit with the index bitIndex is currently set in this BitSet; otherwise, the result is false

> 其余重载：Returns a new BitSet composed of bits from this BitSet from fromIndex (inclusive) to toIndex (exclusive)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>bitIndex</code></dt>
<dd>the bit index</dd>
<dt><code>fromIndex</code></dt>
<dd>index of the first bit to include</dd>
<dt><code>toIndex</code></dt>
<dd>index after the last bit to include</dd>
</dl>

## 返回值

- the value of the bit with the specified index
- a new BitSet from a range of this BitSet

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified index is negative | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#get-int, java.util.BitSet#get-int-int}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员