---
title: getMaximum()
compat: java.util.GregorianCalendar#getMaximum
---

# getMaximum()

```java
public int getMaximum(int field)
```

## 描述

`GregorianCalendar` 的 **`getMaximum`** 返回指定日历字段的**最大理论值**：也就是该日历系统下 `get` 方法对任意可能时间值能返回的最大值，计算时会考虑 `getFirstDayOfWeek`、`getMinimalDaysInFirstWeek`、`getGregorianChange` 和 `getTimeZone` 的当前设置。

它返回的是固定的上界，不随当前日期变化。例如 `DAY_OF_MONTH` 的 `getMaximum` 永远是 31，而具体月份的实际最大天数要看 `getActualMaximum`。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段。</dd>
</dl>

## 返回值

返回给定日历字段的最大值，类型为 `int`。例如 `DAY_OF_MONTH` 为 31、`DAY_OF_YEAR` 为 366、`MONTH` 为 11、`DAY_OF_WEEK` 为 7。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getMaximum-basic -->
```java
GregorianCalendar maxBound = utc();
System.out.println("DAY_OF_MONTH getMaximum -> " + maxBound.getMaximum(Calendar.DAY_OF_MONTH));
// => DAY_OF_MONTH getMaximum -> 31
System.out.println("DAY_OF_YEAR getMaximum -> " + maxBound.getMaximum(Calendar.DAY_OF_YEAR));
// => DAY_OF_YEAR getMaximum -> 366
System.out.println("MONTH getMaximum -> " + maxBound.getMaximum(Calendar.MONTH));
// => MONTH getMaximum -> 11
System.out.println("DAY_OF_WEEK getMaximum -> " + maxBound.getMaximum(Calendar.DAY_OF_WEEK));
// => DAY_OF_WEEK getMaximum -> 7
```
<!-- /doctest -->

几个常用字段的理论最大值：`DAY_OF_MONTH` 为 31，`DAY_OF_YEAR` 为 366，`MONTH` 为 11，`DAY_OF_WEEK` 为 7。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getMaximum}}

## 参见

- {{Jref java.util.GregorianCalendar#getMinimum}}：字段的理论最小值
- {{Jref java.util.GregorianCalendar#getGreatestMinimum}}：所有时间下实际最小值的上界
- {{Jref java.util.GregorianCalendar#getLeastMaximum}}：所有时间下实际最大值的下界
- {{Jref java.util.GregorianCalendar#getActualMaximum}}：指定时间值下的实际最大值
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
