---
title: SimpleTimeZone(...)
compat: java.util.SimpleTimeZone#constructors
---

# SimpleTimeZone(...)

```java
public SimpleTimeZone(int rawOffset, String zoneId)
public SimpleTimeZone(int rawOffset, String zoneId, int startMonth, int startDay, int startDayOfWeek, int startTime, int endMonth, int endDay, int endDayOfWeek, int endTime)
public SimpleTimeZone(int rawOffset, String zoneId, int startMonth, int startDay, int startDayOfWeek, int startTime, int endMonth, int endDay, int endDayOfWeek, int endTime, int daylightSavings)
public SimpleTimeZone(int rawOffset, String zoneId, int startMonth, int startDay, int startDayOfWeek, int startTime, int startTimeMode, int endMonth, int endDay, int endDayOfWeek, int endTime, int endTimeMode, int daylightSavings)
```

## 描述

`SimpleTimeZone` 的构造器重载组，共 4 个重载。最简的 2 参构造器只设置原始 GMT 偏移和时区 ID、不带夏令时；其余三个构造器同时给出夏令时的起始规则和结束规则，区别在于是否自定义夏令时偏移量以及是否指定起止时刻的模式。

规则中日期组合的含义统一遵循类页的说明：`dayOfWeek` 为 `0` 表示固定日期；`dayOfMonth` 为正、`dayOfWeek` 为负表示「某日或之后的星期几」；两者都为负表示「某日或之前的星期几」；`dayOfMonth` 为 `-1`、`dayOfWeek` 为正表示「当月最后一个星期几」。`startTime` 与 `endTime` 是当天内的毫秒数。

- 2 参构造器：只指定原始偏移和时区 ID，不使用夏令时；之后仍可用 `setStartRule` / `setEndRule` 补充规则。
- 10 参构造器：起止时刻都按墙上时钟时间（`WALL_TIME`）解释，夏令时偏移量固定为 3600000 毫秒（一小时）。
- 11 参构造器：与 10 参相同，但由 `daylightSavings` 指定夏令时偏移量。
- 13 参构造器：完整形式，`startTimeMode` 与 `endTimeMode` 分别指定起始、结束时刻按 {{Jref java.util.SimpleTimeZone#WALL_TIME}}、{{Jref java.util.SimpleTimeZone#STANDARD_TIME}} 还是 {{Jref java.util.SimpleTimeZone#UTC_TIME}} 解释。

## 参数

<dl class="api-list">
<dt><code>rawOffset</code></dt>
<dd>给定的基准时区相对 GMT 的偏移量，单位为毫秒。正值表示位于 UTC 以东。</dd>
<dt><code>zoneId</code></dt>
<dd>赋给这个对象的时区 ID。</dd>
<dt><code>startMonth</code></dt>
<dd>夏令时起始月份，取 <code>Calendar.MONTH</code> 字段值（从 0 开始，例如 0 表示一月）。</dd>
<dt><code>startDay</code></dt>
<dd>夏令时开始的月内日期；特殊取值（负数或与 <code>startDayOfWeek</code> 组合）的含义见类页说明。</dd>
<dt><code>startDayOfWeek</code></dt>
<dd>夏令时起始规则对应的星期几；特殊取值的含义见类页说明。</dd>
<dt><code>startTime</code></dt>
<dd>夏令时起始时刻，按 <code>startTimeMode</code> 指定的模式解释。在只接受墙上时钟的构造器里，它表示当地标准时间的当天内毫秒数。</dd>
<dt><code>startTimeMode</code></dt>
<dd><code>startTime</code> 的时间模式：<code>WALL_TIME</code>、<code>STANDARD_TIME</code> 或 <code>UTC_TIME</code>。</dd>
<dt><code>endMonth</code></dt>
<dd>夏令时结束月份，取 <code>Calendar.MONTH</code> 字段值（从 0 开始，例如 9 表示十月）。</dd>
<dt><code>endDay</code></dt>
<dd>夏令时结束的月内日期；特殊取值的含义见类页说明。</dd>
<dt><code>endDayOfWeek</code></dt>
<dd>夏令时结束规则对应的星期几；特殊取值的含义见类页说明。</dd>
<dt><code>endTime</code></dt>
<dd>夏令时结束时刻，按 <code>endTimeMode</code> 指定的模式解释。在只接受墙上时钟的构造器里，它表示当地夏令时的当天内毫秒数。</dd>
<dt><code>endTimeMode</code></dt>
<dd><code>endTime</code> 的时间模式：<code>WALL_TIME</code>、<code>STANDARD_TIME</code> 或 <code>UTC_TIME</code>。</dd>
<dt><code>daylightSavings</code></dt>
<dd>夏令时期间时钟提前的毫秒数，通常为 3600000（一小时），必须为正数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `startMonth` 或 `endMonth` 超出 `JANUARY` 到 `DECEMBER` 的范围 | `IllegalArgumentException` |
| `startDay`、`endDay` 超出所在月份天数或当月第几个星期几的范围 | `IllegalArgumentException` |
| `startDayOfWeek`、`endDayOfWeek` 超出合法的星期范围 | `IllegalArgumentException` |
| `startTime`、`endTime` 不在当天毫秒数范围内 | `IllegalArgumentException` |
| `daylightSavings` 小于等于 0 | `IllegalArgumentException` |

## 示例

**四种重载**

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#constructors-basic -->
```java
SimpleTimeZone noDst = new SimpleTimeZone(-28800000, "Test/NoDst");
System.out.println("2 参: id=" + noDst.getID() + ", useDaylightTime=" + noDst.useDaylightTime()
    + ", getDSTSavings=" + noDst.getDSTSavings());
// => 2 参: id=Test/NoDst, useDaylightTime=false, getDSTSavings=0
SimpleTimeZone ten = new SimpleTimeZone(-28800000, "Test/Ten",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR);
System.out.println("10 参: dstSavings=" + ten.getDSTSavings()
    + ", 六月偏移=" + ten.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 10 参: dstSavings=3600000, 六月偏移=-25200000
SimpleTimeZone eleven = new SimpleTimeZone(-28800000, "Test/Eleven",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, 1800000);
System.out.println("11 参: dstSavings=" + eleven.getDSTSavings()
    + ", 六月偏移=" + eleven.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 11 参: dstSavings=1800000, 六月偏移=-27000000
SimpleTimeZone thirteen = new SimpleTimeZone(3600000, "Test/Paris",
    Calendar.MARCH, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME, HOUR);
System.out.println("13 参: id=" + thirteen.getID() + ", 六月偏移="
    + thirteen.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 13 参: id=Test/Paris, 六月偏移=7200000
```
<!-- /doctest -->

**参数越界**

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#constructors-invalid -->
```java
try {
    new SimpleTimeZone(0, "BadMonth", 12, 1, 0, 0, 0, 1, 0, 0);
} catch (IllegalArgumentException e) {
    System.out.println("起始月越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 起始月越界: IllegalArgumentException: Illegal start month 12
}
try {
    new SimpleTimeZone(0, "BadSavings",
        Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR, SimpleTimeZone.WALL_TIME,
        Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, SimpleTimeZone.WALL_TIME, 0);
} catch (IllegalArgumentException e) {
    System.out.println("daylightSavings 为 0: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => daylightSavings 为 0: IllegalArgumentException: Illegal daylight saving value: 0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#SimpleTimeZone-int-String, java.util.SimpleTimeZone#SimpleTimeZone-int-String-int-int-int-int-int-int-int-int, java.util.SimpleTimeZone#SimpleTimeZone-int-String-int-int-int-int-int-int-int-int-int, java.util.SimpleTimeZone#SimpleTimeZone-int-String-int-int-int-int-int-int-int-int-int-int-int}}

## 参见

- {{Jref java.util.SimpleTimeZone#setStartRule}} / {{Jref java.util.SimpleTimeZone#setEndRule}} —— 构造后再修改起止规则
- {{Jref java.util.SimpleTimeZone#setDSTSavings}} —— 修改夏令时偏移量
- {{Jref java.util.SimpleTimeZone#getOffset}} —— 按构造出的规则计算某时刻的偏移
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
