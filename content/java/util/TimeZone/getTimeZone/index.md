---
title: getTimeZone()
compat: java.util.TimeZone#getTimeZone
generated: true
---

# getTimeZone()

`TimeZone` 的 `getTimeZone` 是静态方法，接收 1 个参数，返回 `TimeZone`，共 2 个重载。

```java
public static TimeZone getTimeZone(String date)
public static TimeZone getTimeZone(java.time.ZoneId zoneId)
```

> 规范原文：Queries if the given date is in Daylight Saving Time in this time zone

> 其余重载：Gets the TimeZone for the given zoneId

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>date</code></dt>
<dd>the given Date</dd>
<dt><code>zoneId</code></dt>
<dd>a ZoneId from which the time zone ID is obtained</dd>
</dl>

## 返回值

- true if the given date is in Daylight Saving Time, false, otherwise
- the specified TimeZone, or the GMT zone if the given ID cannot be understood

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if zoneId is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#getTimeZone-String, java.util.TimeZone#getTimeZone-ZoneId}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getAvailableIDs}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员