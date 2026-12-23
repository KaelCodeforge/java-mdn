---
title: toHexDigits()
compat: java.util.HexFormat#toHexDigits
generated: true
---

# toHexDigits()

```java
public A toHexDigits(A outputStream, byte value)
public String toHexDigits(byte value)
public String toHexDigits(char value)
public String toHexDigits(int value)
public String toHexDigits(long value)
public String toHexDigits(long value, int digits)
public String toHexDigits(short value)
```

## 描述

返回单个数值的定长十六进制字符，或把两个字符追加到 Appendable

`HexFormat` 的 `toHexDigits` 是实例方法，共 7 个重载。

> 规范原文：Appends two hexadecimal characters for the byte value to the Appendable. Each nibble (4 bits) from most significant to least significant of the value is formatted as if by toLowHexDigit(nibble). The hexadecimal characters are appended in one or more calls to the Appendable methods. The delimiter, prefix and suffix are not used

> 其余重载：Returns the two hexadecimal characters for the byte value. Each nibble (4 bits) from most significant to least significant of the value is formatted as if by toLowHexDigit(nibble). The delimiter, prefix and suffix are not used

> 其余重载：Returns the four hexadecimal characters for the char value. Each nibble (4 bits) from most significant to least significant of the value is formatted as if by toLowHexDigit(nibble). The delimiter, prefix and suffix are not used

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>an Appendable, non-null</dd>
<dt><code>value</code></dt>
<dd>a byte value</dd>
<dt><code>digits</code></dt>
<dd>the number of hexadecimal digits to return, 0 to 16</dd>
</dl>

## 返回值

- the Appendable
- the two hexadecimal characters for the byte value
- the four hexadecimal characters for the char value
- the eight hexadecimal characters for the int value
- the sixteen hexadecimal characters for the long value
- the hexadecimal characters for the long value
- the four hexadecimal characters for the short value

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if an I/O exception occurs appending to the output | `UncheckedIOException` |
| if digits is negative or greater than 16 | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#toHexDigits-T-byte, java.util.HexFormat#toHexDigits-byte, java.util.HexFormat#toHexDigits-char, java.util.HexFormat#toHexDigits-int, java.util.HexFormat#toHexDigits-long, java.util.HexFormat#toHexDigits-long-int, java.util.HexFormat#toHexDigits-short}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#equals}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员