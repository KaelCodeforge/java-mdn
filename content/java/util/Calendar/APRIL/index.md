---
title: APRIL
compat: java.util.Calendar#APRIL
---

# APRIL

```java
public static final int APRIL
```

## 描述

`MONTH` 字段的取值，表示公历和儒略历的第三个月，即四月，值为 `3`。

## 字段值

类型 `int`，`final` 常量，值 `3`，是 `MONTH` 字段的取值。注意月份取值从 `0` 开始：`MONTH` 字段编号本身是 `2`，而一月是 `JANUARY`（`0`），四月是 `APRIL`（`3`）。相邻常量是 `MARCH`（`2`）和 `MAY`（`4`）。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#april-basic -->
```java
Calendar calApr = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calApr.clear();
calApr.set(2024, Calendar.APRIL, 15);
System.out.println("APRIL = " + Calendar.APRIL + "，MARCH = " + Calendar.MARCH);
// => APRIL = 3，MARCH = 2
System.out.println("2024-04-15 的 MONTH = " + calApr.get(Calendar.MONTH) + "，是四月 -> " + (calApr.get(Calendar.MONTH) == Calendar.APRIL));
// => 2024-04-15 的 MONTH = 3，是四月 -> true
System.out.println("显示名 = " + calApr.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
// => 显示名 = April
System.out.println("APRIL == MARCH + 1 -> " + (Calendar.APRIL == Calendar.MARCH + 1));
// => APRIL == MARCH + 1 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#APRIL}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：月份字段的字段编号
- {{Jref java.util.Calendar#MARCH}}：前一个月，值为 2
- {{Jref java.util.Calendar#MAY}}：后一个月，值为 4
- {{Jref java.util.Calendar#getDisplayName}}：把月份取成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
