---
title: getWeeksInWeekYear()
compat: java.util.Calendar#getWeeksInWeekYear
---

# getWeeksInWeekYear()

```java
public int getWeeksInWeekYear()
```

## 描述

返回本 `Calendar` 所表示的周纪年（见 {{Jref java.util.Calendar#getWeekYear}}）中包含的周数，由周规则决定为 52 或 53。默认实现抛出 `UnsupportedOperationException`；支持周日期编号的子类（如 `GregorianCalendar`）会覆写本方法。

## 返回值

返回本 `Calendar` 当前周纪年的周数，类型为 `int`（通常为 52 或 53）。只有 {{Jref java.util.Calendar#isWeekDateSupported}} 返回 `true` 的日历才能调用。

## 异常

| 情况 | 异常类型 |
|---|---|
| 本 `Calendar` 不支持周纪年编号（默认实现） | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getWeeksInWeekYear-basic -->
```java
Calendar weeksCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
weeksCal.clear();
weeksCal.set(2020, Calendar.JUNE, 15);
weeksCal.setFirstDayOfWeek(Calendar.MONDAY);
weeksCal.setMinimalDaysInFirstWeek(4);
System.out.println("ISO 2020 年的周数 = " + weeksCal.getWeeksInWeekYear());
// => ISO 2020 年的周数 = 53
weeksCal.clear();
weeksCal.set(2021, Calendar.JUNE, 15);
System.out.println("ISO 2021 年的周数 = " + weeksCal.getWeeksInWeekYear());
// => ISO 2021 年的周数 = 52
class PlainCalendar2 extends Calendar {
    protected void computeTime() {}
    protected void computeFields() {}
    public void add(int field, int amount) {}
    public void roll(int field, boolean up) {}
    public int getMinimum(int field) { return 0; }
    public int getMaximum(int field) { return 0; }
    public int getGreatestMinimum(int field) { return 0; }
    public int getLeastMaximum(int field) { return 0; }
}
Calendar plain2 = new PlainCalendar2();
try {
    plain2.getWeeksInWeekYear();
} catch (UnsupportedOperationException e) {
    System.out.println("不支持周纪年 -> " + e.getClass().getSimpleName());
// => 不支持周纪年 -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getWeeksInWeekYear}}

## 参见

- {{Jref java.util.Calendar#getWeekYear}}：当前周纪年
- {{Jref java.util.Calendar#getActualMaximum}}：`WEEK_OF_YEAR` 的实际最大值
- {{Jref java.util.Calendar#isWeekDateSupported}}：本日历是否支持周日期
- {{Jref java.util.Calendar#WEEK_OF_YEAR}}：一年中的周字段
- [`Calendar`](../index.md)：这个类型的全部成员
