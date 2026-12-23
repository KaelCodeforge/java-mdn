---
title: fromHexDigitsToLong()
compat: java.util.HexFormat#fromHexDigitsToLong
generated: true
---

# fromHexDigitsToLong()

```java
public static long fromHexDigitsToLong(CharSequence string)
public static long fromHexDigitsToLong(CharSequence string, int fromIndex, int toIndex)
```

## 描述

把至多 16 个十六进制字符解析为 long

`HexFormat` 的 `fromHexDigitsToLong` 是静态方法，返回 `long`，共 2 个重载。

> 规范原文：Returns the long value parsed from a string of up to sixteen hexadecimal characters. The hexadecimal characters are parsed from most significant to least significant using #fromHexDigit(int) to form an unsigned value. The value is zero extended to 64 bits and is returned as a long

> 其余重载：Returns the long value parsed from a string range of up to sixteen hexadecimal characters. The characters in the range fromIndex to toIndex, exclusive, are parsed from most significant to least significant using #fromHexDigit(int) to form an unsigned value. The value is zero extended to 64 bits and…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>a CharSequence containing up to sixteen hexadecimal characters</dd>
<dt><code>fromIndex</code></dt>
<dd>the initial index of the range, inclusive</dd>
<dt><code>toIndex</code></dt>
<dd>the final index of the range, exclusive</dd>
</dl>

## 返回值

- the value parsed from the string
- the value parsed from the string range

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the string length is greater than sixteen (16) or if any of the cha… | `IllegalArgumentException` |
| if the range is out of bounds for the CharSequence | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#fromHexDigitsToLong-CharSequence, java.util.HexFormat#fromHexDigitsToLong-CharSequence-int-int}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#equals}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员