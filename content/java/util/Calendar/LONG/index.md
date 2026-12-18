---
title: LONG
compat: java.util.Calendar#LONG
---

# LONG

```java
public static final int LONG
```

## 描述

`getDisplayName` 与 `getDisplayNames` 的样式说明符，表示长名称，等价于 `LONG_FORMAT`，值为 `2`。适合在标题、正文里完整写出月份或星期的名称。

## 字段值

类型 `int`，`final` 常量，值 `2`，与 `LONG_FORMAT` 相等。它只影响显示名称的样式，不改变日历字段本身的值；与 `SHORT`（1）相对，长名称是完整的单词。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#long-basic -->
```java
java.util.Calendar calLong = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calLong.clear();
calLong.set(2024, java.util.Calendar.JUNE, 15);
System.out.println("LONG = " + java.util.Calendar.LONG);
// => LONG = 2
System.out.println("LONG == LONG_FORMAT -> " + (java.util.Calendar.LONG == java.util.Calendar.LONG_FORMAT));
// => LONG == LONG_FORMAT -> true
System.out.println("LONG == SHORT -> " + (java.util.Calendar.LONG == java.util.Calendar.SHORT));
// => LONG == SHORT -> false
System.out.println("月份长名 -> " + calLong.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG, java.util.Locale.US));
// => 月份长名 -> June
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#LONG}}

## 参见

- {{Jref java.util.Calendar#LONG_FORMAT}}：等价的格式样式，值为 2
- {{Jref java.util.Calendar#SHORT}}：短名称样式，值为 1
- {{Jref java.util.Calendar#getDisplayName}}：按指定样式取某个字段的显示名称
- {{Jref java.util.Calendar#getDisplayNames}}：取某个字段的全部显示名称到值的映射
- [`Calendar`](../index.md)：这个类型的全部成员
