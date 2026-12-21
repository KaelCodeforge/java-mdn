---
title: MILLISECOND
compat: java.util.Calendar#MILLISECOND
---

# MILLISECOND

```java
public static final int MILLISECOND
```

## 描述

`Calendar` 中表示一秒内的毫秒的字段编号，值为 `14`。`get(Calendar.MILLISECOND)` 取出该字段，`set(Calendar.MILLISECOND, value)` 设置它；例如时刻 22:04:15.250 时，`MILLISECOND` 字段的值为 `250`。

## 字段值

类型 `int`，`final` 常量，值 `14`，是传给 `get` / `set` 的字段编号。该字段表示一秒内的毫秒，正常取值是 0..999；给 `set` 传入超出范围的值时，宽松模式下由日历重新归一化到其他字段，非宽松模式下抛 `IllegalArgumentException`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#millisecond-basic -->
```java
java.util.Calendar calMs = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calMs.clear();
calMs.set(2024, java.util.Calendar.JUNE, 15, 22, 4, 15);
calMs.set(java.util.Calendar.MILLISECOND, 250);
System.out.println("MILLISECOND = " + java.util.Calendar.MILLISECOND);
// => MILLISECOND = 14
System.out.println("get(MILLISECOND) = " + calMs.get(java.util.Calendar.MILLISECOND));
// => get(MILLISECOND) = 250
calMs.set(java.util.Calendar.MILLISECOND, 999);
System.out.println("set(MILLISECOND, 999) 后 get(MILLISECOND) = " + calMs.get(java.util.Calendar.MILLISECOND));
// => set(MILLISECOND, 999) 后 get(MILLISECOND) = 999
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#MILLISECOND}}

## 参见

- {{Jref java.util.Calendar#get}}：用 `Calendar.MILLISECOND` 读取字段
- {{Jref java.util.Calendar#set}}：用 `Calendar.MILLISECOND` 设置字段
- {{Jref java.util.Calendar#HOUR_OF_DAY}}：24 小时制的小时字段
- {{Jref java.util.Calendar#clear}}：清空所有字段后从零开始设置
- [`Calendar`](../index.md)：这个类型的全部成员
