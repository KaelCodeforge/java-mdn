---
title: getAvailableCalendarTypes()
compat: java.util.Calendar#getAvailableCalendarTypes
generated: true
---

# getAvailableCalendarTypes()

`Calendar` 的 `getAvailableCalendarTypes` 是静态方法，不接收参数，返回 `Set<String>`。

```java
public static Set<String> getAvailableCalendarTypes()
```

> 规范原文：Returns an unmodifiable Set containing all calendar types supported by Calendar in the runtime environment. The available calendar types can be used for the &lt;a href="Locale.html#def_locale_extension"&gt;Unicode locale extensions&lt;/a&gt;. The Set returned contains at least "gregory". The calendar types don't include aliases, such as "gregorian" for "gregory"

## 返回值

an unmodifiable Set containing all available calendar types

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getAvailableCalendarTypes}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员