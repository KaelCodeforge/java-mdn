---
title: getOffset()
compat: java.util.TimeZone#getOffset
---

# getOffset()

```java
public abstract int getOffset(int era, int year, int month, int day, int dayOfWeek, int milliseconds)
public int getOffset(long date)
```

## 描述

`TimeZone` 的 **`getOffset`** 返回某一时刻该时区相对于 UTC 的偏移量（单位毫秒，加到 UTC 上得到本地时间）。如果该时刻处于夏令时，偏移量会加上夏令时的增量；否则与 {{Jref java.util.TimeZone#getRawOffset}} 相同。

`getOffset(long)` 是默认实现：它用 `inDaylightTime(new Date(date))` 判断夏令时，在夏令时期间返回 `getRawOffset() + getDSTSavings()`，否则返回 `getRawOffset()`。

`getOffset(int era, int year, int month, int day, int dayOfWeek, int milliseconds)` 是抽象方法，由子类按字段直接计算偏移。它要求传入的日期字段彼此一致（尤其是 `dayOfWeek` 必须与年月日匹配），且 `milliseconds` 是当天以**标准本地时间**计的毫秒数；传入不一致的字段可能得到错误的偏移。

## 参数

<dl class="api-list">
<dt><code>era</code></dt>
<dd>公历纪元，通常传 <code>GregorianCalendar.AD</code>。</dd>
<dt><code>year</code></dt>
<dd>年份。</dd>
<dt><code>month</code></dt>
<dd>月份，<strong>从 0 开始</strong>，例如 0 表示一月、6 表示七月。通常传 <code>Calendar.JANUARY</code> 等常量。</dd>
<dt><code>day</code></dt>
<dd>当月的第几天，从 1 开始。</dd>
<dt><code>dayOfWeek</code></dt>
<dd>星期几，需与日期一致，例如 <code>Calendar.WEDNESDAY</code>。</dd>
<dt><code>milliseconds</code></dt>
<dd>当天已经过的毫秒数，按标准本地时间计算。</dd>
<dt><code>date</code></dt>
<dd>自 1970-01-01 00:00:00 GMT 起的毫秒数，即 <code>Date.getTime()</code> 的含义。</dd>
</dl>

## 返回值

返回 `int`，单位毫秒，是加到 UTC 上得到本地时间所需的偏移量。例如实行夏令时的 `America/Los_Angeles` 在夏季返回 `-25200000`（UTC−7），冬季返回 `-28800000`（UTC−8）。两个重载都按传入的时刻计算：`getOffset(long)` 对实现支持历史规则变化的时区会返回历史上正确的偏移；`getOffset(int, int, int, int, int, int)` 的具体行为由子类决定。

## 示例

**按时间戳取偏移**

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getOffset-long -->
```java
TimeZone laOff = TimeZone.getTimeZone("America/Los_Angeles");
long jan = 1577836800000L;
long jul = 1593561600000L;
System.out.println("2020-01-01T00:00:00Z 偏移: " + laOff.getOffset(jan));
// => 2020-01-01T00:00:00Z 偏移: -28800000
System.out.println("2020-07-01T00:00:00Z 偏移: " + laOff.getOffset(jul));
// => 2020-07-01T00:00:00Z 偏移: -25200000
System.out.println("Asia/Shanghai 同一时刻偏移: " + TimeZone.getTimeZone("Asia/Shanghai").getOffset(jan));
// => Asia/Shanghai 同一时刻偏移: 28800000
System.out.println("UTC 偏移: " + TimeZone.getTimeZone("UTC").getOffset(jul));
// => UTC 偏移: 0
```
<!-- /doctest -->

**按日期字段取偏移（月份从 0 开始）**

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getOffset-calendar -->
```java
TimeZone laCal = TimeZone.getTimeZone("America/Los_Angeles");
int janOffset = laCal.getOffset(GregorianCalendar.AD, 2020, Calendar.JANUARY, 1, Calendar.WEDNESDAY, 0);
int julOffset = laCal.getOffset(GregorianCalendar.AD, 2020, Calendar.JULY, 1, Calendar.WEDNESDAY, 0);
System.out.println("2020 年 1 月 1 日（月从 0 计）偏移: " + janOffset);
// => 2020 年 1 月 1 日（月从 0 计）偏移: -28800000
System.out.println("2020 年 7 月 1 日（月从 0 计）偏移: " + julOffset);
// => 2020 年 7 月 1 日（月从 0 计）偏移: -25200000
System.out.println("与 getOffset(long) 一致: "
        + (janOffset == laCal.getOffset(jan)) + " / " + (julOffset == laCal.getOffset(jul)));
// => 与 getOffset(long) 一致: true / true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#getOffset-int-int-int-int-int-int, java.util.TimeZone#getOffset-long}}

## 参见

- {{Jref java.util.TimeZone#getRawOffset}} —— 不受夏令时影响的原始偏移
- {{Jref java.util.TimeZone#getDSTSavings}} —— 夏令时增量
- {{Jref java.util.TimeZone#inDaylightTime}} —— 判断某一时刻是否在夏令时
- [`TimeZone`](../index.md) —— 这个类型的全部成员
