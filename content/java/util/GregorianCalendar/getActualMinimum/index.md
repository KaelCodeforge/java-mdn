---
title: getActualMinimum()
compat: java.util.GregorianCalendar#getActualMinimum
---

# getActualMinimum()

```java
public int getActualMinimum(int field)
```

## 描述

`GregorianCalendar` 的 **`getActualMinimum`** 返回指定日历字段在当前日历时间值下**可能的最小值**。它会结合当前时间值以及 `getFirstDayOfWeek`、`getMinimalDaysInFirstWeek`、`getGregorianChange`、`getTimeZone` 的设置来计算。

大多数情况下结果与 `getMinimum(field)` 相同；特殊之处出现在**改历当月**：改历日期会把一段日历日期“跳过”，使当月实际存在的最早一天不再是 1 号。例如改历日期是 1970 年 1 月 10 日、当前日期是 1970 年 1 月 20 日时，`DAY_OF_MONTH` 的实际最小值是 10，因为改历后 1 月 10 日的前一天跳到了儒略历的 1969 年 12 月，中间那段日期不存在。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段。</dd>
</dl>

## 返回值

返回当前 `GregorianCalendar` 时间值下给定字段的实际最小值，类型为 `int`。除处于改历当月的 `DAY_OF_MONTH` 外，均返回 `getMinimum(field)` 的值。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getActualMinimum-basic -->
```java
GregorianCalendar minRef = utc();
minRef.set(1970, Calendar.JANUARY, 10, 0, 0, 0);
Date cutover = minRef.getTime();
GregorianCalendar minCal = utc();
minCal.setGregorianChange(cutover);
minCal.set(1970, Calendar.JANUARY, 20, 0, 0, 0);
System.out.println("改历当月 DAY_OF_MONTH 实际最小值 -> " + minCal.getActualMinimum(Calendar.DAY_OF_MONTH));
// => 改历当月 DAY_OF_MONTH 实际最小值 -> 10
System.out.println("getMinimum(DAY_OF_MONTH) -> " + minCal.getMinimum(Calendar.DAY_OF_MONTH));
// => getMinimum(DAY_OF_MONTH) -> 1
```
<!-- /doctest -->

把改历日期设为 1970 年 1 月 10 日、当前日期设为 1970 年 1 月 20 日后，`getActualMinimum(DAY_OF_MONTH)` 得到 10；而理论下界 `getMinimum(DAY_OF_MONTH)` 仍是 1。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getActualMinimum}}

## 参见

- {{Jref java.util.GregorianCalendar#getActualMaximum}}：给定时间值下的实际最大值
- {{Jref java.util.GregorianCalendar#getMinimum}}：字段理论上的最小值
- {{Jref java.util.GregorianCalendar#getGreatestMinimum}}：所有时间下实际最小值的上界
- {{Jref java.util.GregorianCalendar#setGregorianChange}}：修改改历日期
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
