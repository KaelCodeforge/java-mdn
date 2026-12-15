---
title: GregorianCalendar(...)
compat: java.util.GregorianCalendar#constructors
generated: true
---

# GregorianCalendar(...)

`GregorianCalendar` 的构造器重载组，共 7 个重载，参数形状见下面的签名块。

```java
public GregorianCalendar()
public GregorianCalendar(java.util.Locale aLocale)
public GregorianCalendar(java.util.TimeZone zone)
public GregorianCalendar(java.util.TimeZone zone, java.util.Locale aLocale)
public GregorianCalendar(int year, int month, int dayOfMonth)
public GregorianCalendar(int year, int month, int dayOfMonth, int hourOfDay, int minute)
public GregorianCalendar(int year, int month, int dayOfMonth, int hourOfDay, int minute, int second)
```

> 规范原文：The CalendarSystem used to calculate the date in cdate. After calling complete(), this value is guaranteed to be set and consistent with the cdate value

> 其余重载：Constructs a GregorianCalendar based on the current time in the default time zone with the given locale

> 其余重载：Constructs a GregorianCalendar based on the current time in the given time zone with the default FORMAT locale

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>aLocale</code></dt>
<dd>the given locale</dd>
<dt><code>zone</code></dt>
<dd>the given time zone</dd>
<dt><code>year</code></dt>
<dd>the value used to set the YEAR calendar field in the calendar</dd>
<dt><code>month</code></dt>
<dd>the value used to set the MONTH calendar field in the calendar. Month value is 0-based. e.…</dd>
<dt><code>dayOfMonth</code></dt>
<dd>the value used to set the DAY_OF_MONTH calendar field in the calendar</dd>
<dt><code>hourOfDay</code></dt>
<dd>the value used to set the HOUR_OF_DAY calendar field in the calendar</dd>
<dt><code>minute</code></dt>
<dd>the value used to set the MINUTE calendar field in the calendar</dd>
<dt><code>second</code></dt>
<dd>the value used to set the SECOND calendar field in the calendar</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#GregorianCalendar, java.util.GregorianCalendar#GregorianCalendar-Locale, java.util.GregorianCalendar#GregorianCalendar-TimeZone, java.util.GregorianCalendar#GregorianCalendar-TimeZone-Locale, java.util.GregorianCalendar#GregorianCalendar-int-int-int, java.util.GregorianCalendar#GregorianCalendar-int-int-int-int-int, java.util.GregorianCalendar#GregorianCalendar-int-int-int-int-int-int}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员