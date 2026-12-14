---
title: toByteArray()
compat: java.util.BitSet#toByteArray
generated: true
---

# toByteArray()

`BitSet` 的 `toByteArray` 是实例方法，不接收参数，返回 `byte[]`。

```java
public byte[] toByteArray()
```

> 规范原文：Returns a new byte array containing all the bits in this bit set. More precisely, if &lt;br&gt;byte[] bytes = s.toByteArray(); &lt;br&gt;then bytes.length == (s.length()+7)/8 and &lt;br&gt;s.get(n) == ((bytes[n/8] & (1&lt;&lt;(n%8))) != 0) &lt;br&gt;for all n &lt; 8 * bytes.length

## 返回值

a byte array containing a little-endian representation of all the bits in this bit set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#toByteArray}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员