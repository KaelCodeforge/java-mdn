---
title: DATE
compat: java.util.Calendar#DATE
---

# DATE

```java
public static final int DATE
```

## 描述

用于 `get` 和 `set` 的字段编号，表示一月中的第几天。它是 `DAY_OF_MONTH` 的同义词，每月的第一天取值为 `1`。

## 字段值

类型 `int`，`final` 常量，值 `5`，是传给 `get` / `set` 的字段编号。它与 `DAY_OF_MONTH` 的数值相同，两个名字完全等价，可互换使用；不要和月份字段 `MONTH` 混淆。

这个字段的取值是 `1` 到当月的天数。在宽松模式下，超出范围的值会被归一化（例如 4 月 31 日会进位到 5 月 1 日）；在非宽松模式下，越界值会在计算时间时抛异常。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#date-basic -->
```java
Calendar calDate = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calDate.clear();
calDate.set(2024, Calendar.JUNE, 15);
System.out.println("DATE = " + Calendar.DATE + "，DAY_OF_MONTH = " + Calendar.DAY_OF_MONTH);
// => DATE = 5，DAY_OF_MONTH = 5
System.out.println("DATE == DAY_OF_MONTH -> " + (Calendar.DATE == Calendar.DAY_OF_MONTH));
// => DATE == DAY_OF_MONTH -> true
System.out.println("2024-06-15 的 DATE = " + calDate.get(Calendar.DATE));
// => 2024-06-15 的 DATE = 15
calDate.set(Calendar.DATE, 20);
System.out.println("set(DATE, 20) 后 DATE = " + calDate.get(Calendar.DATE) + "，DAY_OF_MONTH = " + calDate.get(Calendar.DAY_OF_MONTH));
// => set(DATE, 20) 后 DATE = 20，DAY_OF_MONTH = 20
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#DATE}}

## 参见

- {{Jref java.util.Calendar#DAY_OF_MONTH}}：与本常量等价的名字
- {{Jref java.util.Calendar#MONTH}}：月份字段
- {{Jref java.util.Calendar#DAY_OF_YEAR}}：一年中的第几天
- {{Jref java.util.Calendar#get}}：读取 `DATE` 字段
- {{Jref java.util.Calendar#set}}：设置 `DATE` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
