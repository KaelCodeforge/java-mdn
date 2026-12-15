---
title: numberOfLeadingZeros()
compat: java.lang.Long#numberOfLeadingZeros
generated: true
---

# numberOfLeadingZeros()

`Long` 的 `numberOfLeadingZeros` 是静态方法，接收 1 个参数，返回 `int`。

```java
public static int numberOfLeadingZeros(long value)
```

> 规范原文：Returns the number of zero bits preceding the highest-order ("leftmost") one-bit in the two's complement binary representation of the specified long value. Returns 64 if the specified value has no one-bits in its two's complement representation, in other words if it is equal to zero. Note that this method is closely related to the logarithm base 2. For all positive long values x: &lt;ul&gt; &lt;li…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value whose number of leading zeros is to be computed</dd>
</dl>

## 返回值

the number of zero bits preceding the highest-order ("leftmost") one-bit in the two's complement binary representation of the specified long value, or 64 if the value is equal to zero

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#numberOfLeadingZeros}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员