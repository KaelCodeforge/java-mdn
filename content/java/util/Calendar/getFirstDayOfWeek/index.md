---
title: getFirstDayOfWeek()
compat: java.util.Calendar#getFirstDayOfWeek
---

# getFirstDayOfWeek()

```java
public int getFirstDayOfWeek()
```

## 描述

获取一周的第一天是哪一天，例如在美国是 `SUNDAY`，在法国是 `MONDAY`。该值由地区数据决定，也可以通过 {{Jref java.util.Calendar#setFirstDayOfWeek}} 修改；它与 {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}} 一起决定周字段（如 {{Jref java.util.Calendar#WEEK_OF_YEAR}}、`WEEK_OF_MONTH`）的计算方式。

## 返回值

返回一周的第一天，类型为 `int`，取值是 `SUNDAY`（1）到 `SATURDAY`（7）之间的 `DAY_OF_WEEK` 常量之一。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getFirstDayOfWeek-basic -->
```java
Calendar weekCal = Calendar.getInstance(Locale.US);
System.out.println("US 首日为 SUNDAY = " + (weekCal.getFirstDayOfWeek() == Calendar.SUNDAY));
// => US 首日为 SUNDAY = true
Calendar frCal = Calendar.getInstance(Locale.FRANCE);
System.out.println("France 首日为 MONDAY = " + (frCal.getFirstDayOfWeek() == Calendar.MONDAY));
// => France 首日为 MONDAY = true
weekCal.setFirstDayOfWeek(Calendar.MONDAY);
System.out.println("setFirstDayOfWeek(MONDAY) 后 = " + (weekCal.getFirstDayOfWeek() == Calendar.MONDAY));
// => setFirstDayOfWeek(MONDAY) 后 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getFirstDayOfWeek}}

## 参见

- {{Jref java.util.Calendar#setFirstDayOfWeek}}：设置一周的第一天
- {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}}：首周最少天数
- {{Jref java.util.Calendar#WEEK_OF_YEAR}}：一年中的周字段
- [`Calendar`](../index.md)：这个类型的全部成员
