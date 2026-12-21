---
title: WEEK_OF_MONTH
compat: java.util.Calendar#WEEK_OF_MONTH
---

# WEEK_OF_MONTH

```java
public static final int WEEK_OF_MONTH
```

## 描述

用于 `get` 和 `set` 的字段编号，表示当前月份中的周序号。当月第一周由 `getFirstDayOfWeek()` 与 `getMinimalDaysInFirstWeek()` 共同定义，值为 1；第一周之前的那些天取什么值由子类决定。

## 字段值

类型 `int`，`static final` 常量，值 `4`，是 `Calendar` 识别的字段编号之一（`WEEK_OF_YEAR` 为 3）。读取或设置时必须配合 `get(Calendar.WEEK_OF_MONTH)`、`set(Calendar.WEEK_OF_MONTH, value)` 使用，具体周序号取决于一周起始日和每周最少天数设置。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#week-of-month-basic -->
```java
Calendar weekMonthCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
weekMonthCal.setFirstDayOfWeek(Calendar.SUNDAY);
weekMonthCal.setMinimalDaysInFirstWeek(1);
weekMonthCal.clear();
weekMonthCal.set(2024, Calendar.JUNE, 1);
System.out.println("Calendar.WEEK_OF_MONTH = " + Calendar.WEEK_OF_MONTH);
// => Calendar.WEEK_OF_MONTH = 4
System.out.println("2024-06-01（周六）的 WEEK_OF_MONTH = " + weekMonthCal.get(Calendar.WEEK_OF_MONTH));
// => 2024-06-01（周六）的 WEEK_OF_MONTH = 1
weekMonthCal.set(2024, Calendar.JUNE, 2);
System.out.println("2024-06-02（周日）的 WEEK_OF_MONTH = " + weekMonthCal.get(Calendar.WEEK_OF_MONTH));
// => 2024-06-02（周日）的 WEEK_OF_MONTH = 2
weekMonthCal.set(2024, Calendar.JUNE, 15);
System.out.println("2024-06-15（周六）的 WEEK_OF_MONTH = " + weekMonthCal.get(Calendar.WEEK_OF_MONTH));
// => 2024-06-15（周六）的 WEEK_OF_MONTH = 3
weekMonthCal.set(2024, Calendar.JUNE, 30);
System.out.println("2024-06-30（周日）的 WEEK_OF_MONTH = " + weekMonthCal.get(Calendar.WEEK_OF_MONTH));
// => 2024-06-30（周日）的 WEEK_OF_MONTH = 6
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#WEEK_OF_MONTH}}

## 参见

- {{Jref java.util.Calendar#getFirstDayOfWeek}}：决定一周从哪天开始
- {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}}：决定第一周至少要包含几天
- {{Jref java.util.Calendar#WEEK_OF_YEAR}}：一年中的周序号字段
- {{Jref java.util.Calendar#get}}：读取该字段的值

- [`Calendar`](../index.md)：这个类型的全部成员
