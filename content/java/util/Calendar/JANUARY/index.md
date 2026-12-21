---
title: JANUARY
compat: java.util.Calendar#JANUARY
---

# JANUARY

```java
public static final int JANUARY
```

## 描述

`MONTH` 字段的取值，表示公历和儒略历的一年中的第一个月，即一月，值为 `0`。

## 字段值

类型 `int`，`final` 常量，值 `0`，是 `MONTH` 字段的取值。月份取值从 `0` 开始：一月是 `JANUARY`（`0`）而不是 `1`，`MONTH` 字段编号本身则是 `2`。相邻常量是 `FEBRUARY`（`1`）；在按月计数的历法中，一年的最后一个月之后是 `UNDECIMBER`（`12`），一年的第一个月在所有日历里都是 `JANUARY`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#january-basic -->
```java
Calendar calJan = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calJan.clear();
calJan.set(2024, Calendar.JANUARY, 15);
System.out.println("JANUARY = " + Calendar.JANUARY);
// => JANUARY = 0
System.out.println("2024-01-15 的 MONTH = " + calJan.get(Calendar.MONTH) + "，一月是 0 而不是 1");
// => 2024-01-15 的 MONTH = 0，一月是 0 而不是 1
System.out.println("显示名 = " + calJan.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
// => 显示名 = January
System.out.println("是 January -> " + (calJan.get(Calendar.MONTH) == Calendar.JANUARY));
// => 是 January -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#JANUARY}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：月份字段的字段编号
- {{Jref java.util.Calendar#FEBRUARY}}：第二个月，值为 1
- {{Jref java.util.Calendar#DECEMBER}}：第十二个月，值为 11
- {{Jref java.util.Calendar#getDisplayName}}：把月份取成可展示的名称
- {{Jref java.util.Calendar#get}}：读取 `MONTH` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
