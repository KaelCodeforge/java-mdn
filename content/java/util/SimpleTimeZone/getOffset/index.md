---
title: getOffset()
compat: java.util.SimpleTimeZone#getOffset
generated: true
---

# getOffset()

`SimpleTimeZone` 的 `getOffset` 是实例方法，返回 `int`，共 2 个重载。

```java
public int getOffset(int era, int year, int month, int day, int dayOfWeek, int milliseconds)
public int getOffset(long date)
```

> 规范原文：Returns the difference in milliseconds between local time and UTC, taking into account both the raw offset and the effect of daylight saving, for the specified date and time. This method assumes that the start and end month are distinct. It also uses a default GregorianCalendar object as its underlying calendar, such as for determining leap years. Do not use the result of this method with a calend…

> 其余重载：Returns the offset of this time zone from UTC at the given time. If daylight saving time is in effect at the given time, the offset value is adjusted with the amount of daylight saving

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>era</code></dt>
<dd>The era of the given date</dd>
<dt><code>year</code></dt>
<dd>The year in the given date</dd>
<dt><code>month</code></dt>
<dd>The month in the given date. Month is 0-based. e.g., 0 for January</dd>
<dt><code>day</code></dt>
<dd>The day-in-month of the given date</dd>
<dt><code>dayOfWeek</code></dt>
<dd>The day-of-week of the given date</dd>
<dt><code>milliseconds</code></dt>
<dd>The milliseconds in day in standard local time</dd>
<dt><code>date</code></dt>
<dd>the time at which the time zone offset is found</dd>
</dl>

## 返回值

- The milliseconds to add to UTC to get local time
- the amount of time in milliseconds to add to UTC to get local time

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SimpleTimeZone#getOffset-int-int-int-int-int-int, java.util.SimpleTimeZone#getOffset-long}}

## 参见

- {{Jref java.util.SimpleTimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SimpleTimeZone#equals}} —— 同类的方法，放在一起看更清楚
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员