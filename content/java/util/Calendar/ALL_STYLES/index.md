---
title: ALL_STYLES
compat: java.util.Calendar#ALL_STYLES
---

# ALL_STYLES

```java
public static final int ALL_STYLES
```

## 描述

`getDisplayNames` 的样式说明符，表示返回所有样式的名称，例如同时给出 `"January"` 和 `"Jan"`。它只用作取显示名称时的 `style` 参数，不是 `get` / `set` 使用的字段编号。

## 字段值

类型 `int`，`final` 常量，值 `0`。

`getDisplayNames(int field, int style, Locale locale)` 的 `style` 参数可以传 `ALL_STYLES`、`SHORT`、`LONG`；传 `ALL_STYLES` 时返回的映射同时包含短名称与长名称。它恰好也是 `0`，而 `ERA`、`AM`、`JANUARY` 等常量的值同样是 `0`，但那些是字段编号或字段取值，这里只在样式参数的位置表示「全部样式」。对比：`SHORT` 为 `1`，`LONG` 为 `2`；只想要一种样式时用 `getDisplayName`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#all_styles-basic -->
```java
Calendar calAll = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calAll.clear();
calAll.set(2024, Calendar.JANUARY, 15);
System.out.println("ALL_STYLES = " + Calendar.ALL_STYLES);
// => ALL_STYLES = 0
System.out.println("SHORT = " + Calendar.SHORT + "，LONG = " + Calendar.LONG);
// => SHORT = 1，LONG = 2
Map<String, Integer> allStyles = calAll.getDisplayNames(Calendar.MONTH, Calendar.ALL_STYLES, Locale.US);
System.out.println("ALL_STYLES 包含 January -> " + allStyles.containsKey("January"));
// => ALL_STYLES 包含 January -> true
System.out.println("ALL_STYLES 包含 Jan -> " + allStyles.containsKey("Jan"));
// => ALL_STYLES 包含 Jan -> true
Map<String, Integer> longOnly = calAll.getDisplayNames(Calendar.MONTH, Calendar.LONG, Locale.US);
System.out.println("LONG 包含 January -> " + longOnly.containsKey("January") + "，包含 Jan -> " + longOnly.containsKey("Jan"));
// => LONG 包含 January -> true，包含 Jan -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#ALL_STYLES}}

## 参见

- {{Jref java.util.Calendar#getDisplayNames}}：`ALL_STYLES` 服务的成员
- {{Jref java.util.Calendar#getDisplayName}}：取单个具体样式的显示名
- {{Jref java.util.Calendar#SHORT}}：短样式说明符
- {{Jref java.util.Calendar#LONG}}：长样式说明符
- [`Calendar`](../index.md)：这个类型的全部成员
