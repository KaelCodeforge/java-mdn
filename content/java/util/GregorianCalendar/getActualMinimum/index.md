---
title: getActualMinimum()
compat: java.util.GregorianCalendar#getActualMinimum
generated: true
---

# getActualMinimum()

`GregorianCalendar` 的 `getActualMinimum` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int getActualMinimum(int field)
```

> 规范原文：Returns the minimum value that this calendar field could have, taking into consideration the given time value and the current values of the getFirstDayOfWeek, getMinimalDaysInFirstWeek, getGregorianChange and getTimeZone methods. For example, if the Gregorian change date is January 10, 1970 and the date of this GregorianCalendar is January 20, 1970, the actual minimum value of the DAY_OF_MONTH fie…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the calendar field</dd>
</dl>

## 返回值

the minimum of the given field for the time value of this GregorianCalendar

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getActualMinimum}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员