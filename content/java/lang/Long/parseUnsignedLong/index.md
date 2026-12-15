---
title: parseUnsignedLong()
compat: java.lang.Long#parseUnsignedLong
generated: true
---

# parseUnsignedLong()

`Long` 的 `parseUnsignedLong` 是静态方法，接收 1 个参数，返回 `long`，共 2 个重载。

```java
public static long parseUnsignedLong(String str)
public static long parseUnsignedLong(String str, int radix)
```

> 规范原文：Parses the string argument as an unsigned decimal long. The characters in the string must all be decimal digits, except that the first character may be an an ASCII plus sign '+' ('\u005Cu002B'). The resulting integer value is returned, exactly as if the argument and the radix 10 were given as arguments to the int) method

> 其余重载：Parses the string argument as an unsigned long in the radix specified by the second argument. An unsigned integer maps the values usually associated with negative numbers to positive numbers larger than MAX_VALUE. The characters in the string must all be digits of the specified radix (as determined…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>a String containing the unsigned long representation to be parsed</dd>
<dt><code>radix</code></dt>
<dd>the radix to be used while parsing s</dd>
</dl>

## 返回值

- the unsigned long value represented by the decimal string argument
- the unsigned long represented by the string argument in the specified radix

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the string does not contain a parsable unsigned integer | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#parseUnsignedLong-String, java.lang.Long#parseUnsignedLong-String-int}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员