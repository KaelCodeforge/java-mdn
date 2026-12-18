---
title: SimpleTimeZone
compat: java.util.SimpleTimeZone
---

# SimpleTimeZone

**`SimpleTimeZone`** 是 `TimeZone` 的具体子类，用一个原始 GMT 偏移量加一套夏令时起止规则来描述时区，配合公历日历使用。

## 描述

```java
public class SimpleTimeZone extends java.util.TimeZone
```

这个类保存从 GMT 起算的偏移量（称为**原始偏移**，raw offset），以及夏令时计划的**起始规则**（start-rule）和**结束规则**（end-rule）。因为它对偏移和夏令时计划都只保存一份取值，所以无法表达历史上的变化，只能通过 `setStartYear` 指定夏令时计划从哪一年开始生效。

### 起止规则的日期表示

夏令时的起始日或结束日由 `month`、`day-of-month` 和 `day-of-week` 三个值组合描述。`month` 取 `Calendar.MONTH` 字段值（例如 `Calendar.MARCH`），`day-of-week` 取 `Calendar.DAY_OF_WEEK` 字段值（例如 `Calendar.SUNDAY`）。组合含义如下：

| 规则形式 | `month` | `day-of-month` | `day-of-week` | 例子 |
|---|---|---|---|---|
| 某月中的固定日期 | 具体月份 | 正数日期 | `0` | 3 月 1 日：`MARCH, 1, 0` |
| 某日或之后的星期几 | 具体月份 | 正数日期 | 负数星期 | 四月第二个星期日：`APRIL, 8, -SUNDAY` |
| 某日或之前的星期几 | 具体月份 | 负数日期 | 负数星期 | 3 月 21 日或之前的最后一个星期三：`MARCH, -21, -WEDNESDAY` |
| 当月最后一个星期几 | 具体月份 | `-1` | 正数星期 | 十月最后一个星期日：`OCTOBER, -1, SUNDAY` |

### 起止时刻的三种模式

一天中的起止时刻用当天内的毫秒数表示，可配合三种模式：

| 模式 | 含义 |
|---|---|
| `WALL_TIME` | 墙上时钟时间。对起始规则指的是标准时间，对结束规则指的是夏令时时间 |
| `STANDARD_TIME` | 标准时间（当地标准时间），不加减夏令时偏移 |
| `UTC_TIME` | UTC 时间，与当地偏移无关 |

例如夏令时在墙上时钟凌晨 2:00 结束，可写成 `WALL_TIME` 模式下的 `7200000` 毫秒。

### 构造参数示例

```java
// 基准偏移 -8:00；夏令时从四月第一个星期日凌晨 2:00（标准时间）开始，
// 到十月最后一个星期日凌晨 2:00（夏令时）结束，节省 1 小时
new SimpleTimeZone(-28800000, "America/Los_Angeles",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 7200000,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 7200000, 3600000);

// 基准偏移 +1:00；夏令时从三月最后一个星期日 1:00（UTC）开始，
// 到十月最后一个星期日 1:00（UTC）结束，节省 1 小时
new SimpleTimeZone(3600000, "Europe/Paris",
    Calendar.MARCH, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME, 3600000);
```

这些日期与时间的参数规则同样适用于 `setStartRule`、`setEndRule` 等设置规则的方法。

### 使用建议

需要精确还原某地区历史上夏令时变更的场合，应优先使用 `TimeZone.getTimeZone(String)` 或 `TimeZone.getDefault()` 取得系统时区数据库里的实现；`SimpleTimeZone` 适合表达自定义的固定偏移或固定规则，或者作为 `TimeZone` 子类的简单实现。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#SimpleTimeZone-class-basic -->
```java
SimpleTimeZone pacific = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
System.out.println("rawOffset = " + pacific.getRawOffset());
// => rawOffset = -28800000
System.out.println("六月是否夏令时 = " + pacific.inDaylightTime(utc(2023, Calendar.JUNE, 15, 12)));
// => 六月是否夏令时 = true
System.out.println("一月是否夏令时 = " + pacific.inDaylightTime(utc(2023, Calendar.JANUARY, 15, 12)));
// => 一月是否夏令时 = false
```
<!-- /doctest -->

{{Members java.util.SimpleTimeZone}}

## 版本兼容性

{{Compat java.util.SimpleTimeZone}}

{{MemberCompat java.util.SimpleTimeZone}}

## 参见

- [`Calendar`](../Calendar/index.md) —— `MONTH` 与 `DAY_OF_WEEK` 等字段值的定义
- [`GregorianCalendar`](../GregorianCalendar/index.md) —— 本类规则所配合的公历实现
- [`TimeZone`](../TimeZone/index.md) —— 时区抽象基类，与系统时区数据库的接口
- [`Date`](../Date/index.md) —— 表示时间点的类
