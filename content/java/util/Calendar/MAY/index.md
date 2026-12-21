---
title: MAY
compat: java.util.Calendar#MAY
---

# MAY

```java
public static final int MAY
```

## 描述

`Calendar.MONTH` 字段的取值，表示公历与儒略历中的第五个月（五月），值为 `4`。`Calendar` 的月份从 `0` 开始计数，所以 `JANUARY` 是 `0`，五月是 `4`。判断日历对象是否为五月时把 `cal.get(Calendar.MONTH)` 与它比较，设置月份时把它传给 `cal.set(Calendar.MONTH, Calendar.MAY)`。

## 字段值

类型 `int`，`final` 常量，值 `4`。它是 `MONTH` 字段的取值，不是字段编号本身；`MONTH` 的字段编号是 `Calendar.MONTH`（值为 `2`）。公历和儒略历一年有 12 个月，对应 `JANUARY`（0）到 `DECEMBER`（11）；`GregorianCalendar` 不使用第十三个月 `UNDECIMBER`（12）。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#may-basic -->
```java
java.util.Calendar calMay = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calMay.clear();
calMay.set(2024, java.util.Calendar.MAY, 15);
System.out.println("MAY = " + java.util.Calendar.MAY);
// => MAY = 4
System.out.println("calMay.get(MONTH) = " + calMay.get(java.util.Calendar.MONTH));
// => calMay.get(MONTH) = 4
System.out.println("是五月 -> " + (calMay.get(java.util.Calendar.MONTH) == java.util.Calendar.MAY));
// => 是五月 -> true
System.out.println("英文长名 -> " + calMay.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));
// => 英文长名 -> May
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#MAY}}

## 参见

- {{Jref java.util.Calendar#MONTH}}：读取或设置月份时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.MONTH` 取出月份值
- {{Jref java.util.Calendar#set}}：用 `Calendar.MAY` 设置月份
- {{Jref java.util.Calendar#getDisplayName}}：把月份转成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
