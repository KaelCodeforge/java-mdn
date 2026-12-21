---
title: getGreatestMinimum()
compat: java.util.GregorianCalendar#getGreatestMinimum
---

# getGreatestMinimum()

```java
public int getGreatestMinimum(int field)
```

## 描述

`GregorianCalendar` 的 **`getGreatestMinimum`** 返回该日历系统中指定字段**最高可能的最小值**：也就是在所有可能的时间值上调用 `getActualMinimum(field)` 能得到的结果里的最大值，计算时会考虑 `getFirstDayOfWeek`、`getMinimalDaysInFirstWeek`、`getGregorianChange` 和 `getTimeZone` 的当前设置。

对大多数字段来说，它等于 `getMinimum(field)`；当一个字段的最小值会随时间（例如改历日期造成的日期跳跃）变化时，它给出这些最小值中的上界。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要查询的日历字段。</dd>
</dl>

## 返回值

返回给定日历字段的最高最小可能值，类型为 `int`。对于大多数字段与 `getMinimum(field)` 相同。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getGreatestMinimum-basic -->
```java
GregorianCalendar greatestCal = utc();
System.out.println("DAY_OF_MONTH getGreatestMinimum -> " + greatestCal.getGreatestMinimum(Calendar.DAY_OF_MONTH)
        + "，getMinimum -> " + greatestCal.getMinimum(Calendar.DAY_OF_MONTH));
// => DAY_OF_MONTH getGreatestMinimum -> 1，getMinimum -> 1
System.out.println("MONTH getGreatestMinimum -> " + greatestCal.getGreatestMinimum(Calendar.MONTH)
        + "，getMinimum -> " + greatestCal.getMinimum(Calendar.MONTH));
// => MONTH getGreatestMinimum -> 0，getMinimum -> 0
```
<!-- /doctest -->

对 `DAY_OF_MONTH` 和 `MONTH`，示例中 `getGreatestMinimum` 与 `getMinimum` 给出的值一致。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getGreatestMinimum}}

## 参见

- {{Jref java.util.GregorianCalendar#getMinimum}}：字段的理论最小值
- {{Jref java.util.GregorianCalendar#getActualMinimum}}：指定时间值下的实际最小值
- {{Jref java.util.GregorianCalendar#getLeastMaximum}}：所有时间下实际最大值的下界
- {{Jref java.util.GregorianCalendar#getMaximum}}：字段的理论最大值
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
