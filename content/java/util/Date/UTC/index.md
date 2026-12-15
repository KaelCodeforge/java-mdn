---
title: UTC()
compat: java.util.Date#UTC
generated: true
---

# UTC()

`Date` 的 `UTC` 是静态方法，接收 6 个参数，返回 `long`。

```java
public static long UTC(int year, int month, int date, int hours, int minutes, int seconds)
```

> 规范原文：Determines the date and time based on the arguments. The arguments are interpreted as a year, month, day of the month, hour of the day, minute within the hour, and second within the minute, exactly as for the Date constructor with six arguments, except that the arguments are interpreted relative to UTC rather than to the local time zone. The time indicated is returned represented as the distance…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>year</code></dt>
<dd>the year minus 1900</dd>
<dt><code>month</code></dt>
<dd>the month between 0-11</dd>
<dt><code>date</code></dt>
<dd>the day of the month between 1-31</dd>
<dt><code>hours</code></dt>
<dd>the hours between 0-23</dd>
<dt><code>minutes</code></dt>
<dd>the minutes between 0-59</dd>
<dt><code>seconds</code></dt>
<dd>the seconds between 0-59</dd>
</dl>

## 返回值

the number of milliseconds since January 1, 1970, 00:00:00 GMT for the date and time specified by the arguments

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#UTC}}

## 参见

- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#before}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员