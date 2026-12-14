---
title: toZonedDateTime()
compat: java.util.GregorianCalendar#toZonedDateTime
generated: true
---

# toZonedDateTime()

`GregorianCalendar` 的 `toZonedDateTime` 是实例方法，不接收参数，返回 `ZonedDateTime`。

```java
public ZonedDateTime toZonedDateTime()
```

> 规范原文：Converts this object to a ZonedDateTime that represents the same point on the time-line as this GregorianCalendar. Since this object supports a Julian-Gregorian cutover date and ZonedDateTime does not, it is possible that the resulting year, month and day will have different values. The result will represent the correct date in the ISO calendar system, which will also be the same value for Modifie…

## 返回值

a zoned date-time representing the same point on the time-line as this gregorian calendar

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#toZonedDateTime}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员