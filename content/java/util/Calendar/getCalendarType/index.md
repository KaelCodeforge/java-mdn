---
title: getCalendarType()
compat: java.util.Calendar#getCalendarType
---

# getCalendarType()

```java
public String getCalendarType()
```

## 描述

返回本 `Calendar` 的日历类型。日历类型由 Unicode 地区数据标记语言（LDML）规范定义，例如公历为 `"gregory"`、佛历为 `"buddhist"`。默认实现返回本实例的类名；凡是实现了 LDML 定义的日历系统的子类，都应覆写本方法返回对应的日历类型。

## 返回值

返回 LDML 定义的日历类型字符串；未覆写的默认实现返回本 `Calendar` 实例的类名。返回值不会为 `null`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getCalendarType-basic -->
```java
Calendar calendarTypeCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
System.out.println("GregorianCalendar -> " + calendarTypeCal.getCalendarType());
// => GregorianCalendar -> gregory
Calendar buddhistCal = Calendar.getInstance(Locale.forLanguageTag("th-TH-u-ca-buddhist"));
System.out.println("佛历语境 -> " + buddhistCal.getCalendarType());
// => 佛历语境 -> buddhist
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getCalendarType}}

## 参见

- {{Jref java.util.Calendar#getAvailableCalendarTypes}}：全部受支持的日历类型
- {{Jref java.util.Calendar#getInstance}}：按地区和时区获取日历实例
- [`Calendar`](../index.md)：这个类型的全部成员
