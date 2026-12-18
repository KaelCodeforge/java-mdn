---
title: getAvailableLocales()
compat: java.util.Calendar#getAvailableLocales
---

# getAvailableLocales()

```java
public static Locale[] getAvailableLocales()
```

## 描述

返回一个 `Locale` 数组，列出本类的 {{Jref java.util.Calendar#getInstance}} 方法可以为其返回本地化日历实例的所有地区。返回的数组至少包含一个与 `Locale.US` 相等的实例。

## 返回值

返回本地化 `Calendar` 实例可用的地区数组，类型为 `Locale[]`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getAvailableLocales-basic -->
```java
Locale[] locales = Calendar.getAvailableLocales();
System.out.println("数量大于 0 = " + (locales.length > 0));
// => 数量大于 0 = true
System.out.println("包含 Locale.US = " + Arrays.asList(locales).contains(Locale.US));
// => 包含 Locale.US = true
Calendar usCalendar = Calendar.getInstance(Locale.US);
System.out.println("Calendar.getInstance(Locale.US) 非空 = " + (usCalendar != null));
// => Calendar.getInstance(Locale.US) 非空 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getAvailableLocales}}

## 参见

- {{Jref java.util.Calendar#getInstance}}：按地区与时区获取日历实例
- {{Jref java.util.Calendar#getAvailableCalendarTypes}}：获取支持的日历类型
- [`Calendar`](../index.md)：这个类型的全部成员
