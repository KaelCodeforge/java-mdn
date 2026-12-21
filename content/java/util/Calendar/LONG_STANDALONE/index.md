---
title: LONG_STANDALONE
compat: java.util.Calendar#LONG_STANDALONE
---

# LONG_STANDALONE

```java
public static final int LONG_STANDALONE
```

## 描述

`getDisplayName` 与 `getDisplayNames` 的样式说明符，表示**独立**（standalone）上下文中的长名称，值为 `32770`。适合标题、表头这种单独出现的完整月份或星期名称。

## 字段值

类型 `int`，`final` 常量，值 `32770`，等于 `LONG_FORMAT | 0x8000`（也等于 `LONG | 0x8000`）。`0x8000` 是独立上下文的标志位：名称单独出现、不嵌入日期句子。例如俄语的月份长名在格式上下文是属格 `июня`，独立上下文是主格 `Июнь`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#long-standalone-basic -->
```java
java.util.Calendar calLs = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calLs.clear();
calLs.set(2024, java.util.Calendar.JUNE, 15);
java.util.Locale ruLs = java.util.Locale.forLanguageTag("ru");
System.out.println("LONG_STANDALONE = " + java.util.Calendar.LONG_STANDALONE);
// => LONG_STANDALONE = 32770
System.out.println("等于 LONG_FORMAT | 0x8000 -> "
        + (java.util.Calendar.LONG_STANDALONE == (java.util.Calendar.LONG_FORMAT | 0x8000)));
// => 等于 LONG_FORMAT | 0x8000 -> true
System.out.println("俄语格式长名 -> " + calLs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, ruLs));
// => 俄语格式长名 -> июня
System.out.println("俄语独立长名 -> " + calLs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_STANDALONE, ruLs));
// => 俄语独立长名 -> Июнь
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#LONG_STANDALONE}}

## 参见

- {{Jref java.util.Calendar#LONG_FORMAT}}：格式上下文下的长名称
- {{Jref java.util.Calendar#SHORT_STANDALONE}}：独立上下文下的短名称
- {{Jref java.util.Calendar#NARROW_STANDALONE}}：独立上下文下的窄名称
- {{Jref java.util.Calendar#getDisplayName}}：按指定样式取某个字段的显示名称
- [`Calendar`](../index.md)：这个类型的全部成员
