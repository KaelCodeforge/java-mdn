---
title: SECOND
compat: java.util.Calendar#SECOND
---

# SECOND

```java
public static final int SECOND
```

## 描述

`Calendar` 中表示一分钟内的秒的字段编号，值为 `13`。`get(Calendar.SECOND)` 取出该字段，`set(Calendar.SECOND, value)` 设置它；例如时刻 22:04:15.250 时，`SECOND` 字段的值为 `15`。

## 字段值

类型 `int`，`final` 常量，值 `13`，是传给 `get` / `set` 的字段编号。该字段表示一分钟内的秒，正常取值是 0..59；给 `set` 传入超出范围的值时，宽松模式下由日历重新归一化到其他字段，非宽松模式下抛 `IllegalArgumentException`。

## 示例

<!-- doctest java/util/Calendar/CalendarConstants.java#second-basic -->
```java
java.util.Calendar calSec = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
calSec.clear();
calSec.set(2024, java.util.Calendar.JUNE, 15, 22, 4, 15);
calSec.set(java.util.Calendar.MILLISECOND, 250);
System.out.println("SECOND = " + java.util.Calendar.SECOND);
// => SECOND = 13
System.out.println("get(SECOND) = " + calSec.get(java.util.Calendar.SECOND));
// => get(SECOND) = 15
calSec.set(java.util.Calendar.SECOND, 30);
System.out.println("set(SECOND, 30) 后 get(SECOND) = " + calSec.get(java.util.Calendar.SECOND));
// => set(SECOND, 30) 后 get(SECOND) = 30
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#SECOND}}

## 参见

- {{Jref java.util.Calendar#get}}：用 `Calendar.SECOND` 读取字段
- {{Jref java.util.Calendar#set}}：用 `Calendar.SECOND` 设置字段
- {{Jref java.util.Calendar#HOUR_OF_DAY}}：24 小时制的小时字段
- {{Jref java.util.Calendar#clear}}：清空所有字段后从零开始设置
- [`Calendar`](../index.md)：这个类型的全部成员
