---
title: HOUR
compat: java.util.Calendar#HOUR
---

# HOUR

```java
public static final int HOUR
```

## 描述

用于 `get` 和 `set` 的字段编号，表示上午或下午的小时。`HOUR` 用在 12 小时制中（`0` 到 `11`），正午和午夜都记为 `0`，而不是 `12`。例如下午 10:04:15.250 的 `HOUR` 是 `10`。

## 字段值

类型 `int`，`final` 常量，值 `10`，是传给 `get` / `set` 的字段编号。字段取值是 `0` 到 `11`，必须配合 `AM_PM` 字段才能确定上午还是下午：正午 `12:xx` 的 `HOUR` 是 `0` 且 `AM_PM` 是 `PM`，午夜 `00:xx` 的 `HOUR` 是 `0` 且 `AM_PM` 是 `AM`。24 小时制的小时用 `HOUR_OF_DAY`（`0` 到 `23`）。

设置 12 小时制时间时，先设 `HOUR` 再设 `AM_PM`（或反过来），最终以 `AM_PM + HOUR` 的组合为准；解析字段时这个组合优先级低于 `HOUR_OF_DAY`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#hour-basic -->
```java
Calendar calHour = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calHour.clear();
calHour.set(2024, Calendar.JUNE, 15, 22, 4, 15);
calHour.set(Calendar.MILLISECOND, 250);
System.out.println("HOUR = " + Calendar.HOUR);
// => HOUR = 10
System.out.println("22:04:15.250 的 HOUR = " + calHour.get(Calendar.HOUR) + "，AM_PM = " + calHour.get(Calendar.AM_PM) + "（PM = " + Calendar.PM + "）");
// => 22:04:15.250 的 HOUR = 10，AM_PM = 1（PM = 1）
calHour.set(Calendar.HOUR_OF_DAY, 12);
System.out.println("正午 12 点多时 HOUR = " + calHour.get(Calendar.HOUR) + "，AM_PM = " + calHour.get(Calendar.AM_PM));
// => 正午 12 点多时 HOUR = 0，AM_PM = 1
calHour.set(Calendar.HOUR_OF_DAY, 0);
System.out.println("午夜 0 点多时 HOUR = " + calHour.get(Calendar.HOUR) + "，AM_PM = " + calHour.get(Calendar.AM_PM) + "（AM = " + Calendar.AM + "）");
// => 午夜 0 点多时 HOUR = 0，AM_PM = 0（AM = 0）
calHour.set(Calendar.HOUR, 10);
calHour.set(Calendar.AM_PM, Calendar.PM);
System.out.println("设 HOUR=10、AM_PM=PM 后 HOUR_OF_DAY = " + calHour.get(Calendar.HOUR_OF_DAY));
// => 设 HOUR=10、AM_PM=PM 后 HOUR_OF_DAY = 22
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#HOUR}}

## 参见

- {{Jref java.util.Calendar#HOUR_OF_DAY}}：24 小时制的小时
- {{Jref java.util.Calendar#AM_PM}}：与 `HOUR` 配合的上午/下午字段
- {{Jref java.util.Calendar#AM}}：上午的取值，值为 0
- {{Jref java.util.Calendar#PM}}：下午的取值，值为 1
- {{Jref java.util.Calendar#get}}：读取 `HOUR` 字段
- {{Jref java.util.Calendar#set}}：设置 `HOUR` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
