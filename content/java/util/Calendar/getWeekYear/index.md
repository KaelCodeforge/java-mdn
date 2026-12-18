---
title: getWeekYear()
compat: java.util.Calendar#getWeekYear
---

# getWeekYear()

```java
public int getWeekYear()
```

## 描述

返回本 `Calendar` 所表示的周纪年（week year）。周纪年与周周期同步：{{Jref java.util.Calendar#getFirstDayOfWeek}} 决定的一周首日就是周纪年的第一天，再由 {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}} 确定跨年的一周归入哪一年。因此周纪年可能与日历年不同，例如在 ISO 规则（周一为首日、首周至少 4 天）下，2021-01-01 属于 2020 周纪年。默认实现抛出 `UnsupportedOperationException`；支持周日期编号的子类（如 `GregorianCalendar`）会覆写本方法。

## 返回值

返回本 `Calendar` 的周纪年，类型为 `int`；当周纪年与日历年不同时，它可能比 `YEAR` 字段小 1 或大 1。只有 {{Jref java.util.Calendar#isWeekDateSupported}} 返回 `true` 的日历才能调用。

## 异常

| 情况 | 异常类型 |
|---|---|
| 本 `Calendar` 不支持周纪年编号（默认实现） | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getWeekYear-basic -->
```java
Calendar weekYearCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
weekYearCal.clear();
weekYearCal.set(2021, Calendar.JANUARY, 1);
weekYearCal.setFirstDayOfWeek(Calendar.SUNDAY);
weekYearCal.setMinimalDaysInFirstWeek(1);
System.out.println("US 规则 2021-01-01: weekYear = " + weekYearCal.getWeekYear()
        + ", WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));
// => US 规则 2021-01-01: weekYear = 2021, WEEK_OF_YEAR = 1
weekYearCal.setFirstDayOfWeek(Calendar.MONDAY);
weekYearCal.setMinimalDaysInFirstWeek(4);
System.out.println("ISO 规则 2021-01-01: weekYear = " + weekYearCal.getWeekYear()
        + ", WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));
// => ISO 规则 2021-01-01: weekYear = 2020, WEEK_OF_YEAR = 53
class PlainCalendar extends Calendar {
    protected void computeTime() {}
    protected void computeFields() {}
    public void add(int field, int amount) {}
    public void roll(int field, boolean up) {}
    public int getMinimum(int field) { return 0; }
    public int getMaximum(int field) { return 0; }
    public int getGreatestMinimum(int field) { return 0; }
    public int getLeastMaximum(int field) { return 0; }
}
Calendar plain = new PlainCalendar();
System.out.println("默认 isWeekDateSupported = " + plain.isWeekDateSupported());
// => 默认 isWeekDateSupported = false
try {
    plain.getWeekYear();
} catch (UnsupportedOperationException e) {
    System.out.println("不支持周纪年 -> " + e.getClass().getSimpleName());
// => 不支持周纪年 -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getWeekYear}}

## 参见

- {{Jref java.util.Calendar#getWeeksInWeekYear}}：周纪年包含的周数
- {{Jref java.util.Calendar#isWeekDateSupported}}：本日历是否支持周日期
- {{Jref java.util.Calendar#setWeekDate}}：按周纪年设置日期
- {{Jref java.util.Calendar#getFirstDayOfWeek}}：一周的第一天
- {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}}：首周最少天数
- [`Calendar`](../index.md)：这个类型的全部成员
