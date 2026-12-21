---
title: isWeekDateSupported()
compat: java.util.GregorianCalendar#isWeekDateSupported
---

# isWeekDateSupported()

```java
public final boolean isWeekDateSupported()
```

## 描述

`GregorianCalendar` 的 **`isWeekDateSupported`** 恒返回 `true`，表示这个日历支持**周日期**（week dates，即用 week year、week of year、day of week 来描述日期），因此可以配合 `getWeekYear()`、`getWeeksInWeekYear()` 和 `setWeekDate()` 使用。

这是对 `Calendar.isWeekDateSupported()` 的覆写：`Calendar` 的默认实现返回 `false`，只有支持周日期计算的日历子类才返回 `true`。`GregorianCalendar` 总是支持周日期，所以方法体没有分支，结果永远是 `true`。

## 返回值

恒为 `true`（`boolean` 类型）。这是常量返回值，没有任何输入能让它返回 `false`，也不会抛异常。

## 示例

先确认它支持周日期，再直接用周日期设置并回读：

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob040.java#isWeekDateSupported-basic -->
```java
GregorianCalendar weekCal = utc();
System.out.println("isWeekDateSupported() -> " + weekCal.isWeekDateSupported());
// => isWeekDateSupported() -> true
weekCal.setWeekDate(2024, 1, Calendar.MONDAY);
System.out.println("支持周日期: 2024 年第 1 周周一 -> " + ymd(weekCal) + "，weekYear=" + weekCal.getWeekYear());
// => 支持周日期: 2024 年第 1 周周一 -> 2024-1-1，weekYear=2024
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.GregorianCalendar#isWeekDateSupported}}

## 参见

- {{Jref java.util.GregorianCalendar#getWeekYear}} —— 取日期所属的周年份
- {{Jref java.util.GregorianCalendar#getWeeksInWeekYear}} —— 取该周年的周数
- {{Jref java.util.GregorianCalendar#setWeekDate}} —— 用周日期设置日历
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员
