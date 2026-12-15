---
title: rotateRight()
compat: java.lang.Long#rotateRight
generated: true
---

# rotateRight()

`Long` 的 `rotateRight` 是静态方法，接收 2 个参数，返回 `long`。

```java
public static long rotateRight(long value, int distance)
```

> 规范原文：Returns the value obtained by rotating the two's complement binary representation of the specified long value right by the specified number of bits. (Bits shifted out of the right hand, or low-order, side reenter on the left, or high-order.) Note that right rotation with a negative distance is equivalent to left rotation: rotateRight(val, -distance) == rotateLeft(val, distance). Note also that rot…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value whose bits are to be rotated right</dd>
<dt><code>distance</code></dt>
<dd>the number of bit positions to rotate right</dd>
</dl>

## 返回值

the value obtained by rotating the two's complement binary representation of the specified long value right by the specified number of bits

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#rotateRight}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员