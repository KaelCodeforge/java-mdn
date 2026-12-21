---
title: setStartRule()
compat: java.util.SimpleTimeZone#setStartRule
---

# setStartRule()

```java
public void setStartRule(int startMonth, int startDay, int startTime)
public void setStartRule(int startMonth, int startDay, int startDayOfWeek, int startTime)
public void setStartRule(int startMonth, int startDay, int startDayOfWeek, int startTime, boolean after)
```

## 描述

`SimpleTimeZone` 的 **`setStartRule`** 设置夏令时起始规则的月份、日期和时刻，共 3 个重载。

- 三参数重载把起始规则设为某月中的固定日期，等价于 `setStartRule(startMonth, startDay, 0, startTime)`。
- 四参数重载接受「月份 + 日期 + 星期几 + 时刻」的组合，编码方式与构造器一致。例如夏令时在四月第一个星期日凌晨 2 点（墙上时钟）开始，可调用 `setStartRule(Calendar.APRIL, 1, Calendar.SUNDAY, 2 * 60 * 60 * 1000)`。
- 五参数重载用于指定「某日或之后 / 之前」的某个星期几：`after` 为 `true` 时选 `startDay` 当天或之后的第一个 `startDayOfWeek`；`after` 为 `false` 时选 `startDay` 当天或之前的最后一个 `startDayOfWeek`（例如 `startDay` 传 8 表示当月 8 日或之前的最后一个指定星期几）。

所有重载都会把起始时刻的时间模式重置为墙上时钟（{{Jref java.util.SimpleTimeZone#WALL_TIME}}），并在参数越界时抛出异常。

## 参数

<dl class="api-list">
<dt><code>startMonth</code></dt>
<dd>夏令时起始的月份，取 <code>Calendar.MONTH</code> 字段值（从 0 开始，例如 0 表示一月）。</dd>
<dt><code>startDay</code></dt>
<dd>夏令时起始的月内日期；特殊取值的含义见类页说明。</dd>
<dt><code>startTime</code></dt>
<dd>夏令时起始时刻，按当地墙上时钟时间计，单位为当天内的毫秒数；按墙上时钟理解时，它指的是当地标准时间。</dd>
<dt><code>startDayOfWeek</code></dt>
<dd>夏令时起始规则对应的星期几；特殊取值的含义见类页说明。</dd>
<dt><code>after</code></dt>
<dd>为 <code>true</code> 时选 <code>startDay</code> 当天或之后的第一个 <code>startDayOfWeek</code>；为 <code>false</code> 时选 <code>startDay</code> 当天或之前的最后一个 <code>startDayOfWeek</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `startMonth` 超出合法月份范围 | `IllegalArgumentException` |
| `startDay` 或 `startDayOfWeek` 超出合法范围 | `IllegalArgumentException` |
| `startTime` 不在当天毫秒数范围内 | `IllegalArgumentException` |

## 示例

**三种重载**

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#setStartRule-variants -->
```java
SimpleTimeZone startZone = new SimpleTimeZone(0, "Test/StartRule",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
startZone.setStartRule(Calendar.MARCH, 15, 2 * HOUR);
System.out.println("固定 3/15: 3/14=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 14, 12))
    + ", 3/16=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 16, 12)));
// => 固定 3/15: 3/14=false, 3/16=true
startZone.setStartRule(Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR);
System.out.println("1 日或之后: 3/4=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 4, 12))
    + ", 3/6=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 6, 12)));
// => 1 日或之后: 3/4=false, 3/6=true
startZone.setStartRule(Calendar.MARCH, 15, Calendar.SUNDAY, 2 * HOUR, true);
System.out.println("15 日或之后: 3/18=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 18, 12))
    + ", 3/20=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 20, 12)));
// => 15 日或之后: 3/18=false, 3/20=true
startZone.setStartRule(Calendar.MARCH, 15, Calendar.SUNDAY, 2 * HOUR, false);
System.out.println("15 日或之前: 3/11=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 11, 12))
    + ", 3/13=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 13, 12)));
// => 15 日或之前: 3/11=false, 3/13=true
```
<!-- /doctest -->

**参数越界**

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#setStartRule-invalid -->
```java
SimpleTimeZone badStart = new SimpleTimeZone(0, "Test/BadStart",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
try {
    badStart.setStartRule(12, 1, 0);
} catch (IllegalArgumentException e) {
    System.out.println("月份越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 月份越界: IllegalArgumentException: Illegal start month 12
}
try {
    badStart.setStartRule(Calendar.MARCH, 1, -Calendar.SUNDAY, -1);
} catch (IllegalArgumentException e) {
    System.out.println("时间越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 时间越界: IllegalArgumentException: Illegal start time -1
}
try {
    badStart.setStartRule(Calendar.MARCH, 32, 0);
} catch (IllegalArgumentException e) {
    System.out.println("日期越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 日期越界: IllegalArgumentException: Illegal start day 32
}
try {
    badStart.setStartRule(Calendar.MARCH, 1, 8, 0);
} catch (IllegalArgumentException e) {
    System.out.println("星期越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 星期越界: IllegalArgumentException: Illegal start day of week 8
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#setStartRule-int-int-int, java.util.SimpleTimeZone#setStartRule-int-int-int-int, java.util.SimpleTimeZone#setStartRule-int-int-int-int-boolean}}

## 参见

- {{Jref java.util.SimpleTimeZone#setEndRule}} —— 设置夏令时结束规则
- {{Jref java.util.SimpleTimeZone#inDaylightTime}} —— 验证规则改动后的效果
- {{Jref java.util.SimpleTimeZone#useDaylightTime}} —— 起止日期都非零时才使用夏令时
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
