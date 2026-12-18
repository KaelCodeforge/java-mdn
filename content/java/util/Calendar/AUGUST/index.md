---
title: AUGUST
compat: java.util.Calendar#AUGUST
---

# AUGUST

```java
public static final int AUGUST
```

## 描述

`MONTH` 字段的取值，表示公历和儒略历的第八个月，即八月，值为 `7`。

## 字段值

类型 `int`，`final` 常量，值 `7`，是 `MONTH` 字段的取值。月份取值从 `0` 开始，所以第八个月是 `7` 而不是 `8`；相邻常量是 `JULY`（`6`）和 `SEPTEMBER`（`8`）。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#august-basic -->
```java
Calendar calAug = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calAug.clear();
calAug.set(2024, Calendar.AUGUST, 15);
System.out.println("AUGUST = " + Calendar.AUGUST);
// => AUGUST = 7
System.out.println("2024-08-15 的 MONTH = " + calAug.get(Calendar.MONTH) + "，是八月 -> " + (calAug.get(Calendar.MONTH) == Calendar.AUGUST));
// => 2024-08-15 的 MONTH = 7，是八月 -> true
System.out.println("显示名 = " + calAug.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
// => 显示名 = August
System.out.println("AUGUST == JULY + 1 -> " + (Calendar.AUGUST == Calendar.JULY + 1));
// => AUGUST == JULY + 1 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#AUGUST}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：月份字段的字段编号
- {{Jref java.util.Calendar#JULY}}：前一个月，值为 6
- {{Jref java.util.Calendar#SEPTEMBER}}：后一个月，值为 8
- {{Jref java.util.Calendar#getDisplayName}}：把月份取成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
