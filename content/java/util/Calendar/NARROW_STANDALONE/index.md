---
title: NARROW_STANDALONE
compat: java.util.Calendar#NARROW_STANDALONE
---

# NARROW_STANDALONE

```java
public static final int NARROW_STANDALONE
```

## 描述

`getDisplayName` 与 `getDisplayNames` 的样式说明符，表示**独立**（standalone）上下文中的窄名称，值为 `32772`。窄名称通常只有一个字符，例如星期一的 `M`。

## 字段值

类型 `int`，`final` 常量，值 `32772`，等于 `NARROW_FORMAT | 0x8000`。`0x8000` 是独立上下文的标志位：名称不嵌在日期文本里，而是单独出现，如日历列头。只有名称在不同语法上下文中会变形的语言才会看到它与 `NARROW_FORMAT` 的差别。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#narrow-standalone-basic -->
```java
java.util.Calendar calNs = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calNs.clear();
calNs.set(2024, java.util.Calendar.JUNE, 15);
System.out.println("NARROW_STANDALONE = " + java.util.Calendar.NARROW_STANDALONE);
// => NARROW_STANDALONE = 32772
System.out.println("等于 NARROW_FORMAT | 0x8000 -> "
        + (java.util.Calendar.NARROW_STANDALONE == (java.util.Calendar.NARROW_FORMAT | 0x8000)));
// => 等于 NARROW_FORMAT | 0x8000 -> true
System.out.println("月份窄名 -> " + calNs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.NARROW_STANDALONE, java.util.Locale.US));
// => 月份窄名 -> J
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#NARROW_STANDALONE}}

## 参见

- {{Jref java.util.Calendar#NARROW_FORMAT}}：格式上下文下的窄名称
- {{Jref java.util.Calendar#SHORT_STANDALONE}}：独立上下文下的短名称
- {{Jref java.util.Calendar#LONG_STANDALONE}}：独立上下文下的长名称
- {{Jref java.util.Calendar#getDisplayName}}：按指定样式取某个字段的显示名称
- [`Calendar`](../index.md)：这个类型的全部成员
