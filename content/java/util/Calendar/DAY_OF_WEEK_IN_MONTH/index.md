---
title: DAY_OF_WEEK_IN_MONTH
compat: java.util.Calendar#DAY_OF_WEEK_IN_MONTH
---

# DAY_OF_WEEK_IN_MONTH

```java
public static final int DAY_OF_WEEK_IN_MONTH
```

## 描述

用于 `get` 和 `set` 的字段编号，表示当月第几个星期几。它与 `DAY_OF_WEEK` 字段一起唯一确定月内的某一天。

## 字段值

类型 `int`，`final` 常量，值 `8`，是传给 `get` / `set` 的字段编号。

与 `WEEK_OF_MONTH`、`WEEK_OF_YEAR` 不同，这个字段的值**不**依赖 `getFirstDayOfWeek()` 或 `getMinimalDaysInFirstWeek()`。`DAY_OF_MONTH` 为 `1` 到 `7` 时对应 `DAY_OF_WEEK_IN_MONTH` 为 `1`，`8` 到 `14` 对应 `2`，以此类推。

- `0` 表示第 1 周之前的那一周。
- 负值从月末倒着数，例如「当月最后一个周日」写成 `DAY_OF_WEEK = SUNDAY`、`DAY_OF_WEEK_IN_MONTH = -1`。
- 负值与正值在一个月内的对齐方式通常不同：例如一个月有 31 天时，`-1` 会与 `5` 重叠，并与 `4` 的末尾部分重叠。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#day_of_week_in_month-basic -->
```java
Calendar calDowim = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calDowim.clear();
calDowim.set(2024, Calendar.JUNE, 20);
System.out.println("DAY_OF_WEEK_IN_MONTH = " + Calendar.DAY_OF_WEEK_IN_MONTH);
// => DAY_OF_WEEK_IN_MONTH = 8
System.out.println("2024-06-20 的 DAY_OF_WEEK_IN_MONTH = " + calDowim.get(Calendar.DAY_OF_WEEK_IN_MONTH) + "（当月第 3 个周四）");
// => 2024-06-20 的 DAY_OF_WEEK_IN_MONTH = 3（当月第 3 个周四）
calDowim.set(Calendar.DAY_OF_WEEK_IN_MONTH, -1);
System.out.println("设为 -1（当月最后一个周四）后 -> " + calDowim.get(Calendar.YEAR) + "-" + (calDowim.get(Calendar.MONTH) + 1) + "-" + calDowim.get(Calendar.DAY_OF_MONTH));
// => 设为 -1（当月最后一个周四）后 -> 2024-6-27
calDowim.set(Calendar.DAY_OF_WEEK_IN_MONTH, 0);
System.out.println("设为 0（第 1 周之前的那一周）后 -> " + calDowim.get(Calendar.YEAR) + "-" + (calDowim.get(Calendar.MONTH) + 1) + "-" + calDowim.get(Calendar.DAY_OF_MONTH));
// => 设为 0（第 1 周之前的那一周）后 -> 2024-5-30
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#DAY_OF_WEEK_IN_MONTH}}

## 参见

- {{Jref java.util.Calendar#DAY_OF_WEEK}}：与本字段配合确定月内某一天
- {{Jref java.util.Calendar#DAY_OF_MONTH}}：月内第几天
- {{Jref java.util.Calendar#WEEK_OF_MONTH}}：受周定义影响的另一种月内定位
- {{Jref java.util.Calendar#WEEK_OF_YEAR}}：一年中的第几周
- {{Jref java.util.Calendar#get}}：读取本字段
- {{Jref java.util.Calendar#set}}：设置本字段
- [`Calendar`](../index.md)：这个类型的全部成员
