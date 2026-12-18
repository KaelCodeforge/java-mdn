---
title: getWeekYear()
compat: java.util.GregorianCalendar#getWeekYear
---

# getWeekYear()

```java
public int getWeekYear()
```

## 描述

`GregorianCalendar` 的 **`getWeekYear`** 返回当前日历表示的 **week year**（周所属年份）。

week year 与 `WEEK_OF_YEAR` 周期同步：一年中第 1 周到最大周数之间的每一周都属于同一个 week year，因此 week year 的起止日期与日历年 `YEAR` 可能相差一年。计算前会先调用 `Calendar.complete()`。

例如 1998 年 1 月 1 日是星期四：如果一周第一天是 `MONDAY`、一周最少天数是 4（ISO 8601 兼容设置），1998 年的第 1 周从 1997 年 12 月 29 日开始，到 1998 年 1 月 4 日结束，所以 1997 年最后三天（12 月 29 日至 31 日）的 week year 也是 1998；如果一周第一天是 `SUNDAY`，则 1998 年 1 月 1 日至 3 日属于 1997 年的第 53 周，它们的 week year 是 1997。

## 返回值

返回当前日历表示的 week year，类型为 `int`。如果 `ERA` 字段为 `BC`，年份用 0 或负数表示：BC 1 对应 0，BC 2 对应 -1，BC 3 对应 -2，以此类推。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 非宽松模式下任一日历字段无效 | `IllegalArgumentException` |

## 示例

**周定义对 week year 的影响**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getWeekYear-basic -->
```java
GregorianCalendar weekCal = utc();
weekCal.setFirstDayOfWeek(Calendar.MONDAY);
weekCal.setMinimalDaysInFirstWeek(4);
weekCal.set(1997, Calendar.DECEMBER, 29);
System.out.println("ISO 兼容设置，1997-12-29 -> YEAR=" + weekCal.get(Calendar.YEAR) + "，week year="
        + weekCal.getWeekYear());
// => ISO 兼容设置，1997-12-29 -> YEAR=1997，week year=1998
weekCal.setFirstDayOfWeek(Calendar.SUNDAY);
weekCal.setMinimalDaysInFirstWeek(4);
weekCal.clear();
weekCal.set(1998, Calendar.JANUARY, 1);
System.out.println("周日起始，1998-01-01 -> YEAR=" + weekCal.get(Calendar.YEAR) + "，week year="
        + weekCal.getWeekYear());
// => 周日起始，1998-01-01 -> YEAR=1998，week year=1997
```
<!-- /doctest -->

同样是跨年附近的日期：ISO 兼容设置下 1997-12-29 的 week year 是 1998，而一周从星期日开始时 1998-01-01 的 week year 是 1997。

**非宽松模式下的无效字段**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getWeekYear-invalid -->
```java
GregorianCalendar invalidWeek = utc();
invalidWeek.setLenient(false);
invalidWeek.set(2024, Calendar.FEBRUARY, 30);
try {
    invalidWeek.getWeekYear();
} catch (IllegalArgumentException e) {
    System.out.println("非宽松模式非法字段 -> " + e.getClass().getName() + ": " + e.getMessage());
// => 非宽松模式非法字段 -> java.lang.IllegalArgumentException: MONTH: 1 -> 2
}
```
<!-- /doctest -->

设置为非宽松模式后填入不存在的日期 2024 年 2 月 30 日，`getWeekYear` 抛 `IllegalArgumentException`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getWeekYear}}

## 参见

- {{Jref java.util.GregorianCalendar#getWeeksInWeekYear}}：当前 week year 包含的周数
- {{Jref java.util.GregorianCalendar#isWeekDateSupported}}：是否支持周日期
- {{Jref java.util.Calendar#getFirstDayOfWeek}}：一周第一天
- {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}}：一周最少天数
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
