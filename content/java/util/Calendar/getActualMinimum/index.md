---
title: getActualMinimum()
compat: java.util.Calendar#getActualMinimum
---

# getActualMinimum()

```java
public int getActualMinimum(int field)
```

## 描述

返回在日历当前时间值下，指定日历字段可能的最小值。它按具体日期和日历系统计算，而不是只返回理论下界 {{Jref java.util.Calendar#getMinimum}}；对公历来说多数字段的实际上限与理论下限相同，但某些非公历系统的字段（例如不同年份的月份编号或闰月）会随当前时间值变化。默认实现使用迭代算法求出结果，子类如果有更高效的实现应当覆写，很多情况下直接返回 `getMinimum(field)` 即可。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段编号，例如 <code>Calendar.DAY_OF_MONTH</code>、<code>Calendar.MONTH</code>。</dd>
</dl>

## 返回值

返回本 `Calendar` 当前时间值下给定日历字段的实际最小值，类型为 `int`。结果不小于 {{Jref java.util.Calendar#getMinimum}} 的返回值。字段编号越界时抛出 `ArrayIndexOutOfBoundsException`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getActualMinimum-basic -->
```java
Calendar minCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
minCal.clear();
minCal.set(2024, Calendar.JUNE, 1);
System.out.println("DAY_OF_MONTH 实际最小值 = " + minCal.getActualMinimum(Calendar.DAY_OF_MONTH));
// => DAY_OF_MONTH 实际最小值 = 1
System.out.println("MONTH 实际最小值 = " + minCal.getActualMinimum(Calendar.MONTH));
// => MONTH 实际最小值 = 0
System.out.println("getMinimum(DAY_OF_MONTH) = " + minCal.getMinimum(Calendar.DAY_OF_MONTH));
// => getMinimum(DAY_OF_MONTH) = 1
try {
    minCal.getActualMinimum(-1);
} catch (RuntimeException e) {
    System.out.println("非法字段 -> " + e.getClass().getSimpleName());
// => 非法字段 -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getActualMinimum}}

## 参见

- {{Jref java.util.Calendar#getMinimum}}：字段的理论最小值
- {{Jref java.util.Calendar#getActualMaximum}}：字段在当前时间值下的实际最大值
- {{Jref java.util.Calendar#getGreatestMinimum}}：字段在所有时间下的最小值上界
- {{Jref java.util.Calendar#getMaximum}}：字段的理论最大值
- {{Jref java.util.Calendar#getLeastMaximum}}：字段在所有时间下的最大值下界
- [`Calendar`](../index.md)：这个类型的全部成员
