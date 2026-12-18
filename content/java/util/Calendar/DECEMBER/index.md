---
title: DECEMBER
compat: java.util.Calendar#DECEMBER
---

# DECEMBER

```java
public static final int DECEMBER
```

## 描述

`MONTH` 字段的取值，表示公历和儒略历的第十二个月，即十二月，值为 `11`。

## 字段值

类型 `int`，`final` 常量，值 `11`，是 `MONTH` 字段的取值。月份取值从 `0` 开始，第十二个月是 `11` 而不是 `12`；相邻常量是 `NOVEMBER`（`10`），在按月计数的历法（如农历）里，十二月之后还有 `UNDECIMBER`（`12`）。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#december-basic -->
```java
Calendar calDec = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calDec.clear();
calDec.set(2024, Calendar.DECEMBER, 31);
System.out.println("DECEMBER = " + Calendar.DECEMBER);
// => DECEMBER = 11
System.out.println("2024-12-31 的 MONTH = " + calDec.get(Calendar.MONTH) + "，是十二月 -> " + (calDec.get(Calendar.MONTH) == Calendar.DECEMBER));
// => 2024-12-31 的 MONTH = 11，是十二月 -> true
System.out.println("显示名 = " + calDec.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
// => 显示名 = December
System.out.println("DECEMBER == NOVEMBER + 1 -> " + (Calendar.DECEMBER == Calendar.NOVEMBER + 1));
// => DECEMBER == NOVEMBER + 1 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#DECEMBER}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：月份字段的字段编号
- {{Jref java.util.Calendar#NOVEMBER}}：前一个月，值为 10
- {{Jref java.util.Calendar#UNDECIMBER}}：第十三个月，值为 12
- {{Jref java.util.Calendar#JANUARY}}：一年的第一个月，值为 0
- {{Jref java.util.Calendar#getDisplayName}}：把月份取成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
