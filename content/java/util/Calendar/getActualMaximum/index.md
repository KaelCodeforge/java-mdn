---
title: getActualMaximum()
compat: java.util.Calendar#getActualMaximum
---

# getActualMaximum()

```java
public int getActualMaximum(int field)
```

## 描述

返回在日历当前时间值下，指定日历字段可能的最大值。它按具体日期计算，而不是只返回固定的理论上限，例如 `DAY_OF_MONTH` 的实际上限会随月份和年份在 28、29、30、31 之间变化，某些非公历系统中 `MONTH` 的实际上限也可能不同。默认实现使用迭代算法求出结果，子类如果有更高效的实现应当覆写。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段编号。</dd>
</dl>

## 返回值

返回本 `Calendar` 当前时间值下给定日历字段的实际最大值，类型为 `int`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#getActualMaximum-basic -->
```java
Calendar maxCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
maxCal.clear();
maxCal.set(2024, Calendar.JUNE, 1);
System.out.println("2024 年 6 月 DAY_OF_MONTH：getActualMaximum = " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH)
        + "，getMaximum = " + maxCal.getMaximum(Calendar.DAY_OF_MONTH));
// => 2024 年 6 月 DAY_OF_MONTH：getActualMaximum = 30，getMaximum = 31
maxCal.clear();
maxCal.set(2024, Calendar.FEBRUARY, 1);
System.out.println("2024 年 2 月（闰年）DAY_OF_MONTH 实际上限 = " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH));
// => 2024 年 2 月（闰年）DAY_OF_MONTH 实际上限 = 29
maxCal.clear();
maxCal.set(2023, Calendar.FEBRUARY, 1);
System.out.println("2023 年 2 月（平年）DAY_OF_MONTH 实际上限 = " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH));
// => 2023 年 2 月（平年）DAY_OF_MONTH 实际上限 = 28
System.out.println("MONTH 的实际上限 = " + maxCal.getActualMaximum(Calendar.MONTH));
// => MONTH 的实际上限 = 11
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getActualMaximum}}

## 参见

- {{Jref java.util.Calendar#getMaximum}}：字段的理论最大值
- {{Jref java.util.Calendar#getLeastMaximum}}：字段在所有时间下的最大值下界
- {{Jref java.util.Calendar#getActualMinimum}}：字段在当前时间值下的实际最小值
- {{Jref java.util.Calendar#get}}：读取字段当前值
- [`Calendar`](../index.md)：这个类型的全部成员
