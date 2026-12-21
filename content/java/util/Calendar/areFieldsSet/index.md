---
title: areFieldsSet
compat: java.util.Calendar#areFieldsSet
---

# areFieldsSet

```java
protected boolean areFieldsSet
```

## 描述

受保护字段，表示 `fields[]` 是否与当前设置的 `time` 保持同步。为 `false` 时，下一次读取日历字段会强制根据 `time` 的当前值重新计算所有字段。

## 字段值

类型 `boolean`，访问级别为 `protected`，子类可以直接访问。调用 `clear()` 或 `set()` 修改字段后它会被置为 `false`，而读取字段（触发 `complete()`）后又恢复为 `true`；外部代码无法直接读取它，需要在子类中暴露。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Constants.java#areFieldsSet-basic -->
```java
class SyncProbe extends GregorianCalendar {
    SyncProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
    boolean fieldsSynced() { return areFieldsSet; }
}
SyncProbe syncCal = new SyncProbe();
syncCal.clear();
System.out.println("clear 后 areFieldsSet = " + syncCal.fieldsSynced());
// => clear 后 areFieldsSet = false
syncCal.set(2024, Calendar.JUNE, 15);
System.out.println("set 后 areFieldsSet = " + syncCal.fieldsSynced());
// => set 后 areFieldsSet = false
syncCal.get(Calendar.YEAR);
System.out.println("读取字段后 areFieldsSet = " + syncCal.fieldsSynced());
// => 读取字段后 areFieldsSet = true
syncCal.set(Calendar.MONTH, Calendar.DECEMBER);
System.out.println("再次 set 后 areFieldsSet = " + syncCal.fieldsSynced());
// => 再次 set 后 areFieldsSet = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#areFieldsSet}}

## 参见

- {{Jref java.util.Calendar#fields}}：字段值数组
- {{Jref java.util.Calendar#complete}}：补全未设置字段并同步内部状态
- {{Jref java.util.Calendar#clear}}：清除字段与时间值
- {{Jref java.util.Calendar#set}}：修改字段后会使同步标记失效

- [`Calendar`](../index.md)：这个类型的全部成员
