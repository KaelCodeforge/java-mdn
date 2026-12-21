---
title: THURSDAY
compat: java.util.Calendar#THURSDAY
---

# THURSDAY

```java
public static final int THURSDAY
```

## 描述

`Calendar.DAY_OF_WEEK` 字段的取值常量，表示星期四，值为 `5`。`Calendar` 把一周从 `SUNDAY`（1）排到 `SATURDAY`（7），`get(Calendar.DAY_OF_WEEK)` 返回的就是其中一个常量，可用于与日期比较或设置星期。

## 字段值

类型 `int`，`static final` 常量，值 `5`，是 `Calendar.DAY_OF_WEEK` 字段的取值。注意字段编号 `Calendar.DAY_OF_WEEK` 本身的值是 `7`，与星期几的取值是两回事；星期四比 `SUNDAY` 大 4。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#thursday-basic -->
```java
Calendar thursdayCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
thursdayCal.clear();
thursdayCal.set(2024, Calendar.JUNE, 20);
System.out.println("Calendar.THURSDAY = " + Calendar.THURSDAY);
// => Calendar.THURSDAY = 5
System.out.println("2024-06-20 的 DAY_OF_WEEK = " + thursdayCal.get(Calendar.DAY_OF_WEEK));
// => 2024-06-20 的 DAY_OF_WEEK = 5
System.out.println("2024-06-20 是周四 -> " + (thursdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.THURSDAY));
// => 2024-06-20 是周四 -> true
thursdayCal.set(2024, Calendar.JUNE, 19);
System.out.println("2024-06-19 是周四 -> " + (thursdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.THURSDAY));
// => 2024-06-19 是周四 -> false
System.out.println("THURSDAY == SUNDAY + 4 -> " + (Calendar.THURSDAY == Calendar.SUNDAY + 4));
// => THURSDAY == SUNDAY + 4 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#THURSDAY}}

## 参见

- {{Jref java.util.Calendar#DAY_OF_WEEK}}：读取或设置星期几时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.DAY_OF_WEEK` 取出星期值
- {{Jref java.util.Calendar#set}}：用 `Calendar.THURSDAY` 设置星期几
- {{Jref java.util.Calendar#WEDNESDAY}}：前一天的常量

- [`Calendar`](../index.md)：这个类型的全部成员
