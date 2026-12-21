---
title: getMinimum()
compat: java.util.GregorianCalendar#getMinimum
---

# getMinimum()

```java
public int getMinimum(int field)
```

## 描述

`GregorianCalendar` 的 **`getMinimum`** 返回指定日历字段的**最小理论值**：也就是该日历系统下 `get` 方法对任意可能时间值能返回的最小值，计算时会考虑 `getFirstDayOfWeek`、`getMinimalDaysInFirstWeek`、`getGregorianChange` 和 `getTimeZone` 的当前设置。

它返回的是固定的下界，不随当前日期变化。例如 `DAY_OF_MONTH` 的 `getMinimum` 永远是 1，而改历当月的实际最小日期要看 `getActualMinimum`。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段。</dd>
</dl>

## 返回值

返回给定日历字段的最小值，类型为 `int`。例如 `DAY_OF_MONTH` 为 1、`MONTH` 为 0、`YEAR` 为 1、`HOUR_OF_DAY` 为 0。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getMinimum-basic -->
```java
GregorianCalendar minBound = utc();
System.out.println("DAY_OF_MONTH getMinimum -> " + minBound.getMinimum(Calendar.DAY_OF_MONTH));
// => DAY_OF_MONTH getMinimum -> 1
System.out.println("MONTH getMinimum -> " + minBound.getMinimum(Calendar.MONTH));
// => MONTH getMinimum -> 0
System.out.println("YEAR getMinimum -> " + minBound.getMinimum(Calendar.YEAR));
// => YEAR getMinimum -> 1
System.out.println("HOUR_OF_DAY getMinimum -> " + minBound.getMinimum(Calendar.HOUR_OF_DAY));
// => HOUR_OF_DAY getMinimum -> 0
```
<!-- /doctest -->

几个常用字段的理论最小值：`DAY_OF_MONTH` 为 1，`MONTH` 为 0，`YEAR` 为 1，`HOUR_OF_DAY` 为 0。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getMinimum}}

## 参见

- {{Jref java.util.GregorianCalendar#getMaximum}}：字段的理论最大值
- {{Jref java.util.GregorianCalendar#getGreatestMinimum}}：所有时间下实际最小值的上界
- {{Jref java.util.GregorianCalendar#getLeastMaximum}}：所有时间下实际最大值的下界
- {{Jref java.util.GregorianCalendar#getActualMinimum}}：指定时间值下的实际最小值
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
