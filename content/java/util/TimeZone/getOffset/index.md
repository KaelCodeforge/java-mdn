---
title: getOffset()
compat: java.util.TimeZone#getOffset
generated: true
---

# getOffset()

`TimeZone` 的 `getOffset` 是实例方法，接收 6 个参数，返回 `int`，共 2 个重载。

```java
public abstract int getOffset(int era, int year, int month, int day, int dayOfWeek, int milliseconds)
public int getOffset(long date)
```

> 规范原文：Returns the offset of this time zone from UTC at the specified date. If Daylight Saving Time is in effect at the specified date, the offset value is adjusted with the amount of daylight saving. This method returns a historically correct offset value if an underlying TimeZone implementation subclass supports historical Daylight Saving Time schedule and GMT offset changes

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>era</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>year</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>month</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>day</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>dayOfWeek</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>milliseconds</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>date</code></dt>
<dd>the date represented in milliseconds since January 1, 1970 00:00:00 GMT</dd>
</dl>

## 返回值

the amount of time in milliseconds to add to UTC to get local time

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#getOffset-int-int-int-int-int-int, java.util.TimeZone#getOffset-long}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getAvailableIDs}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员