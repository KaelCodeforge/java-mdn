---
title: computeFields()
compat: java.util.GregorianCalendar#computeFields
---

# computeFields()

```java
protected void computeFields()
```

## 描述

`GregorianCalendar` 的 **`computeFields`** 是受保护的钩子方法，把时间值（自纪元起的毫秒偏移量）转换成日历字段值。

它**不会**先重新计算时间值：要从日历字段反算时间、再同步字段，应调用 `Calendar.complete()`。这个方法覆写 `Calendar.computeFields`，供子类在自定义计算流程时调用，普通代码通过 `get` 等方法间接触发它。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#computeFields-basic -->
```java
ExposedCalendar fieldsCal = new ExposedCalendar();
fieldsCal.setTimeInMillis(0L);
fieldsCal.computeFieldsNow();
System.out.println("从毫秒 0 计算字段 -> " + fieldsCal.get(Calendar.YEAR) + "-"
        + (fieldsCal.get(Calendar.MONTH) + 1) + "-" + fieldsCal.get(Calendar.DAY_OF_MONTH) + " "
        + fieldsCal.get(Calendar.HOUR_OF_DAY) + ":" + fieldsCal.get(Calendar.MINUTE));
// => 从毫秒 0 计算字段 -> 1970-1-1 0:0
```
<!-- /doctest -->

示例用子类暴露受保护的 `computeFields`，把时间值设为毫秒 `0`（即 1970-01-01 00:00:00 UTC）后直接计算字段，读出的日期时间正是 `1970-1-1 0:0`。

## 版本兼容性

{{Compat java.util.GregorianCalendar#computeFields}}

## 参见

- {{Jref java.util.GregorianCalendar#computeTime}}：反方向，把字段换算成时间值
- {{Jref java.util.Calendar#complete}}：先补全时间再补全字段的完整同步方法
- {{Jref java.util.Calendar#getTimeInMillis}}：读取时间值
- [`GregorianCalendar`](../index.md)：这个类型的全部成员
