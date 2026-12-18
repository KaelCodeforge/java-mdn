---
title: Date(...)
compat: java.util.Date#constructors
---

# Date(...)

```java
public Date()
public Date(String string)
public Date(int year, int month, int date)
public Date(int year, int month, int date, int hours, int minutes)
public Date(int year, int month, int date, int hours, int minutes, int seconds)
public Date(long date)
```

## 描述

`Date` 共有 6 个构造器，用来得到一个表示特定时间点、精确到毫秒的 `Date` 对象：

- `Date()`：表示分配该对象时的当前时刻，精确到最近的毫秒。
- `Date(long)`：表示自基准时刻（称为 epoch，即 1970 年 1 月 1 日 00:00:00 GMT）起指定的毫秒数；可以是负数，表示 epoch 之前的时间。
- `Date(int, int, int)`：表示本地时区中由年、月、日指定的那一天开始处的午夜（00:00:00.000）。
- `Date(int, int, int, int, int)`：表示本地时区中指定那一分钟开始处的时刻（秒和毫秒为 0）。
- `Date(int, int, int, int, int, int)`：表示本地时区中指定那一秒开始处的时刻（毫秒为 0）。
- `Date(String)`：表示字符串 `string` 所指的日期和时间，解释规则与 `Date.parse(String)` 相同。

接收年月日字段的几个构造器和接收字符串的构造器都已废弃。字段换算官方建议改用 `Calendar.set(year + 1900, month, date, ...)` 或 `GregorianCalendar` 构造器，字符串解析改用 `DateFormat.parse(String)`；新代码更适合使用 `java.time` 包里的不可变时间类型。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>日期时间的字符串表示，交给 <code>Date.parse</code> 解释，例如 <code>"Sat, 12 Aug 1995 13:30:00 GMT"</code>。</dd>
<dt><code>year</code></dt>
<dd>年份减去 1900 后的值，例如 1995 年传 95。</dd>
<dt><code>month</code></dt>
<dd>月份，取值 0 到 11，0 表示一月，11 表示十二月。</dd>
<dt><code>date</code></dt>
<dd>该月的第几天，取值 1 到 31；对于 <code>Date(long)</code> 重载，则是自 1970 年 1 月 1 日 00:00:00 GMT 起的毫秒数。</dd>
<dt><code>hours</code></dt>
<dd>小时，取值 0 到 23。</dd>
<dt><code>minutes</code></dt>
<dd>分钟，取值 0 到 59。</dd>
<dt><code>seconds</code></dt>
<dd>秒，取值 0 到 59。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `Date(String)` 的字符串无法按 `parse` 规则解释 | `IllegalArgumentException` |

## 示例

**无参构造器取当前时刻**

<!-- doctest java/util/Date/DateJob035.java#constructors-now -->
```java
long before = System.currentTimeMillis();
Date now = new Date();
long after = System.currentTimeMillis();
System.out.println("new Date() 落在调用前后之间 -> " + (now.getTime() >= before && now.getTime() <= after));
// => new Date() 落在调用前后之间 -> true
```
<!-- /doctest -->

**以 epoch 毫秒数构造**

<!-- doctest java/util/Date/DateJob035.java#constructors-epoch -->
```java
System.out.println("new Date(0L).getTime() -> " + new Date(0L).getTime());
// => new Date(0L).getTime() -> 0
System.out.println("new Date(1000L).getTime() -> " + new Date(1000L).getTime());
// => new Date(1000L).getTime() -> 1000
System.out.println("new Date(-1L).getTime() -> " + new Date(-1L).getTime());
// => new Date(-1L).getTime() -> -1
```
<!-- /doctest -->

**以年月日字段构造，按本地时区解释**

<!-- doctest java/util/Date/DateJob035.java#constructors-fields -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
Date day = new Date(95, 7, 12);
Date minute = new Date(95, 7, 12, 13, 30);
Date secondDate = new Date(95, 7, 12, 13, 30, 45);
System.out.println("new Date(95, 7, 12) -> " + fields(day));
// => new Date(95, 7, 12) -> 95/8/12 0:0:0
System.out.println("new Date(95, 7, 12, 13, 30) -> " + fields(minute));
// => new Date(95, 7, 12, 13, 30) -> 95/8/12 13:30:0
System.out.println("new Date(95, 7, 12, 13, 30, 45) -> " + fields(secondDate));
// => new Date(95, 7, 12, 13, 30, 45) -> 95/8/12 13:30:45
System.out.println("与 Date.UTC(95, 7, 12, 0, 0, 0) 一致 -> "
        + (day.getTime() == Date.UTC(95, 7, 12, 0, 0, 0)));
// => 与 Date.UTC(95, 7, 12, 0, 0, 0) 一致 -> true
```
<!-- /doctest -->

**以字符串构造**

<!-- doctest java/util/Date/DateJob035.java#constructors-string -->
```java
Date parsed = new Date("Sat, 12 Aug 1995 13:30:00 GMT");
System.out.println("new Date(\"Sat, 12 Aug 1995 13:30:00 GMT\").getTime() -> " + parsed.getTime());
// => new Date("Sat, 12 Aug 1995 13:30:00 GMT").getTime() -> 808234200000
System.out.println("与 Date.UTC(95, 7, 12, 13, 30, 0) 一致 -> "
        + (parsed.getTime() == Date.UTC(95, 7, 12, 13, 30, 0)));
// => 与 Date.UTC(95, 7, 12, 13, 30, 0) 一致 -> true
try {
    new Date("not a date");
} catch (IllegalArgumentException ex) {
    System.out.println("非法字符串 -> " + ex.getClass().getName());
// => 非法字符串 -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#Date, java.util.Date#Date-String, java.util.Date#Date-int-int-int, java.util.Date#Date-int-int-int-int-int, java.util.Date#Date-int-int-int-int-int-int, java.util.Date#Date-long}}

## 参见

- {{Jref java.util.Date#UTC}}：按 UTC 解释字段并换算成毫秒数
- {{Jref java.util.Date#parse}}：字符串解析规则
- {{Jref java.util.Date#getTime}}：取出构造后对象的毫秒值
- [`Date`](../index.md)：这个类型的全部成员
