---
title: LONG_FORMAT
compat: java.util.Calendar#LONG_FORMAT
---

# LONG_FORMAT

```java
public static final int LONG_FORMAT
```

## 描述

`getDisplayName` 与 `getDisplayNames` 的样式说明符，表示用于**格式**（format）上下文的长名称，值为 `2`。它和 `LONG` 等价，常出现在「六月 2024」这类日期文本里。

## 字段值

类型 `int`，`final` 常量，值 `2`。名称会按语法上下文变形，例如俄语里月份是属格 `июня`；单独作为标题或表头时用独立上下文 `LONG_STANDALONE`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#long-format-basic -->
```java
java.util.Calendar calLf = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calLf.clear();
calLf.set(2024, java.util.Calendar.JUNE, 15);
java.util.Locale ruLong = java.util.Locale.forLanguageTag("ru");
System.out.println("LONG_FORMAT = " + java.util.Calendar.LONG_FORMAT);
// => LONG_FORMAT = 2
System.out.println("英文月份长名 -> " + calLf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));
// => 英文月份长名 -> June
System.out.println("俄语格式长名 -> " + calLf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, ruLong));
// => 俄语格式长名 -> июня
System.out.println("俄语独立长名 -> " + calLf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_STANDALONE, ruLong));
// => 俄语独立长名 -> Июнь
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#LONG_FORMAT}}

## 参见

- {{Jref java.util.Calendar#LONG}}：等价的样式说明符
- {{Jref java.util.Calendar#LONG_STANDALONE}}：独立上下文下的长名称
- {{Jref java.util.Calendar#SHORT_FORMAT}}：格式上下文下的短名称
- {{Jref java.util.Calendar#getDisplayName}}：按指定样式取某个字段的显示名称
- [`Calendar`](../index.md)：这个类型的全部成员
