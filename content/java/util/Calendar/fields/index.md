---
title: fields
compat: java.util.Calendar#fields
---

# fields

```java
protected int[] fields
```

## 描述

受保护字段，保存当前设置时间对应的日历字段值。它是一个长度等于 `FIELD_COUNT` 的 `int` 数组，下标就是字段编号，从 `ERA` 排列到 `DST_OFFSET`。

## 字段值

类型 `int[]`，访问级别为 `protected`，子类可以直接访问，数组长度为 `Calendar.FIELD_COUNT`（17）。`set()` 会把对应槽位写成指定值，`complete()` 或 `computeFields()` 会计算并填充全部槽位；字段未定义时槽位值为 0。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#fields-basic -->
```java
class FieldsProbe extends GregorianCalendar {
    FieldsProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
    int rawField(int field) { return fields[field]; }
    int fieldCount() { return fields.length; }
}
FieldsProbe fieldsCal = new FieldsProbe();
fieldsCal.clear();
System.out.println("fields 长度 = " + fieldsCal.fieldCount() + "，Calendar.FIELD_COUNT = " + Calendar.FIELD_COUNT);
// => fields 长度 = 17，Calendar.FIELD_COUNT = 17
System.out.println("clear 后 fields[YEAR] = " + fieldsCal.rawField(Calendar.YEAR));
// => clear 后 fields[YEAR] = 0
fieldsCal.set(2024, Calendar.JUNE, 15);
System.out.println("set 后 fields[YEAR]/[MONTH]/[DAY_OF_MONTH] = " + fieldsCal.rawField(Calendar.YEAR) + "/"
        + fieldsCal.rawField(Calendar.MONTH) + "/" + fieldsCal.rawField(Calendar.DAY_OF_MONTH));
// => set 后 fields[YEAR]/[MONTH]/[DAY_OF_MONTH] = 2024/5/15
System.out.println("尚未计算时 fields[DAY_OF_WEEK] = " + fieldsCal.rawField(Calendar.DAY_OF_WEEK));
// => 尚未计算时 fields[DAY_OF_WEEK] = 0
System.out.println("get(DAY_OF_WEEK) = " + fieldsCal.get(Calendar.DAY_OF_WEEK)
        + "，之后 fields[DAY_OF_WEEK] = " + fieldsCal.rawField(Calendar.DAY_OF_WEEK));
// => get(DAY_OF_WEEK) = 7，之后 fields[DAY_OF_WEEK] = 7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#fields}}

## 参见

- {{Jref java.util.Calendar#areFieldsSet}}：字段数组是否与时间值同步
- {{Jref java.util.Calendar#computeFields}}：由时间值计算字段数组
- {{Jref java.util.Calendar#get}}：按字段编号读取字段值
- {{Jref java.util.Calendar#FIELD_COUNT}}：字段总数

- [`Calendar`](../index.md)：这个类型的全部成员
