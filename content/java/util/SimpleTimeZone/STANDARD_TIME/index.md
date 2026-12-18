---
title: STANDARD_TIME
compat: java.util.SimpleTimeZone#STANDARD_TIME
---

# STANDARD_TIME

```java
public static final int STANDARD_TIME
```

## 描述

`SimpleTimeZone` 的 `STANDARD_TIME` 常量指定夏令时起始或结束时刻按**标准时间**解释（即当地标准时间，不含夏令时偏移）。

## 字段值

类型 `int`，值为 `1`。它作为 `startTimeMode` 或 `endTimeMode` 传给 `SimpleTimeZone` 的完整构造器，表示对应规则里的 `startTime` 或 `endTime` 以标准时间计；无论它是起始规则还是结束规则，都按标准时间换算，不会在结束规则上额外扣掉夏令时偏移。另外两个模式是 {{Jref java.util.SimpleTimeZone#WALL_TIME}} 和 {{Jref java.util.SimpleTimeZone#UTC_TIME}}。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#STANDARD_TIME-mode -->
```java
System.out.println("STANDARD_TIME = " + SimpleTimeZone.STANDARD_TIME);
// => STANDARD_TIME = 1
SimpleTimeZone standard = new SimpleTimeZone(3600000, "Test/Standard",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR, SimpleTimeZone.STANDARD_TIME,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, SimpleTimeZone.STANDARD_TIME,
    HOUR);
System.out.println("六月偏移 = " + standard.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 六月偏移 = 7200000
System.out.println("一月偏移 = " + standard.getOffset(utc(2023, Calendar.JANUARY, 15, 12).getTime()));
// => 一月偏移 = 3600000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#STANDARD_TIME}}

## 参见

- {{Jref java.util.SimpleTimeZone#WALL_TIME}} —— 按墙上时钟时间解释规则时刻
- {{Jref java.util.SimpleTimeZone#UTC_TIME}} —— 按 UTC 时间解释规则时刻
- {{Jref java.util.SimpleTimeZone#setStartRule}} / {{Jref java.util.SimpleTimeZone#setEndRule}} —— 通过 setter 设置规则时固定使用墙上时钟模式
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
