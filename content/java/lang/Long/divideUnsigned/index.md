---
title: divideUnsigned()
compat: java.lang.Long#divideUnsigned
generated: true
---

# divideUnsigned()

`Long` 的 `divideUnsigned` 是静态方法，接收 2 个参数，返回 `long`。

```java
public static long divideUnsigned(long dividend, long divisor)
```

> 规范原文：Returns the unsigned quotient of dividing the first argument by the second where each argument and the result is interpreted as an unsigned value. Note that in two's complement arithmetic, the three other basic arithmetic operations of add, subtract, and multiply are bit-wise identical if the two operands are regarded as both being signed or both being unsigned. Therefore separate addUnsigned, etc…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>the value to be divided</dd>
<dt><code>divisor</code></dt>
<dd>the value doing the dividing</dd>
</dl>

## 返回值

the unsigned quotient of the first argument divided by the second argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#divideUnsigned}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员