---
title: UTC()
compat: java.util.Date#UTC
---

# UTC()

```java
public static long UTC(int year, int month, int date, int hours, int minutes, int seconds)
```

## 描述

`Date.UTC(...)` 根据参数确定日期和时间。参数依次解释为年、月、月内第几天、时、分、秒，与接收 6 个参数的 `Date` 构造器完全一样；区别在于这里按 **UTC** 而不是本地时区解释。得到的时刻用自 epoch（1970 年 1 月 1 日 00:00:00 GMT）起的毫秒数返回。

与类文档的约定一致，超出常规范围的字段值会被归一化，例如 1 月 32 日会解释为 2 月 1 日。该方法已废弃，官方建议改用带 UTC `TimeZone` 的 `Calendar.set(year + 1900, month, date, hours, minutes, seconds)`，再调用 `Calendar.getTime().getTime()`。

## 参数

<dl class="api-list">
<dt><code>year</code></dt>
<dd>年份减去 1900 后的值。</dd>
<dt><code>month</code></dt>
<dd>月份，取值 0 到 11，0 表示一月。</dd>
<dt><code>date</code></dt>
<dd>该月的第几天，取值 1 到 31。</dd>
<dt><code>hours</code></dt>
<dd>小时，取值 0 到 23。</dd>
<dt><code>minutes</code></dt>
<dd>分钟，取值 0 到 59。</dd>
<dt><code>seconds</code></dt>
<dd>秒，取值 0 到 59。</dd>
</dl>

## 返回值

返回 `long`，即参数指定时刻距离 1970 年 1 月 1 日 00:00:00 GMT 的毫秒数。结果不随本地时区变化；在非 UTC 时区，同样的字段交给 6 参 `Date` 构造器会得到不同的时刻。

## 示例

**UTC 与本地时区的差别**

<!-- doctest java/util/Date/DateJob035.java#UTC-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
long utc = Date.UTC(95, 7, 12, 13, 30, 0);
long local = new Date(95, 7, 12, 13, 30, 0).getTime();
System.out.println("Date.UTC(95, 7, 12, 13, 30, 0) -> " + utc);
// => Date.UTC(95, 7, 12, 13, 30, 0) -> 808234200000
System.out.println("同一组字段的本地构造器（GMT+08） -> " + local);
// => 同一组字段的本地构造器（GMT+08） -> 808205400000
System.out.println("UTC 结果比 GMT+08 本地构造的结果早 8 小时 -> " + (utc - local == 8L * 60 * 60 * 1000));
// => UTC 结果比 GMT+08 本地构造的结果早 8 小时 -> true
System.out.println("Date.UTC(70, 0, 1, 0, 0, 0) -> " + Date.UTC(70, 0, 1, 0, 0, 0));
// => Date.UTC(70, 0, 1, 0, 0, 0) -> 0
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#UTC}}

## 参见

- {{Jref java.util.Date#Date-int-int-int-int-int-int}}：按本地时区解释同样字段的构造器
- {{Jref java.util.Date#parse}}：解析带时区的日期字符串
- {{Jref java.util.Date#getTimezoneOffset}}：本地时区相对 UTC 的偏移
- [`Date`](../index.md)：这个类型的全部成员
