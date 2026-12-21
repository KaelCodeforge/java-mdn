---
title: TUESDAY
compat: java.util.Calendar#TUESDAY
---

# TUESDAY

```java
public static final int TUESDAY
```

## 描述

`Calendar.DAY_OF_WEEK` 字段的取值常量，表示星期二，值为 `3`。`Calendar` 把一周从 `SUNDAY`（1）排到 `SATURDAY`（7），`get(Calendar.DAY_OF_WEEK)` 返回的就是其中一个常量。

## 字段值

类型 `int`，`static final` 常量，值 `3`，是 `Calendar.DAY_OF_WEEK` 字段的取值。注意字段编号 `Calendar.DAY_OF_WEEK` 本身的值是 `7`，与星期几的取值是两回事；星期二比 `SUNDAY` 大 2。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#tuesday-basic -->
```java
Calendar tuesdayCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
tuesdayCal.clear();
tuesdayCal.set(2024, Calendar.JUNE, 18);
System.out.println("Calendar.TUESDAY = " + Calendar.TUESDAY);
// => Calendar.TUESDAY = 3
System.out.println("2024-06-18 的 DAY_OF_WEEK = " + tuesdayCal.get(Calendar.DAY_OF_WEEK));
// => 2024-06-18 的 DAY_OF_WEEK = 3
System.out.println("2024-06-18 是周二 -> " + (tuesdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.TUESDAY));
// => 2024-06-18 是周二 -> true
tuesdayCal.set(2024, Calendar.JUNE, 19);
System.out.println("2024-06-19 是周二 -> " + (tuesdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.TUESDAY));
// => 2024-06-19 是周二 -> false
System.out.println("TUESDAY == SUNDAY + 2 -> " + (Calendar.TUESDAY == Calendar.SUNDAY + 2));
// => TUESDAY == SUNDAY + 2 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#TUESDAY}}

## 参见

- {{Jref java.util.Calendar#DAY_OF_WEEK}}：读取或设置星期几时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.DAY_OF_WEEK` 取出星期值
- {{Jref java.util.Calendar#set}}：用 `Calendar.TUESDAY` 设置星期几
- {{Jref java.util.Calendar#WEDNESDAY}}：后一天的常量

- [`Calendar`](../index.md)：这个类型的全部成员
