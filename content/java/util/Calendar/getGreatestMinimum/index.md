---
title: getGreatestMinimum()
compat: java.util.Calendar#getGreatestMinimum
---

# getGreatestMinimum()

```java
public abstract int getGreatestMinimum(int field)
```

## 描述

返回给定日历字段的「最大最小值」：对所有可能的时间值调用 {{Jref java.util.Calendar#getActualMinimum}} 所能得到的最大值。它表示字段最小值的上界，与 {{Jref java.util.Calendar#getMinimum}}、{{Jref java.util.Calendar#getLeastMaximum}}、{{Jref java.util.Calendar#getMaximum}} 一起描述日历字段的取值范围。具体取值取决于日历系统的参数，例如公历的 `DAY_OF_MONTH` 最小值为 1，所以最大最小值也是 1。本方法是抽象方法，由具体的日历子类实现。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段编号，例如 <code>Calendar.DAY_OF_MONTH</code>、<code>Calendar.MONTH</code>。</dd>
</dl>

## 返回值

返回给定日历字段在所有可能时间值下实际最小值的最大值，类型为 `int`。字段编号越界时抛出 `ArrayIndexOutOfBoundsException`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getGreatestMinimum-basic -->
```java
Calendar greatestMinCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
System.out.println("DAY_OF_MONTH greatestMinimum = " + greatestMinCal.getGreatestMinimum(Calendar.DAY_OF_MONTH));
// => DAY_OF_MONTH greatestMinimum = 1
System.out.println("DAY_OF_YEAR greatestMinimum = " + greatestMinCal.getGreatestMinimum(Calendar.DAY_OF_YEAR));
// => DAY_OF_YEAR greatestMinimum = 1
System.out.println("WEEK_OF_YEAR greatestMinimum = " + greatestMinCal.getGreatestMinimum(Calendar.WEEK_OF_YEAR));
// => WEEK_OF_YEAR greatestMinimum = 1
System.out.println("MONTH greatestMinimum = " + greatestMinCal.getGreatestMinimum(Calendar.MONTH));
// => MONTH greatestMinimum = 0
try {
    greatestMinCal.getGreatestMinimum(-1);
} catch (RuntimeException e) {
    System.out.println("非法字段 -> " + e.getClass().getSimpleName());
// => 非法字段 -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getGreatestMinimum}}

## 参见

- {{Jref java.util.Calendar#getMinimum}}：字段的理论最小值
- {{Jref java.util.Calendar#getActualMinimum}}：字段在当前时间值下的实际最小值
- {{Jref java.util.Calendar#getMaximum}}：字段的理论最大值
- {{Jref java.util.Calendar#getLeastMaximum}}：字段在所有时间下的最大值下界
- [`Calendar`](../index.md)：这个类型的全部成员
