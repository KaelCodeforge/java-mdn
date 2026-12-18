---
title: SHORT_FORMAT
compat: java.util.Calendar#SHORT_FORMAT
---

# SHORT_FORMAT

```java
public static final int SHORT_FORMAT
```

## 描述

`getDisplayName` 与 `getDisplayNames` 的样式说明符，表示用于**格式**（format）上下文的短名称，值为 `1`。它和 `SHORT` 等价，常出现在「六月 15 日」这类日期文本里。

## 字段值

类型 `int`，`final` 常量，值 `1`。所谓格式上下文，是名称嵌在日期文本中、受上下文影响的形态，例如俄语里月份会变成属格 `июн`；与之相对的独立上下文用 `SHORT_STANDALONE`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#short-format-basic -->
```java
java.util.Calendar calSf = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calSf.clear();
calSf.set(2024, java.util.Calendar.JUNE, 15);
java.util.Locale ruShort = java.util.Locale.forLanguageTag("ru");
System.out.println("SHORT_FORMAT = " + java.util.Calendar.SHORT_FORMAT);
// => SHORT_FORMAT = 1
System.out.println("英文月份短名 -> " + calSf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_FORMAT, java.util.Locale.US));
// => 英文月份短名 -> Jun
System.out.println("俄语格式短名 -> " + calSf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_FORMAT, ruShort));
// => 俄语格式短名 -> июн
System.out.println("俄语独立短名 -> " + calSf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_STANDALONE, ruShort));
// => 俄语独立短名 -> Июнь
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#SHORT_FORMAT}}

## 参见

- {{Jref java.util.Calendar#SHORT}}：等价的样式说明符
- {{Jref java.util.Calendar#SHORT_STANDALONE}}：独立上下文下的短名称
- {{Jref java.util.Calendar#LONG_FORMAT}}：格式上下文下的长名称
- {{Jref java.util.Calendar#getDisplayName}}：按指定样式取某个字段的显示名称
- [`Calendar`](../index.md)：这个类型的全部成员
