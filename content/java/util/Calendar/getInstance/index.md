---
title: getInstance()
compat: java.util.Calendar#getInstance
---

# getInstance()

```java
public static Calendar getInstance()
public static Calendar getInstance(java.util.Locale locale)
public static Calendar getInstance(java.util.TimeZone zone)
public static Calendar getInstance(java.util.TimeZone zone, java.util.Locale locale)
```

## 描述

获取一个 `Calendar` 实例。四个重载分别对应「时区」和「地区」两个维度：

- 无参：使用默认时区和默认 `FORMAT` 地区；
- `(Locale)`：使用默认时区和指定地区；
- `(TimeZone)`：使用指定时区和默认 `FORMAT` 地区；
- `(TimeZone, Locale)`：使用指定时区和指定地区。

返回的日历以**当前时间**初始化，日历的周数据（一周首日、首周最少天数）和默认日历类型来自所选地区。需要以指定字段构造固定日期的日历时，可以使用 `Calendar.Builder`，或取得实例后调用 `clear()` 与 `set(...)`。

## 参数

<dl class="api-list">
<dt><code>zone</code></dt>
<dd>要使用的时区；未指定的重载使用默认时区。</dd>
</dl>
<dl class="api-list">
<dt><code>locale</code></dt>
<dd>用于周数据的地区；未指定的重载使用默认 <code>FORMAT</code> 地区。</dd>
</dl>

## 返回值

返回一个基于当前时间初始化的 `Calendar` 实例，类型为 `Calendar`（具体实现类由地区和可用日历决定，通常为 `GregorianCalendar`），始终不为 `null`；每次调用都返回新的实例。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getInstance-basic -->
```java
TimeZone savedZone = TimeZone.getDefault();
Locale savedLocale = Locale.getDefault(Locale.Category.FORMAT);
try {
    TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
    Locale.setDefault(Locale.Category.FORMAT, Locale.US);
    Calendar defaultCal = Calendar.getInstance();
    System.out.println("无参重载类型 = " + defaultCal.getCalendarType());
// => 无参重载类型 = gregory
    System.out.println("无参重载时区 = " + defaultCal.getTimeZone().getID());
// => 无参重载时区 = UTC
    System.out.println("无参重载首日为 SUNDAY = " + (defaultCal.getFirstDayOfWeek() == Calendar.SUNDAY));
// => 无参重载首日为 SUNDAY = true
} finally {
    TimeZone.setDefault(savedZone);
    Locale.setDefault(Locale.Category.FORMAT, savedLocale);
}
Calendar tokyo = Calendar.getInstance(TimeZone.getTimeZone("Asia/Tokyo"), Locale.FRANCE);
System.out.println("指定时区与地区 = " + tokyo.getTimeZone().getID() + " / " + tokyo.getCalendarType());
// => 指定时区与地区 = Asia/Tokyo / gregory
System.out.println("France 首日为 MONDAY = " + (tokyo.getFirstDayOfWeek() == Calendar.MONDAY));
// => France 首日为 MONDAY = true
Calendar localeOnly = Calendar.getInstance(Locale.US);
System.out.println("仅指定地区沿用默认时区 = " + localeOnly.getTimeZone().getID().equals(TimeZone.getDefault().getID()));
// => 仅指定地区沿用默认时区 = true
Calendar zoneOnly = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
System.out.println("仅指定时区沿用默认地区首日 = "
        + (zoneOnly.getFirstDayOfWeek() == Calendar.getInstance(Locale.getDefault()).getFirstDayOfWeek()));
// => 仅指定时区沿用默认地区首日 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getInstance, java.util.Calendar#getInstance-Locale, java.util.Calendar#getInstance-TimeZone, java.util.Calendar#getInstance-TimeZone-Locale}}

## 参见

- {{Jref java.util.Calendar#getAvailableLocales}}：可用于 `getInstance` 的地区
- {{Jref java.util.Calendar#getTimeZone}}：读取实例关联的时区
- {{Jref java.util.Calendar#getFirstDayOfWeek}}：地区决定的一周首日
- {{Jref java.util.Calendar#getCalendarType}}：实例的日历类型
- [`Calendar`](../index.md)：这个类型的全部成员
