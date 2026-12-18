---
title: MARCH
compat: java.util.Calendar#MARCH
---

# MARCH

```java
public static final int MARCH
```

## 描述

`Calendar.MONTH` 字段的取值，表示公历与儒略历中的第三个月（三月），值为 `2`。`Calendar` 的月份从 `0` 开始计数，所以 `JANUARY` 是 `0`，三月是 `2`。判断日历对象是否为三月时把 `cal.get(Calendar.MONTH)` 与它比较，设置月份时把它传给 `cal.set(Calendar.MONTH, Calendar.MARCH)`。

## 字段值

类型 `int`，`final` 常量，值 `2`。它是 `MONTH` 字段的取值，不是字段编号本身；`MONTH` 的字段编号是 `Calendar.MONTH`（值为 `2`）。公历和儒略历一年有 12 个月，对应 `JANUARY`（0）到 `DECEMBER`（11）；`GregorianCalendar` 不使用第十三个月 `UNDECIMBER`（12）。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#march-basic -->
```java
java.util.Calendar calMarch = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calMarch.clear();
calMarch.set(2024, java.util.Calendar.MARCH, 15);
System.out.println("MARCH = " + java.util.Calendar.MARCH);
// => MARCH = 2
System.out.println("calMarch.get(MONTH) = " + calMarch.get(java.util.Calendar.MONTH));
// => calMarch.get(MONTH) = 2
System.out.println("是三月 -> " + (calMarch.get(java.util.Calendar.MONTH) == java.util.Calendar.MARCH));
// => 是三月 -> true
System.out.println("英文长名 -> " + calMarch.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));
// => 英文长名 -> March
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#MARCH}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：读取或设置月份时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.MONTH` 取出月份值
- {{Jref java.util.Calendar#set}}：用 `Calendar.MARCH` 设置月份
- {{Jref java.util.Calendar#getDisplayName}}：把月份转成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
