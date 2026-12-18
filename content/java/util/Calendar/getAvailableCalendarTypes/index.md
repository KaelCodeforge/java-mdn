---
title: getAvailableCalendarTypes()
compat: java.util.Calendar#getAvailableCalendarTypes
---

# getAvailableCalendarTypes()

```java
public static Set<String> getAvailableCalendarTypes()
```

## 描述

返回一个不可修改的 `Set`，包含运行时环境中 `Calendar` 支持的全部日历类型。这些类型名称可用于 Unicode 地区扩展，例如 `Locale` 的 `u-ca` 关键字。返回的集合至少包含 `"gregory"`，并且不包含别名，例如 `"gregory"` 的别名 `"gregorian"` 不会出现。

## 返回值

返回包含全部可用日历类型的不可修改 `Set<String>`，至少包含 `"gregory"`；尝试修改返回的集合会抛出 `UnsupportedOperationException`。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getAvailableCalendarTypes-basic -->
```java
Set<String> types = Calendar.getAvailableCalendarTypes();
System.out.println("包含 gregory = " + types.contains("gregory"));
// => 包含 gregory = true
System.out.println("包含别名 gregorian = " + types.contains("gregorian"));
// => 包含别名 gregorian = false
try {
    types.add("custom");
} catch (UnsupportedOperationException e) {
    System.out.println("集合不可修改 -> " + e.getClass().getSimpleName());
// => 集合不可修改 -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getAvailableCalendarTypes}}

## 参见

- {{Jref java.util.Calendar#getCalendarType}}：查询某个 `Calendar` 实例的日历类型
- {{Jref java.util.Calendar#getInstance}}：按地区和时区获取日历实例
- {{Jref java.util.Calendar#getAvailableLocales}}：获取支持的地区列表
- [`Calendar`](../index.md)：这个类型的全部成员
