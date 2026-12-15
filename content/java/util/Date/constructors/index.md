---
title: Date(...)
compat: java.util.Date#constructors
generated: true
---

# Date(...)

`Date` 的构造器重载组，共 6 个重载，参数形状见下面的签名块。

```java
public Date()
public Date(String string)
public Date(int year, int month, int date)
public Date(int year, int month, int date, int hours, int minutes)
public Date(int year, int month, int date, int hours, int minutes, int seconds)
public Date(long date)
```

> 规范原文：Allocates a Date object and initializes it so that it represents the time at which it was allocated, measured to the nearest millisecond

> 其余重载：Allocates a Date object and initializes it so that it represents the date and time indicated by the string s, which is interpreted as if by the Date#parse method

> 其余重载：Allocates a Date object and initializes it so that it represents midnight, local time, at the beginning of the day specified by the year, month, and date arguments

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>a string representation of the date</dd>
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

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#Date, java.util.Date#Date-String, java.util.Date#Date-int-int-int, java.util.Date#Date-int-int-int-int-int, java.util.Date#Date-int-int-int-int-int-int, java.util.Date#Date-long}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员