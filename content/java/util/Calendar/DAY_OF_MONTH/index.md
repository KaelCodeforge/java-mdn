---
title: DAY_OF_MONTH
compat: java.util.Calendar#DAY_OF_MONTH
---

# DAY_OF_MONTH

```java
public static final int DAY_OF_MONTH
```

## 描述

用于 `get` 和 `set` 的字段编号，表示一月中的第几天。它是 `DATE` 的同义词，每月的第一天取值为 `1`。

## 字段值

类型 `int`，`final` 常量，值 `5`，是传给 `get` / `set` 的字段编号；与 `DATE` 数值相同、完全等价。

这个字段的取值从 `1` 到当月的天数（可用 `getActualMaximum(DAY_OF_MONTH)` 查当月上限）。公历里各月天数不同，二月还要看是否闰年；在宽松模式下越界值会归一化到下个月（例如 4 月 31 日解析为 5 月 1 日），在非宽松模式下会在计算时间时抛异常。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#day_of_month-basic -->
```java
Calendar calDom = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calDom.clear();
calDom.set(2024, Calendar.JUNE, 15);
System.out.println("DAY_OF_MONTH = " + Calendar.DAY_OF_MONTH);
// => DAY_OF_MONTH = 5
System.out.println("2024-06-15 的 DAY_OF_MONTH = " + calDom.get(Calendar.DAY_OF_MONTH));
// => 2024-06-15 的 DAY_OF_MONTH = 15
System.out.println("2024 年 6 月最大 DAY_OF_MONTH = " + calDom.getActualMaximum(Calendar.DAY_OF_MONTH));
// => 2024 年 6 月最大 DAY_OF_MONTH = 30
calDom.set(2024, Calendar.APRIL, 31);
System.out.println("宽松模式下 4 月 31 日解析为 " + calDom.get(Calendar.YEAR) + "-" + (calDom.get(Calendar.MONTH) + 1) + "-" + calDom.get(Calendar.DAY_OF_MONTH));
// => 宽松模式下 4 月 31 日解析为 2024-5-1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#DAY_OF_MONTH}}

## 参见

- {{Jref java.util.Calendar#DATE}}：与本常量等价的名字
- {{Jref java.util.Calendar#MONTH}}：月份字段
- {{Jref java.util.Calendar#getActualMaximum}}：查询当月最大天数
- {{Jref java.util.Calendar#get}}：读取 `DAY_OF_MONTH` 字段
- {{Jref java.util.Calendar#set}}：设置 `DAY_OF_MONTH` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
