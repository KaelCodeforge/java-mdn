---
title: UNDECIMBER
compat: java.util.Calendar#UNDECIMBER
---

# UNDECIMBER

```java
public static final int UNDECIMBER
```

## 描述

`Calendar.MONTH` 字段的取值常量，表示一年的第十三个月，值为 `12`。`GregorianCalendar` 不使用这个值（公历一年只有 12 个月，`DECEMBER` 为 `11`），它主要供阴历等存在闰月的日历系统使用。

## 字段值

类型 `int`，`static final` 常量，值 `12`，是 `Calendar.MONTH` 字段的取值，等于 `DECEMBER + 1`。公历的 `MONTH` 取值范围是 0（`JANUARY`）到 11（`DECEMBER`），并不使用 `UNDECIMBER`；在默认的宽松模式下把公历月份设为 `UNDECIMBER` 会被规范化，顺延成下一年的 1 月。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#undecimber-basic -->
```java
Calendar undecimberCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
undecimberCal.clear();
System.out.println("Calendar.UNDECIMBER = " + Calendar.UNDECIMBER);
// => Calendar.UNDECIMBER = 12
System.out.println("UNDECIMBER == DECEMBER + 1 -> " + (Calendar.UNDECIMBER == Calendar.DECEMBER + 1));
// => UNDECIMBER == DECEMBER + 1 -> true
System.out.println("公历 MONTH 的实际上限 = " + undecimberCal.getActualMaximum(Calendar.MONTH));
// => 公历 MONTH 的实际上限 = 11
undecimberCal.set(2024, Calendar.UNDECIMBER, 15);
System.out.println("把月份设为 UNDECIMBER 后 -> " + undecimberCal.get(Calendar.YEAR) + "-"
        + (undecimberCal.get(Calendar.MONTH) + 1) + "-" + undecimberCal.get(Calendar.DAY_OF_MONTH));
// => 把月份设为 UNDECIMBER 后 -> 2025-1-15
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#UNDECIMBER}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：月份字段的编号
- {{Jref java.util.Calendar#set}}：设置月份时使用的字段
- {{Jref java.util.Calendar#get}}：读取月份值
- {{Jref java.util.Calendar#getActualMaximum}}：查询某个月份字段在当前日历下的实际最大值

- [`Calendar`](../index.md)：这个类型的全部成员
