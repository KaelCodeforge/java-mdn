---
title: SHORT_STANDALONE
compat: java.util.Calendar#SHORT_STANDALONE
---

# SHORT_STANDALONE

```java
public static final int SHORT_STANDALONE
```

## 描述

`getDisplayName` 与 `getDisplayNames` 的样式说明符，表示**独立**（standalone）上下文中的短名称，值为 `32769`。适合日历列头这类单独出现的月份缩写。

## 字段值

类型 `int`，`final` 常量，值 `32769`，等于 `SHORT_FORMAT | 0x8000`（也等于 `SHORT | 0x8000`）。`0x8000` 是独立上下文的标志位：名称单独出现、不嵌入日期句子，因此不受语法格变化影响。例如俄语的月份短名在格式上下文是 `июн`，独立上下文是主格 `Июнь`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#short-standalone-basic -->
```java
java.util.Calendar calSs = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calSs.clear();
calSs.set(2024, java.util.Calendar.JUNE, 15);
java.util.Locale ruSs = java.util.Locale.forLanguageTag("ru");
System.out.println("SHORT_STANDALONE = " + java.util.Calendar.SHORT_STANDALONE);
// => SHORT_STANDALONE = 32769
System.out.println("等于 SHORT_FORMAT | 0x8000 -> "
        + (java.util.Calendar.SHORT_STANDALONE == (java.util.Calendar.SHORT_FORMAT | 0x8000)));
// => 等于 SHORT_FORMAT | 0x8000 -> true
System.out.println("俄语格式短名 -> " + calSs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_FORMAT, ruSs));
// => 俄语格式短名 -> июн
System.out.println("俄语独立短名 -> " + calSs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_STANDALONE, ruSs));
// => 俄语独立短名 -> Июнь
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#SHORT_STANDALONE}}

## 参见

- {{Jref java.util.Calendar#SHORT_FORMAT}}：格式上下文下的短名称
- {{Jref java.util.Calendar#LONG_STANDALONE}}：独立上下文下的长名称
- {{Jref java.util.Calendar#NARROW_STANDALONE}}：独立上下文下的窄名称
- {{Jref java.util.Calendar#getDisplayName}}：按指定样式取某个字段的显示名称
- [`Calendar`](../index.md)：这个类型的全部成员
