---
title: getOffset()
compat: java.util.SimpleTimeZone#getOffset
---

# getOffset()

```java
public int getOffset(int era, int year, int month, int day, int dayOfWeek, int milliseconds)
public int getOffset(long date)
```

## 描述

`SimpleTimeZone` 的 **`getOffset`** 返回某一时刻当地相对 UTC 的总偏移量：先取原始偏移，若该时刻正处于夏令时，再加上夏令时偏移。

两个重载分别以「时间戳」和「日历字段」给出时刻：

- `getOffset(long)` 接收自 Epoch 起的毫秒数，按本时区的夏令时规则判断是否处于夏令时并调整偏移。
- `getOffset(int, int, ...)` 接收纪元、年、月、日、星期和当天内毫秒数，内部使用默认的 `GregorianCalendar` 规则（例如闰年判断）。它假定起始月和结束月不同；结果不应用于其他历法。传入的 `era` 不是 AD 且不是 BC 时会报错。注意这个方法一般不直接调用，客户端通常用 `Calendar.get(ZONE_OFFSET) + Calendar.get(DST_OFFSET)` 获取偏移。

## 参数

<dl class="api-list">
<dt><code>date</code></dt>
<dd>要查询偏移量的时刻（<code>long</code> 毫秒时间戳）。</dd>
<dt><code>era</code></dt>
<dd>给定日期的纪元，取 <code>GregorianCalendar.AD</code> 或 <code>GregorianCalendar.BC</code>。</dd>
<dt><code>year</code></dt>
<dd>给定日期的年份。</dd>
<dt><code>month</code></dt>
<dd>给定日期的月份，从 0 开始（例如 0 表示一月）。</dd>
<dt><code>day</code></dt>
<dd>给定日期在当月的第几天。</dd>
<dt><code>dayOfWeek</code></dt>
<dd>给定日期的星期几，取 <code>Calendar.SUNDAY</code> 到 <code>Calendar.SATURDAY</code>。</dd>
<dt><code>milliseconds</code></dt>
<dd>给定日期在当天内的毫秒数，按当地标准时间计。</dd>
</dl>

## 返回值

两个重载都返回 `int`：为得到当地时间而需要加到 UTC 上的毫秒数，即「原始偏移 + 夏令时生效时的夏令时偏移」。对固定偏移、不使用夏令时的时区，它等于 {{Jref java.util.SimpleTimeZone#getRawOffset}}。`getOffset(int, ...)` 在 `era` 为 BC、年份早于起始年或未使用夏令时时都直接返回原始偏移。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `era` 既不是 `GregorianCalendar.AD` 也不是 `GregorianCalendar.BC` | `IllegalArgumentException` |
| `month`、`day`、`dayOfWeek` 超出合法范围 | `IllegalArgumentException` |
| `milliseconds` 小于 0 或不小于 24 小时的毫秒数 | `IllegalArgumentException` |

以上异常只来自六参数的 `getOffset(int, int, int, int, int, int)` 重载。

## 示例

**按时间戳查询**

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#getOffset-long -->
```java
SimpleTimeZone fixed = new SimpleTimeZone(8 * HOUR, "Test/Fixed");
System.out.println("固定偏移 = " + fixed.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 固定偏移 = 28800000
SimpleTimeZone laZone = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
System.out.println("夏令时期间 = " + laZone.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 夏令时期间 = -25200000
System.out.println("标准时期间 = " + laZone.getOffset(utc(2023, Calendar.JANUARY, 15, 12).getTime()));
// => 标准时期间 = -28800000
```
<!-- /doctest -->

**按日历字段查询**

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#getOffset-calendar -->
```java
SimpleTimeZone calZone = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
System.out.println("AD 夏季 = " + calZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JUNE, 15,
    Calendar.THURSDAY, 12 * HOUR));
// => AD 夏季 = -25200000
System.out.println("AD 冬季 = " + calZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JANUARY, 15,
    Calendar.SUNDAY, 12 * HOUR));
// => AD 冬季 = -28800000
System.out.println("BC 纪元 = " + calZone.getOffset(GregorianCalendar.BC, 2023, Calendar.JUNE, 15,
    Calendar.THURSDAY, 12 * HOUR));
// => BC 纪元 = -28800000
```
<!-- /doctest -->

**非法参数**

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#getOffset-invalid -->
```java
SimpleTimeZone badZone = new SimpleTimeZone(0, "Test/Invalid",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
try {
    badZone.getOffset(99, 2023, Calendar.JUNE, 15, Calendar.THURSDAY, 12 * HOUR);
} catch (IllegalArgumentException e) {
    System.out.println("era 非法: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => era 非法: IllegalArgumentException: Illegal era 99
}
try {
    badZone.getOffset(GregorianCalendar.AD, 2023, 12, 15, Calendar.THURSDAY, 12 * HOUR);
} catch (IllegalArgumentException e) {
    System.out.println("month 越界: " + e.getClass().getSimpleName());
// => month 越界: IllegalArgumentException
}
try {
    badZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JUNE, 15, 0, 12 * HOUR);
} catch (IllegalArgumentException e) {
    System.out.println("dayOfWeek 越界: " + e.getClass().getSimpleName());
// => dayOfWeek 越界: IllegalArgumentException
}
try {
    badZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JUNE, 31, Calendar.THURSDAY, 12 * HOUR);
} catch (IllegalArgumentException e) {
    System.out.println("day 越界: " + e.getClass().getSimpleName());
// => day 越界: IllegalArgumentException
}
try {
    badZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JUNE, 15, Calendar.THURSDAY, 24 * HOUR);
} catch (IllegalArgumentException e) {
    System.out.println("milliseconds 越界: " + e.getClass().getSimpleName());
// => milliseconds 越界: IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#getOffset-int-int-int-int-int-int, java.util.SimpleTimeZone#getOffset-long}}

## 参见

- {{Jref java.util.SimpleTimeZone#getRawOffset}} —— 不含夏令时的基础偏移
- {{Jref java.util.SimpleTimeZone#inDaylightTime}} —— 判断某一时刻是否在夏令时期间
- {{Jref java.util.SimpleTimeZone#setDSTSavings}} —— 夏令时偏移量
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
