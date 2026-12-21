---
title: getActualMaximum()
compat: java.util.GregorianCalendar#getActualMaximum
---

# getActualMaximum()

```java
public int getActualMaximum(int field)
```

## 描述

`GregorianCalendar` 的 **`getActualMaximum`** 返回指定日历字段在当前日历时间值下**可能的最大值**。它会结合当前时间值以及 `getFirstDayOfWeek`、`getMinimalDaysInFirstWeek`、`getGregorianChange`、`getTimeZone` 的设置来计算，而不是只给理论上的固定上限。

例如当前日期是 2004 年 2 月 1 日时，`DAY_OF_MONTH` 的实际最大值是 29（2004 年是闰年）；如果是 2005 年 2 月 1 日则是 28。需要注意：`WEEK_OF_YEAR` 的最大值是按 `YEAR`（日历年）而不是按 week year 计算的，要取得当前 week year 的周数请使用 `getWeeksInWeekYear()`。对于 `ERA`、`DAY_OF_WEEK`、`HOUR`、`AM_PM`、`HOUR_OF_DAY`、`MINUTE`、`SECOND`、`MILLISECOND`、`ZONE_OFFSET`、`DST_OFFSET` 这些固定范围的字段，结果与 `getMaximum(field)` 相同。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段，例如 <code>Calendar.DAY_OF_MONTH</code>、<code>Calendar.MONTH</code>。</dd>
</dl>

## 返回值

返回当前 `GregorianCalendar` 时间值下给定字段的实际最大值，类型为 `int`。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getActualMaximum-basic -->
```java
GregorianCalendar maxCal = utc();
maxCal.set(2004, Calendar.FEBRUARY, 1);
System.out.println("2004 年 2 月 DAY_OF_MONTH 实际上限 -> " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH));
// => 2004 年 2 月 DAY_OF_MONTH 实际上限 -> 29
maxCal.clear();
maxCal.set(2005, Calendar.FEBRUARY, 1);
System.out.println("2005 年 2 月 DAY_OF_MONTH 实际上限 -> " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH));
// => 2005 年 2 月 DAY_OF_MONTH 实际上限 -> 28
System.out.println("MONTH 实际上限 -> " + maxCal.getActualMaximum(Calendar.MONTH));
// => MONTH 实际上限 -> 11
```
<!-- /doctest -->

同样是 2 月的 `DAY_OF_MONTH`，闰年 2004 年的实际上限是 29，平年 2005 年是 28；`MONTH` 的实际上限是 11（月份从 0 开始）。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getActualMaximum}}

## 参见

- {{Jref java.util.GregorianCalendar#getActualMinimum}}：给定时间值下的实际最小值
- {{Jref java.util.GregorianCalendar#getMaximum}}：字段理论上的最大值
- {{Jref java.util.GregorianCalendar#getLeastMaximum}}：所有时间下实际最大值的下界
- {{Jref java.util.GregorianCalendar#getWeeksInWeekYear}}：按 week year 计算的周数
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
