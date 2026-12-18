---
title: MINUTE
compat: java.util.Calendar#MINUTE
---

# MINUTE

```java
public static final int MINUTE
```

## 描述

`Calendar` 中表示一小时内的分钟的字段编号，值为 `12`。`get(Calendar.MINUTE)` 取出该字段，`set(Calendar.MINUTE, value)` 设置它；例如时刻 22:04:15.250 时，`MINUTE` 字段的值为 `4`。

## 字段值

类型 `int`，`final` 常量，值 `12`，是传给 `get` / `set` 的字段编号。该字段表示一小时内的分钟，正常取值是 0..59；给 `set` 传入超出范围的值时，宽松模式下由日历重新归一化到其他字段，非宽松模式下抛 `IllegalArgumentException`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#minute-basic -->
```java
java.util.Calendar calMin = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calMin.clear();
calMin.set(2024, java.util.Calendar.JUNE, 15, 22, 4, 15);
calMin.set(java.util.Calendar.MILLISECOND, 250);
System.out.println("MINUTE = " + java.util.Calendar.MINUTE);
// => MINUTE = 12
System.out.println("get(MINUTE) = " + calMin.get(java.util.Calendar.MINUTE));
// => get(MINUTE) = 4
calMin.set(java.util.Calendar.MINUTE, 59);
System.out.println("set(MINUTE, 59) 后 get(MINUTE) = " + calMin.get(java.util.Calendar.MINUTE));
// => set(MINUTE, 59) 后 get(MINUTE) = 59
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#MINUTE}}

## 参见

- {{Jref java.util.Calendar#get}}：用 `Calendar.MINUTE` 读取字段
- {{Jref java.util.Calendar#set}}：用 `Calendar.MINUTE` 设置字段
- {{Jref java.util.Calendar#HOUR_OF_DAY}}：24 小时制的小时字段
- {{Jref java.util.Calendar#clear}}：清空所有字段后从零开始设置
- [`Calendar`](../index.md)：这个类型的全部成员
