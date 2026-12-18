---
title: FIELD_COUNT
compat: java.util.Calendar#FIELD_COUNT
---

# FIELD_COUNT

```java
public static final int FIELD_COUNT
```

## 描述

`get` 和 `set` 能识别的不同字段的数量。字段编号的范围是 `0..FIELD_COUNT-1`。

## 字段值

类型 `int`，`final` 常量，值 `17`。日历字段编号从 `ERA`（`0`）连续排到 `DST_OFFSET`（`16`），共 17 个不同编号；`DATE` 与 `DAY_OF_MONTH` 共用编号 `5`，所以常量个数比 `FIELD_COUNT` 多一个。

`FIELD_COUNT` 本身不是合法的字段编号，合法编号的最大值是 `FIELD_COUNT - 1`，也就是 `DST_OFFSET`。子类实现内部数组（如 `fields`）时用它确定数组长度。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#field_count-basic -->
```java
Calendar calFc = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
calFc.clear();
calFc.set(2024, Calendar.JUNE, 15);
System.out.println("FIELD_COUNT = " + Calendar.FIELD_COUNT);
// => FIELD_COUNT = 17
System.out.println("ERA = " + Calendar.ERA + "，DST_OFFSET = " + Calendar.DST_OFFSET);
// => ERA = 0，DST_OFFSET = 16
System.out.println("最后一个合法字段编号 = FIELD_COUNT - 1 = " + (Calendar.FIELD_COUNT - 1));
// => 最后一个合法字段编号 = FIELD_COUNT - 1 = 16
System.out.println("DST_OFFSET 就是最后一个 -> " + (Calendar.DST_OFFSET == Calendar.FIELD_COUNT - 1));
// => DST_OFFSET 就是最后一个 -> true
System.out.println("2024-06-15 的 DAY_OF_YEAR = " + calFc.get(Calendar.DAY_OF_YEAR) + "（DAY_OF_YEAR = 6，在合法范围内）");
// => 2024-06-15 的 DAY_OF_YEAR = 167（DAY_OF_YEAR = 6，在合法范围内）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#FIELD_COUNT}}

## 参见

- {{Jref java.util.Calendar#ERA}}：第一个字段编号，值为 0
- {{Jref java.util.Calendar#DST_OFFSET}}：最后一个字段编号，值为 16
- {{Jref java.util.Calendar#fields}}：保存各字段值的数组，长度与 `FIELD_COUNT` 一致
- {{Jref java.util.Calendar#get}}：读取字段
- {{Jref java.util.Calendar#set}}：设置字段
- [`Calendar`](../index.md)：这个类型的全部成员
