---
title: getMaximum()
compat: java.util.Calendar#getMaximum
---

# getMaximum()

```java
public abstract int getMaximum(int field)
```

## 描述

返回本 `Calendar` 实例中给定日历字段的理论最大值：它是任何可能的时间值下 {{Jref java.util.Calendar#get}} 方法能返回的最大值。该值与日历系统的参数有关，是固定上界，不随当前日期变化；某一天期下的实际上限要用 {{Jref java.util.Calendar#getActualMaximum}} 查询。例如公历中 `DAY_OF_MONTH` 的最大值是 31，`DAY_OF_YEAR` 是 366，`WEEK_OF_YEAR` 是 53，`MONTH` 是 11。本方法是抽象方法，由具体的日历子类实现。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段编号，例如 <code>Calendar.DAY_OF_MONTH</code>、<code>Calendar.HOUR_OF_DAY</code>。</dd>
</dl>

## 返回值

返回给定日历字段的理论最大值，类型为 `int`。字段编号越界时抛出 `ArrayIndexOutOfBoundsException`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getMaximum-basic -->
```java
Calendar maxCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
System.out.println("DAY_OF_MONTH maximum = " + maxCal.getMaximum(Calendar.DAY_OF_MONTH));
// => DAY_OF_MONTH maximum = 31
System.out.println("DAY_OF_YEAR maximum = " + maxCal.getMaximum(Calendar.DAY_OF_YEAR));
// => DAY_OF_YEAR maximum = 366
System.out.println("WEEK_OF_YEAR maximum = " + maxCal.getMaximum(Calendar.WEEK_OF_YEAR));
// => WEEK_OF_YEAR maximum = 53
System.out.println("MONTH maximum = " + maxCal.getMaximum(Calendar.MONTH));
// => MONTH maximum = 11
System.out.println("HOUR_OF_DAY maximum = " + maxCal.getMaximum(Calendar.HOUR_OF_DAY));
// => HOUR_OF_DAY maximum = 23
try {
    maxCal.getMaximum(-1);
} catch (RuntimeException e) {
    System.out.println("非法字段 -> " + e.getClass().getSimpleName());
// => 非法字段 -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getMaximum}}

## 参见

- {{Jref java.util.Calendar#getMinimum}}：字段的理论最小值
- {{Jref java.util.Calendar#getActualMaximum}}：字段在当前时间值下的实际最大值
- {{Jref java.util.Calendar#getGreatestMinimum}}：字段在所有时间下的最小值上界
- {{Jref java.util.Calendar#getLeastMaximum}}：字段在所有时间下的最大值下界
- [`Calendar`](../index.md)：这个类型的全部成员
