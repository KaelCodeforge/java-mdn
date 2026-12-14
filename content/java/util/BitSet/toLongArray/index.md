---
title: toLongArray()
compat: java.util.BitSet#toLongArray
generated: true
---

# toLongArray()

`BitSet` 的 `toLongArray` 是实例方法，不接收参数，返回 `long[]`。

```java
public long[] toLongArray()
```

> 规范原文：Returns a new long array containing all the bits in this bit set. More precisely, if &lt;br&gt;long[] longs = s.toLongArray(); &lt;br&gt;then longs.length == (s.length()+63)/64 and &lt;br&gt;s.get(n) == ((longs[n/64] & (1L&lt;&lt;(n%64))) != 0) &lt;br&gt;for all n &lt; 64 * longs.length

## 返回值

a long array containing a little-endian representation of all the bits in this bit set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#toLongArray}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员