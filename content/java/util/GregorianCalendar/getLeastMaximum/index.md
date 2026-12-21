---
title: getLeastMaximum()
compat: java.util.GregorianCalendar#getLeastMaximum
---

# getLeastMaximum()

```java
public int getLeastMaximum(int field)
```

## 描述

`GregorianCalendar` 的 **`getLeastMaximum`** 返回指定日历字段**最低可能的最大值**：即在所有可能的时间值上调用 `getActualMaximum(field)` 能得到的结果里的最小值，计算时会考虑 `getFirstDayOfWeek`、`getMinimalDaysInFirstWeek`、`getGregorianChange` 和 `getTimeZone` 的当前设置。

它对应的另一边是 `getGreatestMinimum`。由于改历日期的影响，部分字段的返回值可能比通常的理论值更小，例如 `WEEK_OF_YEAR` 的结果是按全部可能的改历情况取的最小值。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段。</dd>
</dl>

## 返回值

返回给定日历字段在所有时间下实际最大值的最小值，类型为 `int`。它不会大于 `getActualMaximum(field)` 和 `getMaximum(field)`。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getLeastMaximum-basic -->
```java
GregorianCalendar leastCal = utc();
leastCal.set(2024, Calendar.FEBRUARY, 1);
System.out.println("DAY_OF_MONTH getLeastMaximum -> " + leastCal.getLeastMaximum(Calendar.DAY_OF_MONTH)
        + "，当前 getActualMaximum -> " + leastCal.getActualMaximum(Calendar.DAY_OF_MONTH));
// => DAY_OF_MONTH getLeastMaximum -> 28，当前 getActualMaximum -> 29
System.out.println("MONTH getLeastMaximum -> " + leastCal.getLeastMaximum(Calendar.MONTH));
// => MONTH getLeastMaximum -> 11
System.out.println("WEEK_OF_YEAR getLeastMaximum -> " + leastCal.getLeastMaximum(Calendar.WEEK_OF_YEAR));
// => WEEK_OF_YEAR getLeastMaximum -> 50
```
<!-- /doctest -->

`DAY_OF_MONTH` 的 `getLeastMaximum` 是 28，而 2024 年 2 月 1 日的实际最大值为 29；`MONTH` 的 `getLeastMaximum` 为 11，`WEEK_OF_YEAR` 的 `getLeastMaximum` 为 50。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getLeastMaximum}}

## 参见

- {{Jref java.util.GregorianCalendar#getMaximum}}：字段理论上的最大值
- {{Jref java.util.GregorianCalendar#getActualMaximum}}：指定时间值下的实际最大值
- {{Jref java.util.GregorianCalendar#getGreatestMinimum}}：所有时间下实际最小值的上界
- {{Jref java.util.GregorianCalendar#getMinimum}}：字段理论上的最小值
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
