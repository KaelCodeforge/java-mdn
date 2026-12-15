---
title: parseByte()
compat: java.lang.Byte#parseByte
generated: true
---

# parseByte()

`Byte` 的 `parseByte` 是静态方法，返回 `byte`，共 2 个重载。

```java
public static byte parseByte(String string)
public static byte parseByte(String string, int radix)
```

> 规范原文：Parses the string argument as a signed decimal byte. The characters in the string must all be decimal digits, except that the first character may be an ASCII minus sign '-' ('\u005Cu002D') to indicate a negative value or an ASCII plus sign '+' ('\u005Cu002B') to indicate a positive value. The resulting byte value is returned, exactly as if the argument and the radix 10 were given as arguments to t…

> 其余重载：Parses the string argument as a signed byte in the radix specified by the second argument. The characters in the string must all be digits, of the specified radix (as determined by whether java.lang.Character#digit(char, int) returns a nonnegative value) except that the first character may be an ASC…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>a String containing the byte representation to be parsed</dd>
<dt><code>radix</code></dt>
<dd>the radix to be used while parsing s</dd>
</dl>

## 返回值

- the byte value represented by the argument in decimal
- the byte value represented by the string argument in the specified radix

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the string does not contain a parsable byte | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Byte#parseByte-String, java.lang.Byte#parseByte-String-int}}

## 参见

- {{Jref java.lang.Byte#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Byte#compare}} —— 同类的方法，放在一起看更清楚
- [`Byte`](../index.md) —— 这个类型的全部成员