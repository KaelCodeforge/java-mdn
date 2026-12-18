---
title: from()
compat: java.util.GregorianCalendar#from
---

# from()

`GregorianCalendar` 的 **`from`** 是静态工厂方法，用默认语言区域从给定的 `ZonedDateTime` 创建公历日历实例，两者表示时间轴上的同一个时间点。

```java
public static GregorianCalendar from(java.time.ZonedDateTime zonedDateTime)
```

由于 `ZonedDateTime` 不支持儒略历到公历的改历日期，并且使用 ISO 日历系统，返回的 `GregorianCalendar` 是一个**纯公历**日历，采用 ISO 8601 标准的一周定义：一周第一天是 `MONDAY`，一周最少天数是 `4`。转换得到的日历时区与 `zonedDateTime` 的时区一致。

## 参数

<dl class="api-list">
<dt><code>zonedDateTime</code></dt>
<dd>要转换的带时区日期时间对象。</dd>
</dl>

## 返回值

返回一个新的 `GregorianCalendar`，表示与传入的 `zonedDateTime` 相同的时间点。它的时区对应 `zonedDateTime` 的时区，改历日期被设为 `Long.MIN_VALUE`（纯公历），`getFirstDayOfWeek()` 为 `MONDAY`，`getMinimalDaysInFirstWeek()` 为 `4`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `zonedDateTime` 为 `null` | `NullPointerException` |
| `zonedDateTime` 表示的时间点太大或太小，超出 `GregorianCalendar` 能表示的毫秒范围 | `IllegalArgumentException` |

## 示例

**从带时区日期时间转换**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#from-basic -->
```java
ZonedDateTime zdt = ZonedDateTime.of(2024, 1, 31, 10, 30, 0, 0, ZoneId.of("Asia/Tokyo"));
GregorianCalendar fromCal = GregorianCalendar.from(zdt);
System.out.println("毫秒时刻一致 -> " + (fromCal.getTimeInMillis() == zdt.toInstant().toEpochMilli()));
// => 毫秒时刻一致 -> true
System.out.println("时区 -> " + fromCal.getTimeZone().getID());
// => 时区 -> Asia/Tokyo
System.out.println("FirstDayOfWeek 为 MONDAY -> " + (fromCal.getFirstDayOfWeek() == Calendar.MONDAY)
        + "，MinimalDaysInFirstWeek -> " + fromCal.getMinimalDaysInFirstWeek());
// => FirstDayOfWeek 为 MONDAY -> true，MinimalDaysInFirstWeek -> 4
System.out.println("改历日期为 Long.MIN_VALUE（纯公历）-> "
        + (fromCal.getGregorianChange().getTime() == Long.MIN_VALUE));
// => 改历日期为 Long.MIN_VALUE（纯公历）-> true
```
<!-- /doctest -->

转换后毫秒时刻与 `ZonedDateTime` 完全一致，时区保持为 `Asia/Tokyo`，一周定义符合 ISO 8601，改历日期为 `Long.MIN_VALUE`。

**空值与超出范围**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#from-exception -->
```java
try {
    GregorianCalendar.from(null);
} catch (NullPointerException e) {
    System.out.println("传入 null -> " + e.getClass().getName());
// => 传入 null -> java.lang.NullPointerException
}
try {
    GregorianCalendar.from(ZonedDateTime.of(999999999, 12, 31, 23, 59, 59, 0, ZoneId.of("UTC")));
} catch (IllegalArgumentException e) {
    System.out.println("超出范围 -> " + e.getClass().getName());
// => 超出范围 -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

传入 `null` 抛 `NullPointerException`；传入年份过大、换算成毫秒会溢出的 `ZonedDateTime` 时抛 `IllegalArgumentException`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#from}}

## 参见

- {{Jref java.util.GregorianCalendar#toZonedDateTime}}：反方向，从公历日历得到 `ZonedDateTime`
- {{Jref java.util.GregorianCalendar#getGregorianChange}}：查看转换后的改历日期
- {{Jref java.util.Calendar#getFirstDayOfWeek}}：读取一周第一天
- {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}}：读取一周最少天数
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
