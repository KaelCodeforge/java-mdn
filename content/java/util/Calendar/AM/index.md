---
title: AM
compat: java.util.Calendar#AM
---

# AM

```java
public static final int AM
```

## 描述

`Calendar.AM_PM` 字段的取值，表示从午夜到正午之前的时间段，值为 `0`。`cal.get(Calendar.AM_PM)` 在上午返回它，与 `PM`（`1`）相对。

## 字段值

类型 `int`，`final` 常量，值 `0`，是 `AM_PM` 字段的取值。注意区分：`AM_PM` 是字段编号（值为 `9`），`AM` 是这个字段的取值。

时间段从午夜（含）到正午（不含）为 `AM`；正午属于 `PM`，所以 `12:00:00` 的 `AM_PM` 是 `PM`。用 12 小时制读取或设置小时时，字段组合是 `AM_PM` 加 `HOUR`；读取 24 小时制的小时用 `HOUR_OF_DAY`，它不需要 `AM_PM`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#am-basic -->
```java
Calendar calAm = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calAm.clear();
calAm.set(2024, Calendar.JUNE, 15, 22, 4, 15);
System.out.println("AM = " + Calendar.AM + "，PM = " + Calendar.PM);
// => AM = 0，PM = 1
System.out.println("22:04:15 的 AM_PM = " + calAm.get(Calendar.AM_PM) + "，是 PM -> " + (calAm.get(Calendar.AM_PM) == Calendar.PM));
// => 22:04:15 的 AM_PM = 1，是 PM -> true
calAm.set(2024, Calendar.JUNE, 15, 0, 0, 1);
System.out.println("00:00:01 的 AM_PM = " + calAm.get(Calendar.AM_PM) + "，是 AM -> " + (calAm.get(Calendar.AM_PM) == Calendar.AM));
// => 00:00:01 的 AM_PM = 0，是 AM -> true
calAm.set(2024, Calendar.JUNE, 15, 12, 0, 0);
System.out.println("正午 12:00:00 的 AM_PM = " + calAm.get(Calendar.AM_PM) + "（PM = " + Calendar.PM + "）");
// => 正午 12:00:00 的 AM_PM = 1（PM = 1）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#AM}}

## 参见

- {{Jref java.util.Calendar#AM_PM}}：`AM` / `PM` 所属的字段编号
- {{Jref java.util.Calendar#PM}}：下午的取值，值为 1
- {{Jref java.util.Calendar#HOUR}}：12 小时制的小时，需配合 `AM_PM`
- {{Jref java.util.Calendar#HOUR_OF_DAY}}：24 小时制的小时
- {{Jref java.util.Calendar#get}}：用 `Calendar.AM_PM` 读取上午或下午
- [`Calendar`](../index.md)：这个类型的全部成员
