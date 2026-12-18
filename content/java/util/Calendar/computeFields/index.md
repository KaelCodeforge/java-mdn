---
title: computeFields()
compat: java.util.Calendar#computeFields
---

# computeFields()

```java
protected abstract void computeFields()
```

## 描述

把当前毫秒时间值转换为 `fields[]` 中的日历字段值。该方法用于在给日历设置新时间后同步字段值；它不会先重新计算时间值，如果希望先由字段算出时间再计算字段，应调用 `complete()`。本方法是受保护的抽象方法，由具体日历子类实现。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#computeFields-basic -->
```java
class FieldsComputeProbe extends GregorianCalendar {
    FieldsComputeProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
    int rawField(int field) { return fields[field]; }
    void setRawTime(long millis) { time = millis; isTimeSet = true; areFieldsSet = false; }
    void syncFieldsFromTime() { computeFields(); }
}
FieldsComputeProbe computeFieldsCal = new FieldsComputeProbe();
computeFieldsCal.clear();
computeFieldsCal.setRawTime(0L);
computeFieldsCal.syncFieldsFromTime();
System.out.println("时间值 0 经 computeFields 得到 -> " + computeFieldsCal.rawField(Calendar.YEAR) + "-"
        + (computeFieldsCal.rawField(Calendar.MONTH) + 1) + "-"
        + computeFieldsCal.rawField(Calendar.DAY_OF_MONTH) + " "
        + computeFieldsCal.rawField(Calendar.HOUR_OF_DAY) + ":"
        + computeFieldsCal.rawField(Calendar.MINUTE));
// => 时间值 0 经 computeFields 得到 -> 1970-1-1 0:0
System.out.println("DAY_OF_WEEK = " + computeFieldsCal.rawField(Calendar.DAY_OF_WEEK)
        + "，Calendar.THURSDAY = " + Calendar.THURSDAY);
// => DAY_OF_WEEK = 5，Calendar.THURSDAY = 5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#computeFields}}

## 参见

- {{Jref java.util.Calendar#computeTime}}：由字段计算时间值
- {{Jref java.util.Calendar#complete}}：按需依次调用 `computeTime()` 与 `computeFields()`
- {{Jref java.util.Calendar#fields}}：被填充的字段数组
- {{Jref java.util.Calendar#areFieldsSet}}：字段是否已与时间同步
- [`Calendar`](../index.md)：这个类型的全部成员
