---
title: toZonedDateTime()
compat: java.util.GregorianCalendar#toZonedDateTime
---

# toZonedDateTime()

```java
public ZonedDateTime toZonedDateTime()
```

## 描述

`GregorianCalendar` 的 **`toZonedDateTime`** 把当前日历转换成 `ZonedDateTime`，两者表示时间线上的同一个瞬间（相同的毫秒值），并使用日历当前的时区。

因为 `GregorianCalendar` 支持儒略历到格里高利历的切换日，而 `ZonedDateTime` 不支持，所以换算出的年、月、日字段有可能与日历自己字段的值不同：结果表示的是 ISO 日历系统（即外推格里高利历）下的正确日期，这与修改儒略日（Modified Julian Day）对应的值也一致。

## 返回值

返回一个新的 `ZonedDateTime`，表示与这个 `GregorianCalendar` 相同的瞬间和相同的时区（由日历的 `getTimeZone().toZoneId()` 决定）。返回值是新对象，与日历不共享状态。

## 示例

**同一瞬间、同一时区，闰日也能正确换算**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob040.java#toZonedDateTime-basic -->
```java
GregorianCalendar zonedCal = utc();
zonedCal.set(2024, Calendar.FEBRUARY, 29, 12, 30, 45);
zonedCal.set(Calendar.MILLISECOND, 123);
ZonedDateTime zdt = zonedCal.toZonedDateTime();
System.out.println("UTC 2024-02-29 12:30:45.123 -> " + zdt);
// => UTC 2024-02-29 12:30:45.123 -> 2024-02-29T12:30:45.123Z[UTC]
System.out.println("表示同一瞬间 -> " + (zdt.toInstant().toEpochMilli() == zonedCal.getTimeInMillis()));
// => 表示同一瞬间 -> true

GregorianCalendar oldStyle = utc();
oldStyle.set(1500, Calendar.JANUARY, 1);
System.out.println("默认切换日前设置的 1500-01-01（儒略历字段）-> toZonedDateTime: " + oldStyle.toZonedDateTime());
// => 默认切换日前设置的 1500-01-01（儒略历字段）-> toZonedDateTime: 1500-01-10T00:00Z[UTC]
System.out.println("日历自己的字段仍然是 -> " + ymd(oldStyle));
// => 日历自己的字段仍然是 -> 1500-1-1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.GregorianCalendar#toZonedDateTime}}

## 参见

- {{Jref java.util.GregorianCalendar#from}} —— 反向转换：从 `ZonedDateTime` 得到 `GregorianCalendar`
- {{Jref java.util.GregorianCalendar#setGregorianChange}} —— 切换日会影响年、月、日字段的换算
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员
