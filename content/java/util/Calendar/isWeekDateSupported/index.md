---
title: isWeekDateSupported()
compat: java.util.Calendar#isWeekDateSupported
---

# isWeekDateSupported()

```java
public boolean isWeekDateSupported()
```

## 描述

`Calendar` 的 **`isWeekDateSupported()`** 方法返回当前日历实现是否支持以周为基础的日期表示（week year、week of year、day of week 这一套字段）。

`Calendar` 基类中的默认实现固定返回 `false`；支持周历的子类（例如 `GregorianCalendar`）会覆写它并返回 `true`。调用 {{Jref java.util.Calendar#setWeekDate}}、{{Jref java.util.Calendar#getWeekYear}} 或 {{Jref java.util.Calendar#getWeeksInWeekYear}} 之前，可以先用这个方法确认当前实现是否支持周历。

## 返回值

返回 `boolean`：该 `Calendar` 支持周历日期时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#isWeekDateSupported-basic -->
```java
Calendar gregorian = utc();
System.out.println("GregorianCalendar.isWeekDateSupported() -> " + gregorian.isWeekDateSupported());
// => GregorianCalendar.isWeekDateSupported() -> true
MinimalCalendar minimal = new MinimalCalendar();
System.out.println("未覆写该方法的 Calendar 子类 -> " + minimal.isWeekDateSupported());
// => 未覆写该方法的 Calendar 子类 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#isWeekDateSupported}}

## 参见

- {{Jref java.util.Calendar#setWeekDate}} —— 设置周历日期
- {{Jref java.util.Calendar#getWeekYear}} —— 读取周历年份
- {{Jref java.util.Calendar#getWeeksInWeekYear}} —— 读取周历年的周数
- [`Calendar`](../index.md) —— 这个类型的全部成员
