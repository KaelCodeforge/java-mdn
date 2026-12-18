---
title: FEBRUARY
compat: java.util.Calendar#FEBRUARY
---

# FEBRUARY

```java
public static final int FEBRUARY
```

## 描述

`MONTH` 字段的取值，表示公历和儒略历的第二个月，即二月，值为 `1`。

## 字段值

类型 `int`，`final` 常量，值 `1`，是 `MONTH` 字段的取值。`MONTH` 字段编号本身是 `2`，而月份取值从 `0` 开始：`JANUARY` 为 `0`，`FEBRUARY` 为 `1`，`MARCH` 为 `2`。二月的天数随闰年变化，平年 28 天、闰年 29 天，可以用 `getActualMaximum(DAY_OF_MONTH)` 查询具体年份的天数。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#february-basic -->
```java
Calendar calFeb = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calFeb.clear();
calFeb.set(2024, Calendar.FEBRUARY, 1);
System.out.println("FEBRUARY = " + Calendar.FEBRUARY);
// => FEBRUARY = 1
System.out.println("2024-02-01 的 MONTH = " + calFeb.get(Calendar.MONTH) + "，显示名 = " + calFeb.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
// => 2024-02-01 的 MONTH = 1，显示名 = February
System.out.println("2024 年 2 月最大天数 = " + calFeb.getActualMaximum(Calendar.DAY_OF_MONTH));
// => 2024 年 2 月最大天数 = 29
calFeb.set(2023, Calendar.FEBRUARY, 1);
System.out.println("2023 年 2 月最大天数 = " + calFeb.getActualMaximum(Calendar.DAY_OF_MONTH));
// => 2023 年 2 月最大天数 = 28
System.out.println("FEBRUARY == JANUARY + 1 -> " + (Calendar.FEBRUARY == Calendar.JANUARY + 1));
// => FEBRUARY == JANUARY + 1 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#FEBRUARY}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：月份字段的字段编号
- {{Jref java.util.Calendar#JANUARY}}：前一个月，值为 0
- {{Jref java.util.Calendar#MARCH}}：后一个月，值为 2
- {{Jref java.util.Calendar#getActualMaximum}}：查询当月天数
- {{Jref java.util.Calendar#getDisplayName}}：把月份取成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
