---
title: toString()
compat: java.util.Calendar#toString
---

# toString()

```java
public String toString()
```

## 描述

`Calendar` 的 **`toString()`** 方法返回当前日历的字符串表示。文档说明它只用于调试，返回格式可能随实现不同而变化；返回值可能为空字符串，但绝不会是 `null`。

由于格式属于实现细节（不同子类、不同实现都可能不同），不要解析这个字符串来获取日历数据，需要值时请用对应的 getter。

## 返回值

返回 `String`，表示当前日历的状态；结果不为 `null`。`Calendar` 的默认实现以“类名加左方括号”开头、以右方括号结尾，列出 `time`、`areFieldsSet`、`areAllFieldsSet`、`lenient`、`zone`、一周起始日、第一周最少天数以及各日历字段的当前值和是否已设置。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#toString-basic -->
```java
Calendar strCal = utc();
strCal.clear();
strCal.set(2024, Calendar.MARCH, 15);
String text = strCal.toString();
System.out.println("toString() 非 null -> " + (text != null));
// => toString() 非 null -> true
System.out.println("以类名和 [ 开头 -> " + text.startsWith("java.util.GregorianCalendar["));
// => 以类名和 [ 开头 -> true
System.out.println("包含 YEAR=2024 -> " + text.contains("YEAR=2024"));
// => 包含 YEAR=2024 -> true
System.out.println("包含 MONTH=2 -> " + text.contains("MONTH=2"));
// => 包含 MONTH=2 -> true
System.out.println("以 ] 结尾 -> " + text.endsWith("]"));
// => 以 ] 结尾 -> true
System.out.println("未计算时间时显示 time=? -> " + text.contains("time=?"));
// => 未计算时间时显示 time=? -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#toString}}

## 参见

- {{Jref java.util.Calendar#getTimeInMillis}} —— 读取时间值
- {{Jref java.util.Calendar#get}} —— 读取指定字段
- [`Calendar`](../index.md) —— 这个类型的全部成员
