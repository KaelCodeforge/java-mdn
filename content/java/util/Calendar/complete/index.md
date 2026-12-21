---
title: complete()
compat: java.util.Calendar#complete
---

# complete()

```java
protected void complete()
```

## 描述

补全日历字段中尚未设置的值。首先，如果时间值（距纪元的毫秒偏移）还没有由日历字段计算出来，就调用 `computeTime()`；然后调用 `computeFields()` 计算所有日历字段值。`get()` 等读取字段的操作内部会调用它。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#complete-basic -->
```java
class CompleteProbe extends GregorianCalendar {
    CompleteProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
    boolean fieldsSynced() { return areFieldsSet; }
    int rawField(int field) { return fields[field]; }
    void finishFields() { complete(); }
}
CompleteProbe completeCal = new CompleteProbe();
completeCal.clear();
completeCal.set(Calendar.YEAR, 2024);
completeCal.set(Calendar.MONTH, Calendar.JUNE);
completeCal.set(Calendar.DAY_OF_MONTH, 15);
System.out.println("complete 前 areFieldsSet = " + completeCal.fieldsSynced()
        + "，fields[DAY_OF_WEEK] = " + completeCal.rawField(Calendar.DAY_OF_WEEK));
// => complete 前 areFieldsSet = false，fields[DAY_OF_WEEK] = 0
completeCal.finishFields();
System.out.println("complete 后 areFieldsSet = " + completeCal.fieldsSynced()
        + "，fields[DAY_OF_WEEK] = " + completeCal.rawField(Calendar.DAY_OF_WEEK));
// => complete 后 areFieldsSet = true，fields[DAY_OF_WEEK] = 7
System.out.println("时间值 = " + completeCal.getTimeInMillis());
// => 时间值 = 1718409600000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#complete}}

## 参见

- {{Jref java.util.Calendar#computeTime}}：由字段计算时间值
- {{Jref java.util.Calendar#computeFields}}：由时间值计算字段
- {{Jref java.util.Calendar#areFieldsSet}}：字段是否已与时间同步
- {{Jref java.util.Calendar#get}}：读取字段前会触发补全
- [`Calendar`](../index.md)：这个类型的全部成员
