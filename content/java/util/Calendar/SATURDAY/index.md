---
title: SATURDAY
compat: java.util.Calendar#SATURDAY
---

# SATURDAY

```java
public static final int SATURDAY
```

## 描述

`Calendar.DAY_OF_WEEK` 字段的取值，表示星期六，值为 `7`。`cal.get(Calendar.DAY_OF_WEEK)` 返回的就是这类常量之一，`Calendar.DAY_OF_WEEK` 的取值从 `SUNDAY`（1）排到 `SATURDAY`（7）。

## 字段值

类型 `int`，`final` 常量，值 `7`，是 `DAY_OF_WEEK` 字段的取值。注意字段编号 `Calendar.DAY_OF_WEEK` 本身的值是 `7`，与星期取值是两回事。一周从 `SUNDAY`（1）开始计数，星期六的值为 `7`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#saturday-basic -->
```java
java.util.Calendar calSat = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calSat.clear();
calSat.set(2024, java.util.Calendar.JUNE, 15);
System.out.println("SATURDAY = " + java.util.Calendar.SATURDAY);
// => SATURDAY = 7
System.out.println("2024-06-15 的 DAY_OF_WEEK = " + calSat.get(java.util.Calendar.DAY_OF_WEEK));
// => 2024-06-15 的 DAY_OF_WEEK = 7
System.out.println("是周六 -> " + (calSat.get(java.util.Calendar.DAY_OF_WEEK) == java.util.Calendar.SATURDAY));
// => 是周六 -> true
System.out.println("SATURDAY == SUNDAY + 6 -> " + (java.util.Calendar.SATURDAY == java.util.Calendar.SUNDAY + 6));
// => SATURDAY == SUNDAY + 6 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#SATURDAY}}

## 参见

- {{Jref java.util.Calendar#DAY_OF_WEEK}}：读取或设置星期几时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.DAY_OF_WEEK` 取出星期值
- {{Jref java.util.Calendar#set}}：用 `Calendar.SATURDAY` 设置星期几
- {{Jref java.util.Calendar#FRIDAY}}：相邻的星期常量
- [`Calendar`](../index.md)：这个类型的全部成员
