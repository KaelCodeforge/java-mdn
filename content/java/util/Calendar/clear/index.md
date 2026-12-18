---
title: clear()
compat: java.util.Calendar#clear
---

# clear()

```java
public final void clear()
public final void clear(int field)
```

## 描述

把本 `Calendar` 的日历字段与时间值（距纪元的毫秒偏移）清为未定义。`clear()` 无参重载清除所有日历字段，使 `isSet()` 对所有字段返回 `false`，后续日期时间计算会把这些字段当作从未设置，由实现类使用自身默认值（例如 `GregorianCalendar` 在 `YEAR` 未定义时使用 1970）；`clear(int field)` 重载只清除指定的单个字段，使 `isSet(field)` 返回 `false`。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要清除的日历字段编号（仅 <code>clear(int field)</code> 重载使用）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#clear-all -->
```java
Calendar clearCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
clearCal.clear();
clearCal.set(2024, Calendar.JUNE, 15, 10, 30, 0);
System.out.println("clear 前 isSet(YEAR) = " + clearCal.isSet(Calendar.YEAR));
// => clear 前 isSet(YEAR) = true
clearCal.clear();
System.out.println("clear 后 isSet(YEAR) = " + clearCal.isSet(Calendar.YEAR)
        + "，isSet(MONTH) = " + clearCal.isSet(Calendar.MONTH));
// => clear 后 isSet(YEAR) = false，isSet(MONTH) = false
System.out.println("字段未定义时按公历默认值求得 " + clearCal.get(Calendar.YEAR) + "-"
        + (clearCal.get(Calendar.MONTH) + 1) + "-" + clearCal.get(Calendar.DAY_OF_MONTH)
        + "，getTimeInMillis() = " + clearCal.getTimeInMillis());
// => 字段未定义时按公历默认值求得 1970-1-1，getTimeInMillis() = 0
```
<!-- /doctest -->

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#clear-field -->
```java
Calendar clearFieldCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
clearFieldCal.clear();
clearFieldCal.set(2024, Calendar.JUNE, 15, 10, 30, 0);
clearFieldCal.clear(Calendar.MONTH);
System.out.println("clear(MONTH) 后 isSet(YEAR) = " + clearFieldCal.isSet(Calendar.YEAR)
        + "，isSet(MONTH) = " + clearFieldCal.isSet(Calendar.MONTH));
// => clear(MONTH) 后 isSet(YEAR) = true，isSet(MONTH) = false
System.out.println("日期变成 " + clearFieldCal.get(Calendar.YEAR) + "-"
        + (clearFieldCal.get(Calendar.MONTH) + 1) + "-" + clearFieldCal.get(Calendar.DAY_OF_MONTH));
// => 日期变成 2024-1-15
clearFieldCal.clear(Calendar.HOUR_OF_DAY);
System.out.println("clear(HOUR_OF_DAY) 后 HOUR_OF_DAY 仍是 " + clearFieldCal.get(Calendar.HOUR_OF_DAY));
// => clear(HOUR_OF_DAY) 后 HOUR_OF_DAY 仍是 10
clearFieldCal.set(Calendar.HOUR_OF_DAY, 0);
System.out.println("set(HOUR_OF_DAY, 0) 后 HOUR_OF_DAY = " + clearFieldCal.get(Calendar.HOUR_OF_DAY));
// => set(HOUR_OF_DAY, 0) 后 HOUR_OF_DAY = 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#clear, java.util.Calendar#clear-int}}

## 参见

- {{Jref java.util.Calendar#isSet}}：判断某个字段是否已有值
- {{Jref java.util.Calendar#set}}：设置字段值
- {{Jref java.util.Calendar#complete}}：补全未设置字段
- {{Jref java.util.Calendar#areFieldsSet}}：字段与时间值的同步状态
- [`Calendar`](../index.md)：这个类型的全部成员
