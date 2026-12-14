---
title: getWeeksInWeekYear()
compat: java.util.GregorianCalendar#getWeeksInWeekYear
generated: true
---

# getWeeksInWeekYear()

`GregorianCalendar` 的 `getWeeksInWeekYear` 是实例方法，不接收参数，返回 `int`。

```java
public int getWeeksInWeekYear()
```

> 规范原文：Returns the number of weeks in the &lt;a href="#week_year"&gt;week year&lt;/a&gt; represented by this GregorianCalendar. For example, if this GregorianCalendar's date is December 31, 2008 with &lt;a href="#iso8601_compatible_setting"&gt;the ISO 8601 compatible setting&lt;/a&gt;, this method will return 53 for the period: December 29, 2008 to January 3, 2010 while getActualMaximum(WEEK_OF_YEAR) wil…

## 返回值

the number of weeks in the week year

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#getWeeksInWeekYear}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员