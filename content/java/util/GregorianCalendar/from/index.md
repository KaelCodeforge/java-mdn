---
title: from()
compat: java.util.GregorianCalendar#from
generated: true
---

# from()

`GregorianCalendar` 的 `from` 是静态方法，接收 1 个参数，返回 `GregorianCalendar`。

```java
public static GregorianCalendar from(java.time.ZonedDateTime zonedDateTime)
```

> 规范原文：Obtains an instance of GregorianCalendar with the default locale from a ZonedDateTime object. Since ZonedDateTime does not support a Julian-Gregorian cutover date and uses ISO calendar system, the return GregorianCalendar is a pure Gregorian calendar and uses ISO 8601 standard for week definitions, which has MONDAY as the Calendar#getFirstDayOfWeek() FirstDayOfWeek and 4 as the value of the Minima…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>zonedDateTime</code></dt>
<dd>the zoned date-time object to convert</dd>
</dl>

## 返回值

the gregorian calendar representing the same point on the time-line as the zoned date-time provided

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#from}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员