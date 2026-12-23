---
title: formatHex()
compat: java.util.HexFormat#formatHex
generated: true
---

# formatHex()

```java
public A formatHex(A outputStream, byte[] bytes)
public A formatHex(A outputStream, byte[] bytes, int fromIndex, int toIndex)
public String formatHex(byte[] bytes)
public String formatHex(byte[] bytes, int fromIndex, int toIndex)
```

## 描述

把字节数组（或其区间）格式化为十六进制字符串，或追加到 Appendable

`HexFormat` 的 `formatHex` 是实例方法，共 4 个重载。

> 规范原文：Appends formatted hexadecimal strings from a byte array to the Appendable. Each byte value is formatted as the prefix, two hexadecimal characters from uppercase or lowercase digits, and the suffix. A delimiter follows each formatted value, except the last. The formatted hexadecimal strings are appended in zero or more calls to the Appendable methods

> 其余重载：Appends formatted hexadecimal strings from a byte array range to the Appendable. Each byte value is formatted as the prefix, two hexadecimal characters from uppercase or lowercase digits, and the suffix. A delimiter follows each formatted value, except the last. The formatted hexadecimal strings are…

> 其余重载：Returns a hexadecimal string formatted from a byte array. Each byte value is formatted as the prefix, two hexadecimal characters from uppercase or lowercase digits, and the suffix. A delimiter follows each formatted value, except the last. The behavior is equivalent to bytes.length))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>an Appendable, non-null</dd>
<dt><code>bytes</code></dt>
<dd>a byte array</dd>
<dt><code>fromIndex</code></dt>
<dd>the initial index of the range, inclusive</dd>
<dt><code>toIndex</code></dt>
<dd>the final index of the range, exclusive</dd>
</dl>

## 返回值

- the Appendable
- a string hexadecimal formatting of the byte array
- a string hexadecimal formatting each byte of the array range

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if an I/O exception occurs appending to the output | `UncheckedIOException` |
| if the array range is out of bounds | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#formatHex-T-byte, java.util.HexFormat#formatHex-T-byte-int-int, java.util.HexFormat#formatHex-byte, java.util.HexFormat#formatHex-byte-int-int}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#equals}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员