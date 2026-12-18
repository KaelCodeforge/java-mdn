---
title: DAY_OF_WEEK
compat: java.util.Calendar#DAY_OF_WEEK
---

# DAY_OF_WEEK

```java
public static final int DAY_OF_WEEK
```

## 描述

用于 `get` 和 `set` 的字段编号，表示星期几。该字段的取值是 `SUNDAY`、`MONDAY`、`TUESDAY`、`WEDNESDAY`、`THURSDAY`、`FRIDAY` 和 `SATURDAY`。

## 字段值

类型 `int`，`final` 常量，值 `7`，是传给 `get` / `set` 的字段编号。注意字段编号 `7` 与字段取值是两回事：星期取值从 `SUNDAY`（`1`）到 `SATURDAY`（`7`），一周固定从周日开始计数，不受 `getFirstDayOfWeek()` 影响（该设置只影响周字段的计算）。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#day_of_week-basic -->
```java
Calendar calDow = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calDow.clear();
calDow.set(2024, Calendar.JUNE, 20);
System.out.println("DAY_OF_WEEK = " + Calendar.DAY_OF_WEEK);
// => DAY_OF_WEEK = 7
System.out.println("2024-06-20 的 DAY_OF_WEEK = " + calDow.get(Calendar.DAY_OF_WEEK) + "（THURSDAY = " + Calendar.THURSDAY + "）");
// => 2024-06-20 的 DAY_OF_WEEK = 5（THURSDAY = 5）
System.out.println("取值从 SUNDAY = " + Calendar.SUNDAY + " 到 SATURDAY = " + Calendar.SATURDAY);
// => 取值从 SUNDAY = 1 到 SATURDAY = 7
System.out.println("是周四 -> " + (calDow.get(Calendar.DAY_OF_WEEK) == Calendar.THURSDAY));
// => 是周四 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#DAY_OF_WEEK}}

## 参见

- {{Jref java.util.Calendar#SUNDAY}}：星期的起点，值为 1
- {{Jref java.util.Calendar#MONDAY}}：星期一的取值，值为 2
- {{Jref java.util.Calendar#DAY_OF_WEEK_IN_MONTH}}：当月第几个星期几
- {{Jref java.util.Calendar#get}}：读取 `DAY_OF_WEEK` 字段
- {{Jref java.util.Calendar#set}}：设置 `DAY_OF_WEEK` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
