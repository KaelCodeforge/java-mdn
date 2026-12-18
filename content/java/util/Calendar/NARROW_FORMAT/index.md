---
title: NARROW_FORMAT
compat: java.util.Calendar#NARROW_FORMAT
---

# NARROW_FORMAT

```java
public static final int NARROW_FORMAT
```

## 描述

`getDisplayName` 与 `getDisplayNames` 的样式说明符，表示用于**格式**（format）上下文的窄名称，值为 `4`。窄名称通常只有一个字符，例如星期的 `M`、`T`，月份的 `J`、`F`。

## 字段值

类型 `int`，`final` 常量，值 `4`。窄名称常来自排版上的单字母缩写，不同月份或星期可能同名（如一月、六月、七月都以 `J` 开头），所以不适合用于需要唯一识别名称的场合。独立上下文用 `NARROW_STANDALONE`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#narrow-format-basic -->
```java
java.util.Calendar calNf = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calNf.clear();
calNf.set(2024, java.util.Calendar.JUNE, 15);
System.out.println("NARROW_FORMAT = " + java.util.Calendar.NARROW_FORMAT);
// => NARROW_FORMAT = 4
System.out.println("月份窄名 -> " + calNf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.NARROW_FORMAT, java.util.Locale.US));
// => 月份窄名 -> J
System.out.println("星期窄名 -> " + calNf.getDisplayName(java.util.Calendar.DAY_OF_WEEK, java.util.Calendar.NARROW_FORMAT, java.util.Locale.US));
// => 星期窄名 -> S
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#NARROW_FORMAT}}

## 参见

- {{Jref java.util.Calendar#NARROW_STANDALONE}}：独立上下文下的窄名称
- {{Jref java.util.Calendar#SHORT_FORMAT}}：格式上下文下的短名称
- {{Jref java.util.Calendar#LONG_FORMAT}}：格式上下文下的长名称
- {{Jref java.util.Calendar#getDisplayName}}：按指定样式取某个字段的显示名称
- [`Calendar`](../index.md)：这个类型的全部成员
