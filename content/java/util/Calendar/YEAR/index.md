---
title: YEAR
compat: java.util.Calendar#YEAR
---

# YEAR

```java
public static final int YEAR
```

## 描述

用于 `get` 和 `set` 的字段编号，表示年份。它是一个与日历系统相关的值，具体含义见各子类的文档，例如 `GregorianCalendar` 中表示公历年份，可与 `ERA` 字段（公元/公元前）配合表达纪年。

## 字段值

类型 `int`，`static final` 常量，值 `1`，是 `Calendar` 识别的字段编号之一（`ERA` 为 0）。通过 `get(Calendar.YEAR)` 读取年份、`set(Calendar.YEAR, year)` 修改年份；单独修改年份时其余已设置字段保持不变。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#year-basic -->
```java
Calendar yearCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
yearCal.clear();
yearCal.set(2024, Calendar.JUNE, 15);
System.out.println("Calendar.YEAR = " + Calendar.YEAR + "，Calendar.ERA = " + Calendar.ERA);
// => Calendar.YEAR = 1，Calendar.ERA = 0
System.out.println("get(YEAR) = " + yearCal.get(Calendar.YEAR));
// => get(YEAR) = 2024
System.out.println("get(ERA) == GregorianCalendar.AD -> " + (yearCal.get(Calendar.ERA) == GregorianCalendar.AD));
// => get(ERA) == GregorianCalendar.AD -> true
yearCal.set(Calendar.YEAR, 2000);
System.out.println("set(YEAR, 2000) 后 -> " + yearCal.get(Calendar.YEAR) + "-"
        + (yearCal.get(Calendar.MONTH) + 1) + "-" + yearCal.get(Calendar.DAY_OF_MONTH));
// => set(YEAR, 2000) 后 -> 2000-6-15
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#YEAR}}

## 参见

- {{Jref java.util.Calendar#ERA}}：纪年字段的编号，与 `YEAR` 配合表示年份
- {{Jref java.util.Calendar#get}}：读取年份
- {{Jref java.util.Calendar#set}}：设置年份
- {{Jref java.util.Calendar#getActualMaximum}}：年份相关字段的实际取值范围

- [`Calendar`](../index.md)：这个类型的全部成员
