---
title: DAY_OF_YEAR
compat: java.util.Calendar#DAY_OF_YEAR
---

# DAY_OF_YEAR

```java
public static final int DAY_OF_YEAR
```

## 描述

用于 `get` 和 `set` 的字段编号，表示当天是当前年份中的第几天。一年的第一天取值为 `1`。

## 字段值

类型 `int`，`final` 常量，值 `6`，是传给 `get` / `set` 的字段编号。取值从 `1` 到当年的天数（平年 `365`，闰年 `366`，可用 `getActualMaximum(DAY_OF_YEAR)` 查询）。它与 `DAY_OF_MONTH` 不同：`DAY_OF_MONTH` 是一月中的第几天，`DAY_OF_YEAR` 是一年中的第几天。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#day_of_year-basic -->
```java
Calendar calDoy = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calDoy.clear();
calDoy.set(2024, Calendar.MARCH, 1);
System.out.println("DAY_OF_YEAR = " + Calendar.DAY_OF_YEAR);
// => DAY_OF_YEAR = 6
System.out.println("2024-03-01（闰年）的 DAY_OF_YEAR = " + calDoy.get(Calendar.DAY_OF_YEAR));
// => 2024-03-01（闰年）的 DAY_OF_YEAR = 61
System.out.println("2024 年最大 DAY_OF_YEAR = " + calDoy.getActualMaximum(Calendar.DAY_OF_YEAR));
// => 2024 年最大 DAY_OF_YEAR = 366
calDoy.set(Calendar.DAY_OF_YEAR, 1);
System.out.println("设为 1 后 -> " + calDoy.get(Calendar.YEAR) + "-" + (calDoy.get(Calendar.MONTH) + 1) + "-" + calDoy.get(Calendar.DAY_OF_MONTH));
// => 设为 1 后 -> 2024-1-1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#DAY_OF_YEAR}}

## 参见

- {{Jref java.util.Calendar#YEAR}}：年份字段
- {{Jref java.util.Calendar#DAY_OF_MONTH}}：一月中的第几天
- {{Jref java.util.Calendar#MONTH}}：月份字段
- {{Jref java.util.Calendar#getActualMaximum}}：查询当年最大天数
- {{Jref java.util.Calendar#get}}：读取 `DAY_OF_YEAR` 字段
- {{Jref java.util.Calendar#set}}：设置 `DAY_OF_YEAR` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
