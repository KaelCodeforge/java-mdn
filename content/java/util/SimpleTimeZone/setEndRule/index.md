---
title: setEndRule()
compat: java.util.SimpleTimeZone#setEndRule
---

# setEndRule()

```java
public void setEndRule(int endMonth, int endDay, int endTime)
public void setEndRule(int endMonth, int endDay, int endDayOfWeek, int endTime)
public void setEndRule(int endMonth, int endDay, int endDayOfWeek, int endTime, boolean after)
```

## 描述

`SimpleTimeZone` 的 **`setEndRule`** 设置夏令时结束规则的月份、日期和时刻，共 3 个重载。

- 三参数重载把结束规则设为某月中的固定日期，等价于 `setEndRule(endMonth, endDay, 0, endTime)`。
- 四参数重载接受「月份 + 日期 + 星期几 + 时刻」的组合，日期与星期的编码方式与构造器一致。例如夏令时在十月最后一个星期日凌晨 2 点（墙上时钟）结束，可调用 `setEndRule(Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * 60 * 60 * 1000)`。
- 五参数重载用于指定「某日或之后 / 之前」的某个星期几：`after` 为 `true` 时选 `endDay` 当天或之后的第一个 `endDayOfWeek`；`after` 为 `false` 时选 `endDay` 当天或之前的最后一个 `endDayOfWeek`（例如 `endDay` 传 15 表示当月 15 日或之前的最后一个指定星期几）。

所有重载都会把结束时刻的时间模式重置为墙上时钟（{{Jref java.util.SimpleTimeZone#WALL_TIME}}），并在参数越界时抛出异常。

## 参数

<dl class="api-list">
<dt><code>endMonth</code></dt>
<dd>夏令时结束的月份，取 <code>Calendar.MONTH</code> 字段值（从 0 开始，例如 9 表示十月）。</dd>
<dt><code>endDay</code></dt>
<dd>夏令时结束的月内日期；特殊取值的含义见类页说明。</dd>
<dt><code>endTime</code></dt>
<dd>夏令时结束时刻，按当地墙上时钟时间计，单位为当天内的毫秒数；按墙上时钟理解时，它指的是夏令时时间。</dd>
<dt><code>endDayOfWeek</code></dt>
<dd>夏令时结束规则对应的星期几；特殊取值的含义见类页说明。</dd>
<dt><code>after</code></dt>
<dd>为 <code>true</code> 时选 <code>endDay</code> 当天或之后的第一个 <code>endDayOfWeek</code>；为 <code>false</code> 时选 <code>endDay</code> 当天或之前的最后一个 <code>endDayOfWeek</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `endMonth` 超出合法月份范围 | `IllegalArgumentException` |
| `endDay` 或 `endDayOfWeek` 超出合法范围 | `IllegalArgumentException` |
| `endTime` 不在当天毫秒数范围内 | `IllegalArgumentException` |

## 示例

**三种重载**

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#setEndRule-variants -->
```java
SimpleTimeZone endZone = new SimpleTimeZone(0, "Test/EndRule",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
endZone.setEndRule(Calendar.NOVEMBER, 5, 2 * HOUR);
System.out.println("固定 11/5: 11/4=" + endZone.inDaylightTime(utc(2023, Calendar.NOVEMBER, 4, 12))
    + ", 11/6=" + endZone.inDaylightTime(utc(2023, Calendar.NOVEMBER, 6, 12)));
// => 固定 11/5: 11/4=true, 11/6=false
endZone.setEndRule(Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR);
System.out.println("最后周日: 10/28=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 28, 12))
    + ", 10/30=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 30, 12)));
// => 最后周日: 10/28=true, 10/30=false
endZone.setEndRule(Calendar.OCTOBER, 15, Calendar.SUNDAY, 2 * HOUR, true);
System.out.println("15 日或之后: 10/14=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 14, 12))
    + ", 10/16=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 16, 12)));
// => 15 日或之后: 10/14=true, 10/16=false
endZone.setEndRule(Calendar.OCTOBER, 14, Calendar.SUNDAY, 2 * HOUR, false);
System.out.println("14 日或之前: 10/7=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 7, 12))
    + ", 10/9=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 9, 12)));
// => 14 日或之前: 10/7=true, 10/9=false
```
<!-- /doctest -->

**参数越界**

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#setEndRule-invalid -->
```java
SimpleTimeZone badEnd = new SimpleTimeZone(0, "Test/BadEnd",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
try {
    badEnd.setEndRule(12, 1, 0);
} catch (IllegalArgumentException e) {
    System.out.println("月份越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 月份越界: IllegalArgumentException: Illegal end month 12
}
try {
    badEnd.setEndRule(Calendar.OCTOBER, 1, 25 * HOUR);
} catch (IllegalArgumentException e) {
    System.out.println("时间越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 时间越界: IllegalArgumentException: Illegal end time 90000000
}
try {
    badEnd.setEndRule(Calendar.OCTOBER, 32, 0);
} catch (IllegalArgumentException e) {
    System.out.println("日期越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 日期越界: IllegalArgumentException: Illegal end day 32
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#setEndRule-int-int-int, java.util.SimpleTimeZone#setEndRule-int-int-int-int, java.util.SimpleTimeZone#setEndRule-int-int-int-int-boolean}}

## 参见

- {{Jref java.util.SimpleTimeZone#setStartRule}} —— 设置夏令时起始规则
- {{Jref java.util.SimpleTimeZone#inDaylightTime}} —— 验证规则改动后的效果
- {{Jref java.util.SimpleTimeZone#useDaylightTime}} —— 起止日期都非零时才使用夏令时
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
