---
title: WALL_TIME
compat: java.util.SimpleTimeZone#WALL_TIME
---

# WALL_TIME

```java
public static final int WALL_TIME
```

## 描述

`SimpleTimeZone` 的 `WALL_TIME` 常量指定夏令时起始或结束时刻按**墙上时钟时间**解释：起始规则里的时刻按标准时间理解，结束规则里的时刻按夏令时时间理解。

## 字段值

类型 `int`，值为 `0`。它作为 `startTimeMode` 或 `endTimeMode` 传给 `SimpleTimeZone` 的完整构造器，也是各个 `setStartRule` / `setEndRule` 重载固定采用的模式。例如夏令时在凌晨 2:00（墙上时钟）结束，写成 `7200000` 毫秒即可；由于此时夏令时仍在生效，这个时刻对应的实际时刻与标准时间相差一个夏令时偏移。另外两个模式是 {{Jref java.util.SimpleTimeZone#STANDARD_TIME}} 和 {{Jref java.util.SimpleTimeZone#UTC_TIME}}。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#WALL_TIME-mode -->
```java
System.out.println("WALL_TIME = " + SimpleTimeZone.WALL_TIME);
// => WALL_TIME = 0
SimpleTimeZone la = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
System.out.println("六月偏移 = " + la.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 六月偏移 = -25200000
System.out.println("一月偏移 = " + la.getOffset(utc(2023, Calendar.JANUARY, 15, 12).getTime()));
// => 一月偏移 = -28800000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#WALL_TIME}}

## 参见

- {{Jref java.util.SimpleTimeZone#STANDARD_TIME}} —— 按标准时间解释规则时刻
- {{Jref java.util.SimpleTimeZone#UTC_TIME}} —— 按 UTC 时间解释规则时刻
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
