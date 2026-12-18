---
title: Builder
compat: java.util.Calendar#Builder
---

# Builder

`Calendar.Builder` 用于从多种日期时间参数构造 `Calendar`：可以给出一个瞬间（自纪元起算的毫秒偏移），也可以逐个给出 `YEAR`、`MONTH` 等日历字段，然后通过 `build()` 得到日历实例。

```java
public static class Builder
```

## 描述

有两种方式把 `Calendar` 设到一个日期时间值：

1. **设置瞬间**：调用 `setInstant`，传入自纪元（1970 年 1 月 1 日 00:00:00.000 GMT）起算的毫秒偏移。
2. **设置字段**：调用 `set`、`setFields`、`setDate`、`setTimeOfDay`、`setWeekDate`，把各个日历字段设成想要的值。

这两种方式不能混用：同时设置瞬间和字段会抛 `IllegalStateException`。不过可以覆盖先前设置的瞬间或字段值，后设的值生效。

如果给出的字段不足以确定日期或时间，构建时使用具体日历的默认值。例如公历没有给 `YEAR` 时使用 `1970`；字段之间存在冲突时按日历字段解析规则处理（最近设置的字段优先），因此字段设置的顺序很重要。

除了日期时间参数，还可以设置：

| 方法 | 作用 |
|---|---|
| `setLocale(Locale)` | 语言区域；未显式指定日历类型时由它决定使用哪种日历 |
| `setCalendarType(String)` | 日历类型（如 `"gregory"`、`"japanese"`、`"iso8601"`），优先级高于语言区域隐含的类型 |
| `setTimeZone(TimeZone)` | 时区；未指定时用默认时区 |
| `setWeekDefinition(int, int)` | 一周的第一天与第一周的最少天数；优先级高于语言区域的默认值 |
| `setLenient(boolean)` | 宽松模式开关；默认是宽松模式 |
| `build()` | 按以上参数创建并返回 `Calendar` |

官方文档给的例子：`setCalendarType("iso8601").setWeekDate(2013, 1, MONDAY).build()` 得到 2012-12-31，因为 ISO 8601 兼容的周定义里周一是一周第一天；`setCalendarType("japanese").setFields(YEAR, 1, DAY_OF_YEAR, 1).build()` 得到日本历平成元年的第一天，即公历 1989-01-08。

`build()` 在以下情况抛 `IllegalArgumentException`：日历类型未知、非宽松模式下字段值非法、或者给不支持周日期的日历类型设置了周日期。默认的时区与语言区域在它们没有被显式设置时于 `build()` 阶段取用。

## 示例

**按字段构建：日期、时间、时区与语言区域**

<!-- doctest java/util/Calendar/CalendarJob005Builder.java#builder-setdate -->
```java
Calendar built = new Calendar.Builder()
        .setCalendarType("gregory")
        .setTimeZone(TimeZone.getTimeZone("UTC"))
        .setLocale(Locale.US)
        .setDate(2024, Calendar.JUNE, 15)
        .setTimeOfDay(10, 30, 45, 500)
        .build();
System.out.println("日历类型 = " + built.getCalendarType());
// => 日历类型 = gregory
System.out.println("日期 = " + ymd(built));
// => 日期 = 2024-6-15
System.out.println("时间 = " + hms(built));
// => 时间 = 10:30:45.500
```
<!-- /doctest -->

**未给出的字段使用默认值**

<!-- doctest java/util/Calendar/CalendarJob005Builder.java#builder-defaults -->
```java
Calendar defaults = new Calendar.Builder()
        .setCalendarType("gregory")
        .setTimeZone(TimeZone.getTimeZone("UTC"))
        .setLocale(Locale.US)
        .setDate(2024, Calendar.MARCH, 1)
        .build();
System.out.println("只设日期时的时间 = " + hms(defaults));
// => 只设日期时的时间 = 0:0:0.0
Calendar noFields = new Calendar.Builder()
        .setCalendarType("gregory")
        .setTimeZone(TimeZone.getTimeZone("UTC"))
        .setLocale(Locale.US)
        .build();
System.out.println("什么字段都不设时 = " + ymd(noFields) + " " + hms(noFields));
// => 什么字段都不设时 = 1970-1-1 0:0:0.0
```
<!-- /doctest -->

**按周日期构建 ISO 8601 日历**

<!-- doctest java/util/Calendar/CalendarJob005Builder.java#builder-iso8601 -->
```java
Calendar iso = new Calendar.Builder()
        .setCalendarType("iso8601")
        .setWeekDate(2013, 1, Calendar.MONDAY)
        .build();
System.out.println("iso8601 2013 年第 1 周的周一 = " + ymd(iso));
// => iso8601 2013 年第 1 周的周一 = 2012-12-31
System.out.println("一周第一天 = " + iso.getFirstDayOfWeek() + "（MONDAY = " + Calendar.MONDAY + "）");
// => 一周第一天 = 2（MONDAY = 2）
System.out.println("第一周最少天数 = " + iso.getMinimalDaysInFirstWeek());
// => 第一周最少天数 = 4
```
<!-- /doctest -->

**用瞬间（毫秒偏移或 `Date`）构建**

<!-- doctest java/util/Calendar/CalendarJob005Builder.java#builder-instant -->
```java
Calendar fromMillis = new Calendar.Builder()
        .setCalendarType("gregory")
        .setTimeZone(TimeZone.getTimeZone("UTC"))
        .setLocale(Locale.US)
        .setInstant(0L)
        .build();
System.out.println("setInstant(0L) -> " + ymd(fromMillis) + " " + hms(fromMillis));
// => setInstant(0L) -> 1970-1-1 0:0:0.0
Calendar fromDate = new Calendar.Builder()
        .setCalendarType("gregory")
        .setTimeZone(TimeZone.getTimeZone("UTC"))
        .setLocale(Locale.US)
        .setInstant(new Date(86400000L))
        .build();
System.out.println("setInstant(new Date(86400000L)) -> " + ymd(fromDate));
// => setInstant(new Date(86400000L)) -> 1970-1-2
```
<!-- /doctest -->

**瞬间与字段不能混用**

<!-- doctest java/util/Calendar/CalendarJob005Builder.java#builder-conflict -->
```java
try {
    new Calendar.Builder()
            .setCalendarType("gregory")
            .setDate(2024, Calendar.JUNE, 15)
            .setInstant(0L);
} catch (IllegalStateException ex) {
    System.out.println("先设字段再设 instant -> " + ex.getClass().getName());
// => 先设字段再设 instant -> java.lang.IllegalStateException
}
try {
    new Calendar.Builder()
            .setCalendarType("gregory")
            .setInstant(0L)
            .set(Calendar.YEAR, 2024);
} catch (IllegalStateException ex) {
    System.out.println("先设 instant 再设字段 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => 先设 instant 再设字段 -> java.lang.IllegalStateException: instant has been set
}
```
<!-- /doctest -->

**非法参数与错误的日历类型**

<!-- doctest java/util/Calendar/CalendarJob005Builder.java#builder-invalid -->
```java
try {
    new Calendar.Builder().set(Calendar.FIELD_COUNT, 1);
} catch (IllegalArgumentException ex) {
    System.out.println("set(FIELD_COUNT, 1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => set(FIELD_COUNT, 1) -> java.lang.IllegalArgumentException: field is invalid
}
try {
    new Calendar.Builder().setFields(Calendar.YEAR, 2024, Calendar.MONTH);
} catch (IllegalArgumentException ex) {
    System.out.println("setFields 参数个数为奇数 -> " + ex.getClass().getName());
// => setFields 参数个数为奇数 -> java.lang.IllegalArgumentException
}
try {
    new Calendar.Builder().setWeekDefinition(0, 4);
} catch (IllegalArgumentException ex) {
    System.out.println("setWeekDefinition(0, 4) -> " + ex.getClass().getName());
// => setWeekDefinition(0, 4) -> java.lang.IllegalArgumentException
}
try {
    new Calendar.Builder().setCalendarType("no-such-calendar");
} catch (IllegalArgumentException ex) {
    System.out.println("未知日历类型 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => 未知日历类型 -> java.lang.IllegalArgumentException: unknown calendar type: no-such-calendar
}
try {
    new Calendar.Builder()
            .setCalendarType("gregory")
            .setTimeZone(TimeZone.getTimeZone("UTC"))
            .setLenient(false)
            .setDate(2024, Calendar.FEBRUARY, 30)
            .build();
} catch (IllegalArgumentException ex) {
    System.out.println("非宽松模式下 2024-02-30 -> " + ex.getClass().getName());
// => 非宽松模式下 2024-02-30 -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

**自定义周定义**

<!-- doctest java/util/Calendar/CalendarJob005Builder.java#builder-weekdef -->
```java
Calendar weekDef = new Calendar.Builder()
        .setCalendarType("gregory")
        .setTimeZone(TimeZone.getTimeZone("UTC"))
        .setLocale(Locale.US)
        .setWeekDefinition(Calendar.MONDAY, 4)
        .setDate(2024, Calendar.JUNE, 15)
        .build();
System.out.println("一周第一天 = " + weekDef.getFirstDayOfWeek() + "（MONDAY = " + Calendar.MONDAY + "）");
// => 一周第一天 = 2（MONDAY = 2）
System.out.println("第一周最少天数 = " + weekDef.getMinimalDaysInFirstWeek());
// => 第一周最少天数 = 4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#Builder}}

## 参见

- {{Jref java.util.Calendar#getInstance}}：不通过构建器获取日历实例
- {{Jref java.util.Calendar#set}}：在日历实例上设置字段
- {{Jref java.util.Calendar#setWeekDate}}：在日历实例上设置周日期
- {{Jref java.util.Calendar#getCalendarType}}：读取日历类型
- {{Jref java.util.Calendar#getAvailableCalendarTypes}}：可用的日历类型
- [`Calendar`](../index.md)：这个类型的全部成员
