---
title: toUnsignedInt()
compat: java.lang.Short#toUnsignedInt
generated: true
---

# toUnsignedInt()

`Short` 的 `toUnsignedInt` 是静态方法，接收 1 个参数，返回 `int`。

```java
public static int toUnsignedInt(short value)
```

> 规范原文：Converts the argument to an int by an unsigned conversion. In an unsigned conversion to an int, the high-order 16 bits of the int are zero and the low-order 16 bits are equal to the bits of the short argument. Consequently, zero and positive short values are mapped to a numerically equal int value and negative short values are mapped to an int value equal to the input plus 2&lt;sup&gt;16&lt;/sup&g…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to convert to an unsigned int</dd>
</dl>

## 返回值

the argument converted to int by an unsigned conversion

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Short#toUnsignedInt}}

## 参见

- {{Jref java.lang.Short#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Short#compare}} —— 同类的方法，放在一起看更清楚
- [`Short`](../index.md) —— 这个类型的全部成员