---
title: JULY
compat: java.util.Calendar#JULY
---

# JULY

```java
public static final int JULY
```

## 描述

`MONTH` 字段的取值，表示公历和儒略历的第七个月，即七月，值为 `6`。

## 字段值

类型 `int`，`final` 常量，值 `6`，是 `MONTH` 字段的取值。月份取值从 `0` 开始，第七个月是 `6` 而不是 `7`；相邻常量是 `JUNE`（`5`）和 `AUGUST`（`7`）。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#july-basic -->
```java
Calendar calJul = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calJul.clear();
calJul.set(2024, Calendar.JULY, 15);
System.out.println("JULY = " + Calendar.JULY);
// => JULY = 6
System.out.println("2024-07-15 的 MONTH = " + calJul.get(Calendar.MONTH) + "，是七月 -> " + (calJul.get(Calendar.MONTH) == Calendar.JULY));
// => 2024-07-15 的 MONTH = 6，是七月 -> true
System.out.println("显示名 = " + calJul.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
// => 显示名 = July
System.out.println("JULY == JUNE + 1 -> " + (Calendar.JULY == Calendar.JUNE + 1));
// => JULY == JUNE + 1 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#JULY}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：月份字段的字段编号
- {{Jref java.util.Calendar#JUNE}}：前一个月，值为 5
- {{Jref java.util.Calendar#AUGUST}}：后一个月，值为 7
- {{Jref java.util.Calendar#getDisplayName}}：把月份取成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
