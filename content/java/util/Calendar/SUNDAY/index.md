---
title: SUNDAY
compat: java.util.Calendar#SUNDAY
---

# SUNDAY

```java
public static final int SUNDAY
```

## 描述

`Calendar.DAY_OF_WEEK` 字段的取值，表示星期日，值为 `1`。`cal.get(Calendar.DAY_OF_WEEK)` 返回的就是这类常量之一，`Calendar.DAY_OF_WEEK` 的取值从 `SUNDAY`（1）排到 `SATURDAY`（7）。

## 字段值

类型 `int`，`final` 常量，值 `1`，是 `DAY_OF_WEEK` 字段的取值。注意字段编号 `Calendar.DAY_OF_WEEK` 本身的值是 `7`，与星期取值是两回事。一周从 `SUNDAY`（1）开始计数，星期日的值为 `1`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#sunday-basic -->
```java
java.util.Calendar calSun = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calSun.clear();
calSun.set(2024, java.util.Calendar.JUNE, 16);
System.out.println("SUNDAY = " + java.util.Calendar.SUNDAY);
// => SUNDAY = 1
System.out.println("2024-06-16 的 DAY_OF_WEEK = " + calSun.get(java.util.Calendar.DAY_OF_WEEK));
// => 2024-06-16 的 DAY_OF_WEEK = 1
System.out.println("是周日 -> " + (calSun.get(java.util.Calendar.DAY_OF_WEEK) == java.util.Calendar.SUNDAY));
// => 是周日 -> true
calSun.set(2024, java.util.Calendar.JUNE, 15);
System.out.println("2024-06-15 是周日 -> " + (calSun.get(java.util.Calendar.DAY_OF_WEEK) == java.util.Calendar.SUNDAY));
// => 2024-06-15 是周日 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#SUNDAY}}

## 参见

- {{Jref java.util.Calendar#DAY_OF_WEEK}}：读取或设置星期几时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.DAY_OF_WEEK` 取出星期值
- {{Jref java.util.Calendar#set}}：用 `Calendar.SUNDAY` 设置星期几
- {{Jref java.util.Calendar#MONDAY}}：相邻的星期常量
- [`Calendar`](../index.md)：这个类型的全部成员
