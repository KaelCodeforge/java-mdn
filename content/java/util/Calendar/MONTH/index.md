---
title: MONTH
compat: java.util.Calendar#MONTH
---

# MONTH

```java
public static final int MONTH
```

## 描述

月份字段的字段编号，值为 `2`。`get(Calendar.MONTH)` 与 `set(Calendar.MONTH, value)` 通过它读写月份；月份取值是日历相关的，公历和儒略历的一月为 `JANUARY`（0），最后一个月取决于一年有几个月。

## 字段值

类型 `int`，`final` 常量，值 `2`，是传给 `get` / `set` 的字段编号。它不等于月份值：一月对应的值是 `0` 而不是 `1`。读取月份得到 `0..11` 之间的数，用 `JANUARY` 到 `DECEMBER` 这些常量比较或赋值；规则特殊的历法可能多出 `UNDECIMBER`（12）。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#month-basic -->
```java
java.util.Calendar calMonth = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calMonth.clear();
calMonth.set(2024, java.util.Calendar.JUNE, 15);
System.out.println("MONTH = " + java.util.Calendar.MONTH);
// => MONTH = 2
System.out.println("calMonth.get(MONTH) = " + calMonth.get(java.util.Calendar.MONTH));
// => calMonth.get(MONTH) = 5
calMonth.set(java.util.Calendar.MONTH, java.util.Calendar.DECEMBER);
System.out.println("设为 DECEMBER 后 get(MONTH) = " + calMonth.get(java.util.Calendar.MONTH));
// => 设为 DECEMBER 后 get(MONTH) = 11
System.out.println("日期仍是 " + calMonth.get(java.util.Calendar.DAY_OF_MONTH) + " 日");
// => 日期仍是 15 日
System.out.println("DECEMBER = " + java.util.Calendar.DECEMBER + "，一月的值是 " + java.util.Calendar.JANUARY);
// => DECEMBER = 11，一月的值是 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#MONTH}}

## 参见

- {{Jref java.util.Calendar#JANUARY}}：一月的取值，值为 0
- {{Jref java.util.Calendar#get}}：用 `Calendar.MONTH` 读取月份
- {{Jref java.util.Calendar#set}}：用 `Calendar.MONTH` 设置月份
- {{Jref java.util.Calendar#getDisplayName}}：把月份转成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
