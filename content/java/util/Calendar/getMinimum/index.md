---
title: getMinimum()
compat: java.util.Calendar#getMinimum
---

# getMinimum()

```java
public abstract int getMinimum(int field)
```

## 描述

返回本 `Calendar` 实例中给定日历字段的理论最小值：它是任何可能的时间值下 {{Jref java.util.Calendar#get}} 方法能返回的最小值。该值与日历系统的参数有关，是固定下界，不随当前日期变化；某个日期下的实际下限要用 {{Jref java.util.Calendar#getActualMinimum}} 查询。例如公历中 `DAY_OF_MONTH` 的最小值是 1，`MONTH` 是 0，`HOUR_OF_DAY` 是 0。本方法是抽象方法，由具体的日历子类实现。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段编号，例如 <code>Calendar.DAY_OF_MONTH</code>、<code>Calendar.MONTH</code>。</dd>
</dl>

## 返回值

返回给定日历字段的理论最小值，类型为 `int`。字段编号越界时抛出 `ArrayIndexOutOfBoundsException`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getMinimum-basic -->
```java
Calendar minBoundCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
System.out.println("DAY_OF_MONTH minimum = " + minBoundCal.getMinimum(Calendar.DAY_OF_MONTH));
// => DAY_OF_MONTH minimum = 1
System.out.println("DAY_OF_YEAR minimum = " + minBoundCal.getMinimum(Calendar.DAY_OF_YEAR));
// => DAY_OF_YEAR minimum = 1
System.out.println("WEEK_OF_YEAR minimum = " + minBoundCal.getMinimum(Calendar.WEEK_OF_YEAR));
// => WEEK_OF_YEAR minimum = 1
System.out.println("MONTH minimum = " + minBoundCal.getMinimum(Calendar.MONTH));
// => MONTH minimum = 0
System.out.println("HOUR_OF_DAY minimum = " + minBoundCal.getMinimum(Calendar.HOUR_OF_DAY));
// => HOUR_OF_DAY minimum = 0
try {
    minBoundCal.getMinimum(-1);
} catch (RuntimeException e) {
    System.out.println("非法字段 -> " + e.getClass().getSimpleName());
// => 非法字段 -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getMinimum}}

## 参见

- {{Jref java.util.Calendar#getMaximum}}：字段的理论最大值
- {{Jref java.util.Calendar#getActualMinimum}}：字段在当前时间值下的实际最小值
- {{Jref java.util.Calendar#getGreatestMinimum}}：字段在所有时间下的最小值上界
- {{Jref java.util.Calendar#getLeastMaximum}}：字段在所有时间下的最大值下界
- [`Calendar`](../index.md)：这个类型的全部成员
