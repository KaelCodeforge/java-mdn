---
title: AM_PM
compat: java.util.Calendar#AM_PM
---

# AM_PM

```java
public static final int AM_PM
```

## 描述

用于 `get` 和 `set` 的字段编号，表示 `HOUR` 是在正午之前还是之后。例如下午 10:04:15.250 的 `AM_PM` 是 `PM`。

## 字段值

类型 `int`，`final` 常量，值 `9`，是传给 `get` / `set` 的字段编号。这个字段的取值是 `AM`（`0`）或 `PM`（`1`）。

12 小时制用 `AM_PM` 加 `HOUR` 表示一天中的小时：小时取值 `0` 到 `11`，午夜和正午都记为 `0`，要靠 `AM_PM` 区分。正午属于 `PM`，午夜属于 `AM`。24 小时制直接用 `HOUR_OF_DAY`，不必读写 `AM_PM`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#am_pm-basic -->
```java
Calendar calAmPm = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calAmPm.clear();
calAmPm.set(2024, Calendar.JUNE, 15, 22, 4, 15);
System.out.println("AM_PM = " + Calendar.AM_PM);
// => AM_PM = 9
System.out.println("22:04:15 的 AM_PM = " + calAmPm.get(Calendar.AM_PM) + "（PM = " + Calendar.PM + "）");
// => 22:04:15 的 AM_PM = 1（PM = 1）
calAmPm.set(Calendar.AM_PM, Calendar.AM);
calAmPm.set(Calendar.HOUR, 10);
System.out.println("设为 AM + HOUR 10 后 HOUR_OF_DAY = " + calAmPm.get(Calendar.HOUR_OF_DAY));
// => 设为 AM + HOUR 10 后 HOUR_OF_DAY = 10
System.out.println("AM_PM 与 HOUR 的字段编号相邻 -> " + (Calendar.HOUR - Calendar.AM_PM == 1));
// => AM_PM 与 HOUR 的字段编号相邻 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#AM_PM}}

## 参见

- {{Jref java.util.Calendar#AM}}：上午的取值，值为 0
- {{Jref java.util.Calendar#PM}}：下午的取值，值为 1
- {{Jref java.util.Calendar#HOUR}}：12 小时制的小时
- {{Jref java.util.Calendar#HOUR_OF_DAY}}：24 小时制的小时
- {{Jref java.util.Calendar#get}}：读取 `AM_PM` 字段
- {{Jref java.util.Calendar#set}}：设置 `AM_PM` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
