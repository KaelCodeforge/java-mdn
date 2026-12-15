---
title: SimpleTimeZone(...)
compat: java.util.SimpleTimeZone#constructors
generated: true
---

# SimpleTimeZone(...)

`SimpleTimeZone` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public SimpleTimeZone(int rawOffset, String zoneId)
public SimpleTimeZone(int rawOffset, String zoneId, int startMonth, int startDay, int startDayOfWeek, int startTime, int endMonth, int endDay, int endDayOfWeek, int endTime)
public SimpleTimeZone(int rawOffset, String zoneId, int startMonth, int startDay, int startDayOfWeek, int startTime, int endMonth, int endDay, int endDayOfWeek, int endTime, int daylightSavings)
public SimpleTimeZone(int rawOffset, String zoneId, int startMonth, int startDay, int startDayOfWeek, int startTime, int startTimeMode, int endMonth, int endDay, int endDayOfWeek, int endTime, int endTimeMode, int daylightSavings)
```

> 规范原文：SimpleTimeZone is a concrete subclass of TimeZone that represents a time zone for use with a Gregorian calendar. The class holds an offset from GMT, called raw offset, and start and end rules for a daylight saving time schedule. Since it only holds single values for each, it cannot handle historical changes in the offset from GMT and the daylight saving schedule, except that the setStartYear metho…

> 其余重载：Constructs a SimpleTimeZone with the given base time zone offset from GMT, time zone ID, and rules for starting and ending the daylight time. Both startTime and endTime are specified to be represented in the wall clock time. The amount of daylight saving is assumed to be 3600000 milliseconds (i.e.…

> 其余重载：Constructs a SimpleTimeZone with the given base time zone offset from GMT, time zone ID, and rules for starting and ending the daylight time. Both startTime and endTime are assumed to be represented in the wall clock time. This constructor is equivalent to: &lt;pre&gt; SimpleTimeZone(rawOffset, ID…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>rawOffset</code></dt>
<dd>The given base time zone offset from GMT</dd>
<dt><code>zoneId</code></dt>
<dd>The time zone ID which is given to this object</dd>
<dt><code>startMonth</code></dt>
<dd>The daylight saving time starting month. Month is a MONTH field value (0-based. e.g., 0 fo…</dd>
<dt><code>startDay</code></dt>
<dd>The day of the month on which the daylight saving time starts. See the class description f…</dd>
<dt><code>startDayOfWeek</code></dt>
<dd>The daylight saving time starting day-of-week. See the class description for the special c…</dd>
<dt><code>startTime</code></dt>
<dd>The daylight saving time starting time in local wall clock time (in milliseconds within th…</dd>
<dt><code>endMonth</code></dt>
<dd>The daylight saving time ending month. Month is a MONTH field value (0-based. e.g., 9 for…</dd>
<dt><code>endDay</code></dt>
<dd>The day of the month on which the daylight saving time ends. See the class description for…</dd>
<dt><code>endDayOfWeek</code></dt>
<dd>The daylight saving time ending day-of-week. See the class description for the special cas…</dd>
<dt><code>endTime</code></dt>
<dd>The daylight saving ending time in local wall clock time, (in milliseconds within the day)…</dd>
<dt><code>daylightSavings</code></dt>
<dd>The amount of time in milliseconds saved during daylight saving time</dd>
<dt><code>startTimeMode</code></dt>
<dd>The mode of the start time specified by startTime</dd>
<dt><code>endTimeMode</code></dt>
<dd>The mode of the end time specified by endTime</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SimpleTimeZone#SimpleTimeZone-int-String, java.util.SimpleTimeZone#SimpleTimeZone-int-String-int-int-int-int-int-int-int-int, java.util.SimpleTimeZone#SimpleTimeZone-int-String-int-int-int-int-int-int-int-int-int, java.util.SimpleTimeZone#SimpleTimeZone-int-String-int-int-int-int-int-int-int-int-int-int-int}}

## 参见

- {{Jref java.util.SimpleTimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SimpleTimeZone#equals}} —— 同类的方法，放在一起看更清楚
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员