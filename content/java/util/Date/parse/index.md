---
title: parse()
compat: java.util.Date#parse
generated: true
---

# parse()

`Date` 的 `parse` 是静态方法，接收 1 个参数，返回 `long`。

```java
public static long parse(String string)
```

> 规范原文：Attempts to interpret the string s as a representation of a date and time. If the attempt is successful, the time indicated is returned represented as the distance, measured in milliseconds, of that time from the epoch (00:00:00 GMT on January 1, 1970). If the attempt fails, an IllegalArgumentException is thrown. It accepts many syntaxes; in particular, it recognizes the IETF standard date syntax:…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>a string to be parsed as a date</dd>
</dl>

## 返回值

the number of milliseconds since January 1, 1970, 00:00:00 GMT represented by the string argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#parse}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员