---
title: getCalendarType()
compat: java.util.GregorianCalendar#getCalendarType
---

# getCalendarType()

```java
public String getCalendarType()
```

## 描述

`GregorianCalendar` 的 **`getCalendarType`** 返回该日历系统的类型标识，始终是字符串 `"gregory"`。

它覆写 `Calendar.getCalendarType`，用于在 `Calendar.getAvailableCalendarTypes` 等按 CLDR 日历类型标识区分日历系统的场景中识别公历。

## 返回值

返回常量字符串 `"gregory"`，类型为 `String`，不会是 `null`，也不会随实例状态变化。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getCalendarType-basic -->
```java
GregorianCalendar typeCal = utc();
System.out.println("getCalendarType() -> " + typeCal.getCalendarType());
// => getCalendarType() -> gregory
System.out.println("等于 \"gregory\" -> " + "gregory".equals(typeCal.getCalendarType()));
// => 等于 "gregory" -> true
```
<!-- /doctest -->

无论日历设置了什么日期或时区，`getCalendarType()` 都返回 `"gregory"`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getCalendarType}}

## 参见

- {{Jref java.util.Calendar#getAvailableCalendarTypes}}：可用日历系统的类型标识集合
- {{Jref java.util.GregorianCalendar#from}}：按 ISO 公历规则从 `ZonedDateTime` 创建实例
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
