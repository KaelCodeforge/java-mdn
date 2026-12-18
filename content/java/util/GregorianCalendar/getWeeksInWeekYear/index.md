---
title: getWeeksInWeekYear()
compat: java.util.GregorianCalendar#getWeeksInWeekYear
---

# getWeeksInWeekYear()

```java
public int getWeeksInWeekYear()
```

## 描述

`GregorianCalendar` 的 **`getWeeksInWeekYear`** 返回当前日历所在 week year 包含的**周数**（52 或 53）。

它按 week year 计算总周数，而 `getActualMaximum(WEEK_OF_YEAR)` 是按日历年 `YEAR` 计算的，跨年时两者可能不同。例如在 ISO 8601 兼容设置下，当前日期为 2008 年 12 月 31 日时，`getWeeksInWeekYear()` 返回 53，而 `getActualMaximum(WEEK_OF_YEAR)` 返回 52。

## 返回值

返回当前 week year 的周数，类型为 `int`，可能是 52 或 53。它返回的是当前日历所在 week year 的周数，不一定等于按日历年 `YEAR` 得到的 `WEEK_OF_YEAR` 最大值。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getWeeksInWeekYear-basic -->
```java
GregorianCalendar weeksCal = utc();
weeksCal.setFirstDayOfWeek(Calendar.MONDAY);
weeksCal.setMinimalDaysInFirstWeek(4);
weeksCal.clear();
weeksCal.set(2008, Calendar.DECEMBER, 31);
System.out.println("2008-12-31 week year -> " + weeksCal.getWeekYear());
// => 2008-12-31 week year -> 2009
System.out.println("getWeeksInWeekYear() -> " + weeksCal.getWeeksInWeekYear());
// => getWeeksInWeekYear() -> 53
System.out.println("getActualMaximum(WEEK_OF_YEAR) -> " + weeksCal.getActualMaximum(Calendar.WEEK_OF_YEAR));
// => getActualMaximum(WEEK_OF_YEAR) -> 52
```
<!-- /doctest -->

在 ISO 8601 兼容设置下，2008-12-31 已属于 week year 2009；这个 week year 有 53 周，而该日历按日历年算出的 `WEEK_OF_YEAR` 最大值是 52。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getWeeksInWeekYear}}

## 参见

- {{Jref java.util.GregorianCalendar#getWeekYear}}：当前日期所属的 week year
- {{Jref java.util.GregorianCalendar#getActualMaximum}}：按日历年计算 `WEEK_OF_YEAR` 最大值
- {{Jref java.util.Calendar#WEEK_OF_YEAR}}：一年中的周字段
- {{Jref java.util.GregorianCalendar#isWeekDateSupported}}：是否支持周日期
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
