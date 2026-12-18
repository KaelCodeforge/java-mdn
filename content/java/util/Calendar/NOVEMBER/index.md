---
title: NOVEMBER
compat: java.util.Calendar#NOVEMBER
---

# NOVEMBER

```java
public static final int NOVEMBER
```

## 描述

`Calendar.MONTH` 字段的取值，表示公历与儒略历中的第十一个月（十一月），值为 `10`。`Calendar` 的月份从 `0` 开始计数，所以 `JANUARY` 是 `0`，十一月是 `10`。判断日历对象是否为十一月时把 `cal.get(Calendar.MONTH)` 与它比较，设置月份时把它传给 `cal.set(Calendar.MONTH, Calendar.NOVEMBER)`。

## 字段值

类型 `int`，`final` 常量，值 `10`。它是 `MONTH` 字段的取值，不是字段编号本身；`MONTH` 的字段编号是 `Calendar.MONTH`（值为 `2`）。公历和儒略历一年有 12 个月，对应 `JANUARY`（0）到 `DECEMBER`（11）；`GregorianCalendar` 不使用第十三个月 `UNDECIMBER`（12）。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#november-basic -->
```java
java.util.Calendar calNov = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calNov.clear();
calNov.set(2024, java.util.Calendar.NOVEMBER, 15);
System.out.println("NOVEMBER = " + java.util.Calendar.NOVEMBER);
// => NOVEMBER = 10
System.out.println("calNov.get(MONTH) = " + calNov.get(java.util.Calendar.MONTH));
// => calNov.get(MONTH) = 10
System.out.println("是十一月 -> " + (calNov.get(java.util.Calendar.MONTH) == java.util.Calendar.NOVEMBER));
// => 是十一月 -> true
System.out.println("英文长名 -> " + calNov.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));
// => 英文长名 -> November
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#NOVEMBER}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：读取或设置月份时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.MONTH` 取出月份值
- {{Jref java.util.Calendar#set}}：用 `Calendar.NOVEMBER` 设置月份
- {{Jref java.util.Calendar#getDisplayName}}：把月份转成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
