---
title: parseHex()
compat: java.util.HexFormat#parseHex
generated: true
---

# parseHex()

```java
public byte[] parseHex(CharSequence string)
public byte[] parseHex(CharSequence string, int fromIndex, int toIndex)
public byte[] parseHex(char[] chars, int fromIndex, int toIndex)
```

## 描述

把十六进制字符串（或其区间、字符数组区间）解析为字节数组

`HexFormat` 的 `parseHex` 是实例方法，返回 `byte[]`，共 3 个重载。

> 规范原文：Returns a byte array containing hexadecimal values parsed from the string. Each byte value is parsed from the prefix, two case insensitive hexadecimal characters, and the suffix. A delimiter follows each formatted value, except the last. The delimiters, prefixes, and suffixes strings must be present; they may be empty strings. A valid string consists only of the above format

> 其余重载：Returns a byte array containing hexadecimal values parsed from a range of the string. Each byte value is parsed from the prefix, two case insensitive hexadecimal characters, and the suffix. A delimiter follows each formatted value, except the last. The delimiters, prefixes, and suffixes strings must…

> 其余重载：Returns a byte array containing hexadecimal values parsed from a range of the character array. Each byte value is parsed from the prefix, two case insensitive hexadecimal characters, and the suffix. A delimiter follows each formatted value, except the last. The delimiters, prefixes, and suffixes str…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>a string containing the byte values with prefix, hexadecimal digits, suffix, and delimiter…</dd>
<dt><code>fromIndex</code></dt>
<dd>the initial index of the range, inclusive</dd>
<dt><code>toIndex</code></dt>
<dd>the final index of the range, exclusive</dd>
<dt><code>chars</code></dt>
<dd>a character array range containing an even number of hexadecimal digits, delimiters, prefi…</dd>
</dl>

## 返回值

- a byte array with the values parsed from the string
- a byte array with the values parsed from the string range
- a byte array with the values parsed from the character array range

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the prefix or suffix is not present for each byte value, the byte v… | `IllegalArgumentException` |
| if the string range is out of bounds | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#parseHex-CharSequence, java.util.HexFormat#parseHex-CharSequence-int-int, java.util.HexFormat#parseHex-char-int-int}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#equals}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员