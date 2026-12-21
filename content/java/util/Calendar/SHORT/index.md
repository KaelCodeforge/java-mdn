---
title: SHORT
compat: java.util.Calendar#SHORT
---

# SHORT

```java
public static final int SHORT
```

## 描述

`getDisplayName` 与 `getDisplayNames` 的样式说明符，表示短名称，等价于 `SHORT_FORMAT`，值为 `1`。适合在日历格子、表格这类空间有限的地方显示月份或星期。

## 字段值

类型 `int`，`final` 常量，值 `1`，与 `SHORT_FORMAT` 相等。它只影响显示名称的样式，不改变日历字段本身的值；同样的数值也是另一种枚举式常量空间里的值，传给需要样式说明符的方法时才有意义。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#short-basic -->
```java
java.util.Calendar calShort = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calShort.clear();
calShort.set(2024, java.util.Calendar.JUNE, 15);
System.out.println("SHORT = " + java.util.Calendar.SHORT);
// => SHORT = 1
System.out.println("SHORT == SHORT_FORMAT -> " + (java.util.Calendar.SHORT == java.util.Calendar.SHORT_FORMAT));
// => SHORT == SHORT_FORMAT -> true
System.out.println("SHORT == LONG -> " + (java.util.Calendar.SHORT == java.util.Calendar.LONG));
// => SHORT == LONG -> false
System.out.println("月份短名 -> " + calShort.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT, java.util.Locale.US));
// => 月份短名 -> Jun
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#SHORT}}

## 参见

- {{Jref java.util.Calendar#SHORT_FORMAT}}：等价的格式样式，值为 1
- {{Jref java.util.Calendar#LONG}}：长名称样式，值为 2
- {{Jref java.util.Calendar#getDisplayName}}：按指定样式取某个字段的显示名称
- {{Jref java.util.Calendar#getDisplayNames}}：取某个字段的全部显示名称到值的映射
- [`Calendar`](../index.md)：这个类型的全部成员
