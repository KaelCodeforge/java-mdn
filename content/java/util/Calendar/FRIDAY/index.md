---
title: FRIDAY
compat: java.util.Calendar#FRIDAY
---

# FRIDAY

```java
public static final int FRIDAY
```

## 描述

`Calendar.DAY_OF_WEEK` 字段的取值，表示星期五，值为 `6`。

## 字段值

类型 `int`，`final` 常量，值 `6`，是 `DAY_OF_WEEK` 字段的取值。注意字段编号 `Calendar.DAY_OF_WEEK` 本身的值是 `7`，与星期取值是两回事。一周从 `SUNDAY`（`1`）开始计数，相邻常量是 `THURSDAY`（`5`）和 `SATURDAY`（`7`）。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#friday-basic -->
```java
Calendar calFri = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calFri.clear();
calFri.set(2024, Calendar.JUNE, 21);
System.out.println("FRIDAY = " + Calendar.FRIDAY + "，SATURDAY = " + Calendar.SATURDAY);
// => FRIDAY = 6，SATURDAY = 7
System.out.println("2024-06-21 的 DAY_OF_WEEK = " + calFri.get(Calendar.DAY_OF_WEEK) + "，是周五 -> " + (calFri.get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY));
// => 2024-06-21 的 DAY_OF_WEEK = 6，是周五 -> true
calFri.set(2024, Calendar.JUNE, 20);
System.out.println("2024-06-20 的 DAY_OF_WEEK = " + calFri.get(Calendar.DAY_OF_WEEK) + "，是周五 -> " + (calFri.get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY));
// => 2024-06-20 的 DAY_OF_WEEK = 5，是周五 -> false
System.out.println("FRIDAY == THURSDAY + 1 -> " + (Calendar.FRIDAY == Calendar.THURSDAY + 1));
// => FRIDAY == THURSDAY + 1 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#FRIDAY}}

## 参见

- {{Jref java.util.Calendar#DAY_OF_WEEK}}：读取或设置星期几时使用的字段编号
- {{Jref java.util.Calendar#THURSDAY}}：前一天的取值，值为 5
- {{Jref java.util.Calendar#SATURDAY}}：后一天的取值，值为 7
- {{Jref java.util.Calendar#get}}：用 `Calendar.DAY_OF_WEEK` 取出星期值
- [`Calendar`](../index.md)：这个类型的全部成员
