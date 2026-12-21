---
title: ZONE_OFFSET
compat: java.util.Calendar#ZONE_OFFSET
---

# ZONE_OFFSET

```java
public static final int ZONE_OFFSET
```

## 描述

用于 `get` 和 `set` 的字段编号，表示与 GMT 的原始偏移量（raw offset），单位为毫秒。如果 `TimeZone` 实现子类支持历史 GMT 偏移变化，该字段会反映对应时刻所在时区的正确 GMT 偏移。

## 字段值

类型 `int`，`static final` 常量，值 `15`，是 `Calendar` 识别的字段编号之一。`get(Calendar.ZONE_OFFSET)` 返回形如 `28800000` 的毫秒偏移（对应 GMT+08:00），UTC 时区为 `0`；它只包含标准偏移，夏令时偏移另见 `DST_OFFSET` 字段。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#zone-offset-basic -->
```java
Calendar utcCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
utcCal.clear();
utcCal.set(2024, Calendar.JUNE, 15, 12, 0, 0);
System.out.println("Calendar.ZONE_OFFSET = " + Calendar.ZONE_OFFSET);
// => Calendar.ZONE_OFFSET = 15
System.out.println("UTC 时区 get(ZONE_OFFSET) = " + utcCal.get(Calendar.ZONE_OFFSET));
// => UTC 时区 get(ZONE_OFFSET) = 0
Calendar shanghaiCal = new GregorianCalendar(TimeZone.getTimeZone("GMT+08:00"), Locale.US);
shanghaiCal.clear();
shanghaiCal.set(2024, Calendar.JUNE, 15, 12, 0, 0);
System.out.println("GMT+08:00 时区 get(ZONE_OFFSET) = " + shanghaiCal.get(Calendar.ZONE_OFFSET));
// => GMT+08:00 时区 get(ZONE_OFFSET) = 28800000
System.out.println("GMT+08:00 时区 get(DST_OFFSET) = " + shanghaiCal.get(Calendar.DST_OFFSET));
// => GMT+08:00 时区 get(DST_OFFSET) = 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#ZONE_OFFSET}}

## 参见

- {{Jref java.util.Calendar#DST_OFFSET}}：夏令时偏移字段
- {{Jref java.util.Calendar#getTimeZone}}：当前日历使用的时区
- {{Jref java.util.Calendar#get}}：读取该字段的值
- {{Jref java.util.Calendar#set}}：设置该字段的值

- [`Calendar`](../index.md)：这个类型的全部成员
