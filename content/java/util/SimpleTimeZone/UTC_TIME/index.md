---
title: UTC_TIME
compat: java.util.SimpleTimeZone#UTC_TIME
---

# UTC_TIME

```java
public static final int UTC_TIME
```

## 描述

`SimpleTimeZone` 的 `UTC_TIME` 常量指定夏令时起始或结束时刻按 **UTC 时间**解释，与当地时区偏移和夏令时偏移都无关。

## 字段值

类型 `int`，值为 `2`。它作为 `startTimeMode` 或 `endTimeMode` 传给 `SimpleTimeZone` 的完整构造器，适合表达以 UTC 统一定义的夏令时规则（欧洲一些时区的规则就是如此）。另外两个模式是 {{Jref java.util.SimpleTimeZone#WALL_TIME}} 和 {{Jref java.util.SimpleTimeZone#STANDARD_TIME}}。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#UTC_TIME-mode -->
```java
System.out.println("UTC_TIME = " + SimpleTimeZone.UTC_TIME);
// => UTC_TIME = 2
SimpleTimeZone paris = new SimpleTimeZone(3600000, "Europe/Paris",
    Calendar.MARCH, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME, HOUR);
System.out.println("六月偏移 = " + paris.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 六月偏移 = 7200000
System.out.println("一月偏移 = " + paris.getOffset(utc(2023, Calendar.JANUARY, 15, 12).getTime()));
// => 一月偏移 = 3600000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#UTC_TIME}}

## 参见

- {{Jref java.util.SimpleTimeZone#WALL_TIME}} —— 按墙上时钟时间解释规则时刻
- {{Jref java.util.SimpleTimeZone#STANDARD_TIME}} —— 按标准时间解释规则时刻
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
