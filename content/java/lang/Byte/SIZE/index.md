---
title: SIZE
compat: java.lang.Byte#SIZE
generated: true
---

# SIZE

`Byte` 的 `SIZE` 字段，类型 `int`，不可变，属于类本身。

```java
public static final int SIZE
```

> 规范原文：Converts the argument to a long by an unsigned conversion. In an unsigned conversion to a long, the high-order 56 bits of the long are zero and the low-order 8 bits are equal to the bits of the byte argument. Consequently, zero and positive byte values are mapped to a numerically equal long value and negative byte values are mapped to a long value equal to the input plus 2&lt;sup&gt;8&lt;/sup&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>x</code></dt>
<dd>the value to convert to an unsigned long</dd>
</dl>

## 字段值

类型 `int`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Byte#SIZE}}

## 参见

- {{Jref java.lang.Byte#BYTES}} —— 同类的字段，放在一起看更清楚
- {{Jref java.lang.Byte#MAX_VALUE}} —— 同类的字段，放在一起看更清楚
- [`Byte`](../index.md) —— 这个类型的全部成员