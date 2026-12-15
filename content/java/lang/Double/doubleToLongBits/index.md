---
title: doubleToLongBits()
compat: java.lang.Double#doubleToLongBits
generated: true
---

# doubleToLongBits()

`Double` 的 `doubleToLongBits` 是静态方法，接收 1 个参数，返回 `long`。

```java
public static long doubleToLongBits(double value)
```

> 规范原文：Returns a representation of the specified floating-point value according to the IEEE 754 floating-point "double format" bit layout. Bit 63 (the bit that is selected by the mask 0x8000000000000000L) represents the sign of the floating-point number. Bits 62-52 (the bits that are selected by the mask 0x7ff0000000000000L) represent the exponent. Bits 51-0 (the bits that are selected by the mask 0x000f…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a double precision floating-point number</dd>
</dl>

## 返回值

the bits that represent the floating-point number

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Double#doubleToLongBits}}

## 参见

- {{Jref java.lang.Double#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Double#compare}} —— 同类的方法，放在一起看更清楚
- [`Double`](../index.md) —— 这个类型的全部成员