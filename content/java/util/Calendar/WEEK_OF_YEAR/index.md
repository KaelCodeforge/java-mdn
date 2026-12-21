---
title: WEEK_OF_YEAR
compat: java.util.Calendar#WEEK_OF_YEAR
---

# WEEK_OF_YEAR

```java
public static final int WEEK_OF_YEAR
```

## 描述

用于 `get` 和 `set` 的字段编号，表示当前年份中的周序号。当年第一周由 `getFirstDayOfWeek()` 与 `getMinimalDaysInFirstWeek()` 共同定义，值为 1；第一周之前的那些天取什么值由子类决定。

## 字段值

类型 `int`，`static final` 常量，值 `3`，是 `Calendar` 识别的字段编号之一（`WEEK_OF_MONTH` 为 4）。周序号从 1 开始，划分规则由一周起始日和每周最少天数决定；例如按周一为一周开始、第一周至少 4 天的规则，2023-12-31 仍属于 2023 年的第 52 周。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#week-of-year-basic -->
```java
Calendar weekYearCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
weekYearCal.setFirstDayOfWeek(Calendar.MONDAY);
weekYearCal.setMinimalDaysInFirstWeek(4);
weekYearCal.clear();
weekYearCal.set(2024, Calendar.JANUARY, 1);
System.out.println("Calendar.WEEK_OF_YEAR = " + Calendar.WEEK_OF_YEAR);
// => Calendar.WEEK_OF_YEAR = 3
System.out.println("2024-01-01（周一）的 WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));
// => 2024-01-01（周一）的 WEEK_OF_YEAR = 1
weekYearCal.set(2024, Calendar.JANUARY, 8);
System.out.println("2024-01-08（周一）的 WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));
// => 2024-01-08（周一）的 WEEK_OF_YEAR = 2
weekYearCal.set(2023, Calendar.DECEMBER, 31);
System.out.println("2023-12-31（周日）的 WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR)
        + "，YEAR = " + weekYearCal.get(Calendar.YEAR));
// => 2023-12-31（周日）的 WEEK_OF_YEAR = 52，YEAR = 2023
weekYearCal.set(2024, Calendar.JANUARY, 3);
System.out.println("2024-01-03（周三）的 WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));
// => 2024-01-03（周三）的 WEEK_OF_YEAR = 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#WEEK_OF_YEAR}}

## 参见

- {{Jref java.util.Calendar#getFirstDayOfWeek}}：决定一周从哪天开始
- {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}}：决定第一周至少要包含几天
- {{Jref java.util.Calendar#WEEK_OF_MONTH}}：一个月中的周序号字段
- {{Jref java.util.Calendar#get}}：读取该字段的值

- [`Calendar`](../index.md)：这个类型的全部成员
