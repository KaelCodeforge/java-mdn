---
title: getMinimalDaysInFirstWeek()
compat: java.util.Calendar#getMinimalDaysInFirstWeek
---

# getMinimalDaysInFirstWeek()

```java
public int getMinimalDaysInFirstWeek()
```

## 描述

获取一年第一周最少需要包含多少天。例如，如果第一周定义为包含一年第一个月第一天的那个星期，本方法返回 1；如果要求第一周必须是完整的一周，本方法返回 7。该值由地区数据决定，也可以通过 {{Jref java.util.Calendar#setMinimalDaysInFirstWeek}} 修改；它与 {{Jref java.util.Calendar#getFirstDayOfWeek}} 一起决定周字段（如 {{Jref java.util.Calendar#WEEK_OF_YEAR}}）的编号规则。

## 返回值

返回一年第一周最少需要的天数，类型为 `int`，取值范围为 1 到 7。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getMinimalDaysInFirstWeek-basic -->
```java
Calendar minimalCal = Calendar.getInstance(Locale.US);
System.out.println("US 首周最少天数 = " + minimalCal.getMinimalDaysInFirstWeek());
// => US 首周最少天数 = 1
Calendar isoCal = Calendar.getInstance(Locale.FRANCE);
System.out.println("France 首周最少天数 = " + isoCal.getMinimalDaysInFirstWeek());
// => France 首周最少天数 = 4
minimalCal.setMinimalDaysInFirstWeek(4);
System.out.println("setMinimalDaysInFirstWeek(4) 后 = " + minimalCal.getMinimalDaysInFirstWeek());
// => setMinimalDaysInFirstWeek(4) 后 = 4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getMinimalDaysInFirstWeek}}

## 参见

- {{Jref java.util.Calendar#setMinimalDaysInFirstWeek}}：设置首周最少天数
- {{Jref java.util.Calendar#getFirstDayOfWeek}}：一周的第一天
- {{Jref java.util.Calendar#WEEK_OF_YEAR}}：一年中的周字段
- [`Calendar`](../index.md)：这个类型的全部成员
