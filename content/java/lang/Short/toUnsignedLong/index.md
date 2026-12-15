---
title: toUnsignedLong()
compat: java.lang.Short#toUnsignedLong
generated: true
---

# toUnsignedLong()

`Short` 的 `toUnsignedLong` 是静态方法，接收 1 个参数，返回 `long`。

```java
public static long toUnsignedLong(short value)
```

> 规范原文：Converts the argument to a long by an unsigned conversion. In an unsigned conversion to a long, the high-order 48 bits of the long are zero and the low-order 16 bits are equal to the bits of the short argument. Consequently, zero and positive short values are mapped to a numerically equal long value and negative short values are mapped to a long value equal to the input plus 2&lt;sup&gt;16&lt;/sup…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to convert to an unsigned long</dd>
</dl>

## 返回值

the argument converted to long by an unsigned conversion

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Short#toUnsignedLong}}

## 参见

- {{Jref java.lang.Short#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Short#compare}} —— 同类的方法，放在一起看更清楚
- [`Short`](../index.md) —— 这个类型的全部成员