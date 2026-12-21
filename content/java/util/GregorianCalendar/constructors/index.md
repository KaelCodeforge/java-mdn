---
title: GregorianCalendar(...)
compat: java.util.GregorianCalendar#constructors
---

# GregorianCalendar(...)

```java
public GregorianCalendar()
public GregorianCalendar(java.util.Locale locale)
public GregorianCalendar(java.util.TimeZone zone)
public GregorianCalendar(java.util.TimeZone zone, java.util.Locale locale)
public GregorianCalendar(int year, int month, int dayOfMonth)
public GregorianCalendar(int year, int month, int dayOfMonth, int hourOfDay, int minute)
public GregorianCalendar(int year, int month, int dayOfMonth, int hourOfDay, int minute, int second)
```

## 描述

`GregorianCalendar` 的 **构造器**用于创建公历日历实例。不带日期字段的重载会以**当前时间**初始化日历；带 `year`、`month`、`dayOfMonth` 等字段的重载则把日历设到指定日期时间，省略的时间字段默认为 0。

各重载的取时与取值方式：

| 重载 | 时间 | 时区 | 语言区域 |
|---|---|---|---|
| `GregorianCalendar()` | 当前时间 | 默认时区 | 默认 `FORMAT` 区域 |
| `GregorianCalendar(Locale)` | 当前时间 | 默认时区 | 指定区域 |
| `GregorianCalendar(TimeZone)` | 当前时间 | 指定时区 | 默认 `FORMAT` 区域 |
| `GregorianCalendar(TimeZone, Locale)` | 当前时间 | 指定时区 | 指定区域 |
| `GregorianCalendar(year, month, dayOfMonth)` | 当天 `00:00:00` | 默认时区 | 默认区域 |
| `GregorianCalendar(year, month, dayOfMonth, hourOfDay, minute)` | 秒与毫秒为 0 | 默认时区 | 默认区域 |
| `GregorianCalendar(year, month, dayOfMonth, hourOfDay, minute, second)` | 毫秒为 0 | 默认时区 | 默认区域 |

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>构造日历使用的语言区域，决定一周的第一天、一周最少天数等区域相关默认值。</dd>
<dt><code>zone</code></dt>
<dd>构造日历使用的时区。</dd>
<dt><code>year</code></dt>
<dd>用于设置 <code>YEAR</code> 日历字段的年份值。</dd>
<dt><code>month</code></dt>
<dd>用于设置 <code>MONTH</code> 日历字段的月份值。月份从 0 开始，例如 0 表示一月（<code>Calendar.JANUARY</code>）。</dd>
<dt><code>dayOfMonth</code></dt>
<dd>用于设置 <code>DAY_OF_MONTH</code> 日历字段的日期值。</dd>
<dt><code>hourOfDay</code></dt>
<dd>用于设置 <code>HOUR_OF_DAY</code> 日历字段的小时值。</dd>
<dt><code>minute</code></dt>
<dd>用于设置 <code>MINUTE</code> 日历字段的分钟值。</dd>
<dt><code>second</code></dt>
<dd>用于设置 <code>SECOND</code> 日历字段的秒值。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**按指定日期与时间构造**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#constructors-basic -->
```java
GregorianCalendar fixedDate = new GregorianCalendar(2024, Calendar.FEBRUARY, 29);
System.out.println("3 参构造 -> " + plain(fixedDate));
// => 3 参构造 -> 2024-2-29 0:0:0
GregorianCalendar fixedTime = new GregorianCalendar(2024, Calendar.MARCH, 1, 8, 15);
System.out.println("5 参构造 -> " + plain(fixedTime));
// => 5 参构造 -> 2024-3-1 8:15:0
GregorianCalendar fixedSecond = new GregorianCalendar(2024, Calendar.MARCH, 1, 8, 15, 30);
System.out.println("6 参构造 -> " + plain(fixedSecond));
// => 6 参构造 -> 2024-3-1 8:15:30
```
<!-- /doctest -->

3 参构造把时间字段都置为 0，5 参构造在小时和分钟之外把秒置为 0，6 参构造则精确到指定的秒。

**时区与语言区域重载**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#constructors-zone-locale -->
```java
GregorianCalendar defaultCal = new GregorianCalendar();
System.out.println("无参构造默认时区与 TimeZone.getDefault() 一致 -> "
        + defaultCal.getTimeZone().getID().equals(TimeZone.getDefault().getID()));
// => 无参构造默认时区与 TimeZone.getDefault() 一致 -> true
GregorianCalendar zoned = new GregorianCalendar(TimeZone.getTimeZone("Asia/Tokyo"), Locale.JAPAN);
System.out.println("(TimeZone, Locale) 构造的时区 -> " + zoned.getTimeZone().getID());
// => (TimeZone, Locale) 构造的时区 -> Asia/Tokyo
```
<!-- /doctest -->

无参构造使用默认时区；传入 `TimeZone` 和 `Locale` 的重载会保留传入的时区，之后可以用 `getTimeZone()` 读回。

## 版本兼容性

{{Compat java.util.GregorianCalendar#GregorianCalendar, java.util.GregorianCalendar#GregorianCalendar-Locale, java.util.GregorianCalendar#GregorianCalendar-TimeZone, java.util.GregorianCalendar#GregorianCalendar-TimeZone-Locale, java.util.GregorianCalendar#GregorianCalendar-int-int-int, java.util.GregorianCalendar#GregorianCalendar-int-int-int-int-int, java.util.GregorianCalendar#GregorianCalendar-int-int-int-int-int-int}}

## 参见

- {{Jref java.util.GregorianCalendar#getTimeZone}}：读取构造时设定的时区
- {{Jref java.util.GregorianCalendar#from}}：从 `ZonedDateTime` 创建公历日历
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
