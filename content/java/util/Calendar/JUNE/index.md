---
title: JUNE
compat: java.util.Calendar#JUNE
---

# JUNE

```java
public static final int JUNE
```

## 描述

`Calendar.MONTH` 字段的取值，表示公历与儒略历中的第六个月（六月），值为 `5`。`Calendar` 的月份从 `0` 开始计数，所以 `JANUARY` 是 `0`，六月是 `5`。判断日历对象是否为六月时把 `cal.get(Calendar.MONTH)` 与它比较，设置月份时把它传给 `cal.set(Calendar.MONTH, Calendar.JUNE)`。

## 字段值

类型 `int`，`final` 常量，值 `5`。它是 `MONTH` 字段的取值，不是字段编号本身；`MONTH` 的字段编号是 `Calendar.MONTH`（值为 `2`）。公历和儒略历一年有 12 个月，对应 `JANUARY`（0）到 `DECEMBER`（11）；`GregorianCalendar` 不使用第十三个月 `UNDECIMBER`（12）。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#june-basic -->
```java
java.util.Calendar cal = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
cal.clear();
cal.set(2024, java.util.Calendar.JUNE, 15);
System.out.println("JUNE = " + java.util.Calendar.JUNE);
// => JUNE = 5
System.out.println("cal.get(MONTH) = " + cal.get(java.util.Calendar.MONTH));
// => cal.get(MONTH) = 5
System.out.println("是六月 -> " + (cal.get(java.util.Calendar.MONTH) == java.util.Calendar.JUNE));
// => 是六月 -> true
System.out.println("英文长名 -> " + cal.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));
// => 英文长名 -> June
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#JUNE}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：读取或设置月份时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.MONTH` 取出月份值
- {{Jref java.util.Calendar#set}}：用 `Calendar.JUNE` 设置月份
- {{Jref java.util.Calendar#getDisplayName}}：把月份转成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
