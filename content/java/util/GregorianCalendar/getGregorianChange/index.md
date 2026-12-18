---
title: getGregorianChange()
compat: java.util.GregorianCalendar#getGregorianChange
generated: true
---

# getGregorianChange()

`GregorianCalendar` 的 `getGregorianChange` 是实例方法，不接收参数，返回 `Date`。

```java
public final Date getGregorianChange()
```

> 规范原文：Gets the Gregorian Calendar change date. This is the point when the switch from Julian dates to Gregorian dates occurred. Default is October 15, 1582 (Gregorian). Previous to this, dates will be in the Julian calendar

## 返回值

the Gregorian cutover date for this GregorianCalendar object

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getGregorianChange}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员