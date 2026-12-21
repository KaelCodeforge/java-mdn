---
title: HOUR_OF_DAY
compat: java.util.Calendar#HOUR_OF_DAY
---

# HOUR_OF_DAY

```java
public static final int HOUR_OF_DAY
```

## 描述

用于 `get` 和 `set` 的字段编号，表示一天中的小时。`HOUR_OF_DAY` 用在 24 小时制中，例如下午 10:04:15.250 的 `HOUR_OF_DAY` 是 `22`。

## 字段值

类型 `int`，`final` 常量，值 `11`，是传给 `get` / `set` 的字段编号。字段取值是 `0` 到 `23`，不需要配合 `AM_PM`。

与 `HOUR` 的区别：`HOUR` 是 12 小时制的小时（`0` 到 `11`），正午和午夜都是 `0`；`HOUR_OF_DAY` 是 24 小时制的小时，正午是 `12`。设置或读取 `HOUR_OF_DAY` 后，`AM_PM` 与 `HOUR` 也会随之对应；在解析字段的组合里，`HOUR_OF_DAY` 单独就能确定一天中的时间。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#hour_of_day-basic -->
```java
Calendar calHod = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calHod.clear();
calHod.set(2024, Calendar.JUNE, 15, 22, 4, 15);
System.out.println("HOUR_OF_DAY = " + Calendar.HOUR_OF_DAY);
// => HOUR_OF_DAY = 11
System.out.println("22:04:15 的 HOUR_OF_DAY = " + calHod.get(Calendar.HOUR_OF_DAY) + "，HOUR = " + calHod.get(Calendar.HOUR));
// => 22:04:15 的 HOUR_OF_DAY = 22，HOUR = 10
calHod.set(Calendar.HOUR_OF_DAY, 0);
System.out.println("设为 0 后 HOUR_OF_DAY = " + calHod.get(Calendar.HOUR_OF_DAY) + "，HOUR = " + calHod.get(Calendar.HOUR) + "（午夜）");
// => 设为 0 后 HOUR_OF_DAY = 0，HOUR = 0（午夜）
calHod.set(Calendar.HOUR_OF_DAY, 23);
System.out.println("设为 23 后 HOUR_OF_DAY = " + calHod.get(Calendar.HOUR_OF_DAY) + "，HOUR = " + calHod.get(Calendar.HOUR));
// => 设为 23 后 HOUR_OF_DAY = 23，HOUR = 11
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#HOUR_OF_DAY}}

## 参见

- {{Jref java.util.Calendar#HOUR}}：12 小时制的小时，需配合 `AM_PM`
- {{Jref java.util.Calendar#AM_PM}}：上午/下午字段
- {{Jref java.util.Calendar#MINUTE}}：分钟字段
- {{Jref java.util.Calendar#SECOND}}：秒字段
- {{Jref java.util.Calendar#get}}：读取 `HOUR_OF_DAY` 字段
- {{Jref java.util.Calendar#set}}：设置 `HOUR_OF_DAY` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
