---
title: getTimeZone()
compat: java.util.GregorianCalendar#getTimeZone
---

# getTimeZone()

```java
public TimeZone getTimeZone()
```

## 描述

`GregorianCalendar` 的 **`getTimeZone`** 返回当前日历关联的时区对象，也就是构造时传入或通过 `setTimeZone` 设置的时区。

日历用它把时间值与日历字段互相换算，`ZONE_OFFSET` 和 `DST_OFFSET` 字段也由它决定。无参构造或只传 `Locale` 的构造使用默认时区；其它构造可以显式指定时区，之后还能通过 `setTimeZone` 更换。

## 返回值

返回当前日历关联的 `TimeZone` 对象，不会是 `null`。返回对象的 `getID()` 给出时区标识（例如 `"Asia/Tokyo"`、`"UTC"`）。要更改日历使用的时区请调用 `setTimeZone`。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#getTimeZone-basic -->
```java
GregorianCalendar zoneCal = new GregorianCalendar(TimeZone.getTimeZone("Asia/Tokyo"));
System.out.println("getTimeZone().getID() -> " + zoneCal.getTimeZone().getID());
// => getTimeZone().getID() -> Asia/Tokyo
zoneCal.setTimeZone(TimeZone.getTimeZone("UTC"));
System.out.println("setTimeZone 之后 -> " + zoneCal.getTimeZone().getID());
// => setTimeZone 之后 -> UTC
```
<!-- /doctest -->

用 `Asia/Tokyo` 构造的日历，`getTimeZone()` 返回的时区 ID 也是 `Asia/Tokyo`；调用 `setTimeZone` 改成 `UTC` 后再次读取得到 `UTC`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getTimeZone}}

## 参见

- {{Jref java.util.GregorianCalendar#setTimeZone}}：修改日历使用的时区
- {{Jref java.util.GregorianCalendar#toZonedDateTime}}：把日历转换成带时区的日期时间
- {{Jref java.util.Calendar#ZONE_OFFSET}}：时区偏移字段
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
