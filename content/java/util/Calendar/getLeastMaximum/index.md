---
title: getLeastMaximum()
compat: java.util.Calendar#getLeastMaximum
---

# getLeastMaximum()

```java
public abstract int getLeastMaximum(int field)
```

## 描述

返回给定日历字段的「最小最大值」：对所有可能的时间值调用 {{Jref java.util.Calendar#getActualMaximum}} 所能得到的最小值。它表示字段最大值的下界。例如公历的 `DAY_OF_MONTH` 返回 28，因为平年二月的 28 日是公历最短月份的最后一天，也就是实际最大值可能出现的最小值。具体取值取决于日历系统的参数，本方法是抽象方法，由具体的日历子类实现。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段编号，例如 <code>Calendar.DAY_OF_MONTH</code>、<code>Calendar.DAY_OF_YEAR</code>。</dd>
</dl>

## 返回值

返回给定日历字段在所有可能时间值下实际最大值的最小值，类型为 `int`。字段编号越界时抛出 `ArrayIndexOutOfBoundsException`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getLeastMaximum-basic -->
```java
Calendar leastMaxCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
System.out.println("DAY_OF_MONTH leastMaximum = " + leastMaxCal.getLeastMaximum(Calendar.DAY_OF_MONTH));
// => DAY_OF_MONTH leastMaximum = 28
System.out.println("DAY_OF_YEAR leastMaximum = " + leastMaxCal.getLeastMaximum(Calendar.DAY_OF_YEAR));
// => DAY_OF_YEAR leastMaximum = 355
System.out.println("WEEK_OF_YEAR leastMaximum = " + leastMaxCal.getLeastMaximum(Calendar.WEEK_OF_YEAR));
// => WEEK_OF_YEAR leastMaximum = 50
System.out.println("MONTH leastMaximum = " + leastMaxCal.getLeastMaximum(Calendar.MONTH));
// => MONTH leastMaximum = 11
leastMaxCal.clear();
leastMaxCal.set(2024, Calendar.FEBRUARY, 1);
System.out.println("2024-02 的 DAY_OF_MONTH 实际最大值 = " + leastMaxCal.getActualMaximum(Calendar.DAY_OF_MONTH));
// => 2024-02 的 DAY_OF_MONTH 实际最大值 = 29
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getLeastMaximum}}

## 参见

- {{Jref java.util.Calendar#getMaximum}}：字段的理论最大值
- {{Jref java.util.Calendar#getActualMaximum}}：字段在当前时间值下的实际最大值
- {{Jref java.util.Calendar#getGreatestMinimum}}：字段在所有时间下的最小值上界
- {{Jref java.util.Calendar#getMinimum}}：字段的理论最小值
- [`Calendar`](../index.md)：这个类型的全部成员
