---
title: valueOf()
compat: java.util.BitSet#valueOf
generated: true
---

# valueOf()

`BitSet` 的 `valueOf` 是静态方法，接收 1 个参数，返回 `BitSet`，共 4 个重载。

```java
public static BitSet valueOf(java.nio.ByteBuffer byteBuffer)
public static BitSet valueOf(java.nio.LongBuffer longBuffer)
public static BitSet valueOf(byte[] bytes)
public static BitSet valueOf(long[] longs)
```

> 规范原文：Returns a new bit set containing all the bits in the given byte buffer between its position and limit. More precisely, &lt;br&gt;BitSet.valueOf(bb).get(n) == ((bb.get(bb.position()+n/8) & (1&lt;&lt;(n%8))) != 0) &lt;br&gt;for all n &lt; 8 * bb.remaining(). The byte buffer is not modified by this method, and no reference to the buffer is retained by the bit set

> 其余重载：Returns a new bit set containing all the bits in the given long buffer between its position and limit. More precisely, &lt;br&gt;BitSet.valueOf(lb).get(n) == ((lb.get(lb.position()+n/64) & (1L&lt;&lt;(n%64))) != 0) &lt;br&gt;for all n &lt; 64 * lb.remaining(). The long buffer is not modified by this…

> 其余重载：Returns a new bit set containing all the bits in the given byte array. More precisely, &lt;br&gt;BitSet.valueOf(bytes).get(n) == ((bytes[n/8] & (1&lt;&lt;(n%8))) != 0) &lt;br&gt;for all n &lt; 8 * bytes.length. This method is equivalent to BitSet.valueOf(ByteBuffer.wrap(bytes))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>byteBuffer</code></dt>
<dd>a byte buffer containing a little-endian representation of a sequence of bits between its…</dd>
<dt><code>longBuffer</code></dt>
<dd>a long buffer containing a little-endian representation of a sequence of bits between its…</dd>
<dt><code>bytes</code></dt>
<dd>a byte array containing a little-endian representation of a sequence of bits to be used as…</dd>
<dt><code>longs</code></dt>
<dd>a long array containing a little-endian representation of a sequence of bits to be used as…</dd>
</dl>

## 返回值

- a BitSet containing all the bits in the buffer in the specified range
- a BitSet containing all the bits in the byte array
- a BitSet containing all the bits in the long array

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#valueOf-ByteBuffer, java.util.BitSet#valueOf-LongBuffer, java.util.BitSet#valueOf-byte, java.util.BitSet#valueOf-long}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员