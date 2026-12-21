---
title: computeTime()
compat: java.util.Calendar#computeTime
---

# computeTime()

```java
protected abstract void computeTime()
```

## 描述

把当前 `fields[]` 中的日历字段值转换为毫秒时间值。本方法是受保护的抽象方法，具体的换算规则由日历子类实现，例如 `GregorianCalendar` 会按公历规则把年月日时分秒换算成距纪元的毫秒数。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#computeTime-basic -->
```java
class TimeComputeProbe extends GregorianCalendar {
    TimeComputeProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
    void syncTimeFromFields() { computeTime(); }
}
TimeComputeProbe computeTimeCal = new TimeComputeProbe();
computeTimeCal.clear();
computeTimeCal.set(2024, Calendar.JUNE, 15);
computeTimeCal.syncTimeFromFields();
System.out.println("2024-06-15 00:00:00 UTC 的毫秒时间值 = " + computeTimeCal.getTimeInMillis());
// => 2024-06-15 00:00:00 UTC 的毫秒时间值 = 1718409600000
computeTimeCal.set(Calendar.DAY_OF_MONTH, 16);
computeTimeCal.syncTimeFromFields();
System.out.println("改成 16 日后 = " + computeTimeCal.getTimeInMillis());
// => 改成 16 日后 = 1718496000000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#computeTime}}

## 参见

- {{Jref java.util.Calendar#computeFields}}：由时间值计算字段
- {{Jref java.util.Calendar#complete}}：按需依次调用 `computeTime()` 与 `computeFields()`
- {{Jref java.util.Calendar#getTimeInMillis}}：读取换算后的毫秒时间值
- {{Jref java.util.Calendar#fields}}：参与换算的字段数组
- [`Calendar`](../index.md)：这个类型的全部成员
