---
title: WEDNESDAY
compat: java.util.Calendar#WEDNESDAY
---

# WEDNESDAY

```java
public static final int WEDNESDAY
```

## 描述

`Calendar.DAY_OF_WEEK` 字段的取值常量，表示星期三，值为 `4`。`Calendar` 把一周从 `SUNDAY`（1）排到 `SATURDAY`（7），`get(Calendar.DAY_OF_WEEK)` 返回的就是其中一个常量。

## 字段值

类型 `int`，`static final` 常量，值 `4`，是 `Calendar.DAY_OF_WEEK` 字段的取值。注意字段编号 `Calendar.DAY_OF_WEEK` 本身的值是 `7`，与星期几的取值是两回事；星期三比 `TUESDAY` 大 1。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#wednesday-basic -->
```java
Calendar wednesdayCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
wednesdayCal.clear();
wednesdayCal.set(2024, Calendar.JUNE, 19);
System.out.println("Calendar.WEDNESDAY = " + Calendar.WEDNESDAY);
// => Calendar.WEDNESDAY = 4
System.out.println("2024-06-19 的 DAY_OF_WEEK = " + wednesdayCal.get(Calendar.DAY_OF_WEEK));
// => 2024-06-19 的 DAY_OF_WEEK = 4
System.out.println("2024-06-19 是周三 -> " + (wednesdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.WEDNESDAY));
// => 2024-06-19 是周三 -> true
wednesdayCal.set(2024, Calendar.JUNE, 20);
System.out.println("2024-06-20 是周三 -> " + (wednesdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.WEDNESDAY));
// => 2024-06-20 是周三 -> false
System.out.println("WEDNESDAY == TUESDAY + 1 -> " + (Calendar.WEDNESDAY == Calendar.TUESDAY + 1));
// => WEDNESDAY == TUESDAY + 1 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#WEDNESDAY}}

## 参见

- {{Jref java.util.Calendar#DAY_OF_WEEK}}：读取或设置星期几时使用的字段编号
- {{Jref java.util.Calendar#get}}：用 `Calendar.DAY_OF_WEEK` 取出星期值
- {{Jref java.util.Calendar#set}}：用 `Calendar.WEDNESDAY` 设置星期几
- {{Jref java.util.Calendar#THURSDAY}}：后一天的常量

- [`Calendar`](../index.md)：这个类型的全部成员
