---
title: MONDAY
compat: java.util.Calendar#MONDAY
---

# MONDAY

```java
public static final int MONDAY
```

## 描述

`Calendar.DAY_OF_WEEK` 字段的取值，表示星期一，值为 `2`。`cal.get(Calendar.DAY_OF_WEEK)` 返回的就是这类常量之一，`Calendar.DAY_OF_WEEK` 的取值从 `SUNDAY`（1）排到 `SATURDAY`（7）。

## 字段值

类型 `int`，`final` 常量，值 `2`，是 `DAY_OF_WEEK` 字段的取值。注意字段编号 `Calendar.DAY_OF_WEEK` 本身的值是 `7`，与星期取值是两回事。一周从 `SUNDAY`（1）开始计数，星期一的值为 `2`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#monday-basic -->
```java
java.util.Calendar calMon = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calMon.clear();
calMon.set(2024, java.util.Calendar.JUNE, 17);
System.out.println("MONDAY = " + java.util.Calendar.MONDAY);
// => MONDAY = 2
System.out.println("2024-06-17 的 DAY_OF_WEEK = " + calMon.get(java.util.Calendar.DAY_OF_WEEK));
// => 2024-06-17 的 DAY_OF_WEEK = 2
System.out.println("是周一 -> " + (calMon.get(java.util.Calendar.DAY_OF_WEEK) == java.util.Calendar.MONDAY));
// => 是周一 -> true
System.out.println("MONDAY == SUNDAY + 1 -> " + (java.util.Calendar.MONDAY == java.util.Calendar.SUNDAY + 1));
// => MONDAY == SUNDAY + 1 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#MONDAY}}

## 参见

- {{Jref java.util.Calendar#DAY_OF_WEEK}}：读取或设置星期几时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.DAY_OF_WEEK` 取出星期值
- {{Jref java.util.Calendar#set}}：用 `Calendar.MONDAY` 设置星期几
- {{Jref java.util.Calendar#TUESDAY}}：相邻的星期常量
- [`Calendar`](../index.md)：这个类型的全部成员
