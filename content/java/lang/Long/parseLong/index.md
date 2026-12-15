---
title: parseLong()
compat: java.lang.Long#parseLong
generated: true
---

# parseLong()

`Long` 的 `parseLong` 是静态方法，返回 `long`，共 2 个重载。

```java
public static long parseLong(String string)
public static long parseLong(String string, int radix)
```

> 规范原文：Parses the string argument as a signed decimal long. The characters in the string must all be decimal digits, except that the first character may be an ASCII minus sign '-' (\u005Cu002D') to indicate a negative value or an ASCII plus sign '+' ('\u005Cu002B') to indicate a positive value. The resulting long value is returned, exactly as if the argument and the radix 10 were given as arguments to th…

> 其余重载：Parses the string argument as a signed long in the radix specified by the second argument. The characters in the string must all be digits of the specified radix (as determined by whether int) returns a nonnegative value), except that the first character may be an ASCII minus sign '-' ('\u005Cu002D'…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>a String containing the long representation to be parsed</dd>
<dt><code>radix</code></dt>
<dd>the radix to be used while parsing s</dd>
</dl>

## 返回值

- the long represented by the argument in decimal
- the long represented by the string argument in the specified radix

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the string does not contain a parsable long | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#parseLong-String, java.lang.Long#parseLong-String-int}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员