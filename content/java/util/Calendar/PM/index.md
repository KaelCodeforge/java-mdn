---
title: PM
compat: java.util.Calendar#PM
---

# PM

```java
public static final int PM
```

## 描述

`Calendar.AM_PM` 字段的取值，表示从正午到午夜前夕的下午时段，值为 `1`。`cal.get(Calendar.AM_PM)` 在 12 点（含）到 24 点之前返回它，在午夜到正午之前返回 `AM`（0）。

## 字段值

类型 `int`，`final` 常量，值 `1`，是 `AM_PM` 字段的取值之一，另一个是 `AM`（0）。判断上午或下午时把 `cal.get(Calendar.AM_PM)` 与 `Calendar.PM` 比较；要读写几点钟请用 `HOUR`（12 小时制，0 到 11）或 `HOUR_OF_DAY`（24 小时制）。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#pm-basic -->
```java
java.util.Calendar calPm = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calPm.clear();
calPm.set(2024, java.util.Calendar.JUNE, 15, 22, 0, 0);
System.out.println("PM = " + java.util.Calendar.PM);
// => PM = 1
System.out.println("22 点的 AM_PM = " + calPm.get(java.util.Calendar.AM_PM));
// => 22 点的 AM_PM = 1
System.out.println("是 PM -> " + (calPm.get(java.util.Calendar.AM_PM) == java.util.Calendar.PM));
// => 是 PM -> true
calPm.set(java.util.Calendar.HOUR_OF_DAY, 10);
System.out.println("10 点的 AM_PM = " + calPm.get(java.util.Calendar.AM_PM));
// => 10 点的 AM_PM = 0
System.out.println("是 PM -> " + (calPm.get(java.util.Calendar.AM_PM) == java.util.Calendar.PM));
// => 是 PM -> false
System.out.println("10 点的英文显示名 -> " + calPm.getDisplayName(java.util.Calendar.AM_PM, java.util.Calendar.SHORT_FORMAT, java.util.Locale.US));
// => 10 点的英文显示名 -> AM
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#PM}}

## 参见

- {{Jref java.util.Calendar#AM_PM}}：读取或设置上下午时使用的字段编号
- {{Jref java.util.Calendar#AM}}：上午时段的取值，值为 0
- {{Jref java.util.Calendar#HOUR}}：12 小时制的小时字段
- {{Jref java.util.Calendar#HOUR_OF_DAY}}：24 小时制的小时字段
- {{Jref java.util.Calendar#getDisplayName}}：把上下午转成可展示的名称
- [`Calendar`](../index.md)：这个类型的全部成员
