---
title: setFirstDayOfWeek()
compat: java.util.Calendar#setFirstDayOfWeek
---

# setFirstDayOfWeek()

```java
public void setFirstDayOfWeek(int value)
```

## 描述

`Calendar` 的 **`setFirstDayOfWeek(int)`** 方法设置一周的第一天是星期几，例如美国习惯用 `SUNDAY`，法国习惯用 `MONDAY`。

修改后，按周计算的字段（如 `WEEK_OF_YEAR`、`WEEK_OF_MONTH`、`DAY_OF_WEEK_IN_MONTH`）的缓存会失效，下次读取时按新的规则重新计算。默认值来自创建日历时的 `Locale`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>一周的第一天，取值为 <code>Calendar.SUNDAY</code> 到 <code>Calendar.SATURDAY</code> 之间的星期常量。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#setFirstDayOfWeek-basic -->
```java
Calendar week = utc();
System.out.println("默认 firstDayOfWeek -> " + week.getFirstDayOfWeek()
        + "（" + (week.getFirstDayOfWeek() == Calendar.SUNDAY ? "SUNDAY" : "其他") + "）");
// => 默认 firstDayOfWeek -> 1（SUNDAY）
week.setFirstDayOfWeek(Calendar.MONDAY);
System.out.println("setFirstDayOfWeek(MONDAY) 后 -> " + week.getFirstDayOfWeek());
// => setFirstDayOfWeek(MONDAY) 后 -> 2
System.out.println("与 Calendar.MONDAY 相等 -> " + (week.getFirstDayOfWeek() == Calendar.MONDAY));
// => 与 Calendar.MONDAY 相等 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#setFirstDayOfWeek}}

## 参见

- {{Jref java.util.Calendar#getFirstDayOfWeek}} —— 读取当前的一周起始日
- {{Jref java.util.Calendar#setMinimalDaysInFirstWeek}} —— 设置第一周的最少天数
- {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}} —— 读取第一周的最少天数
- [`Calendar`](../index.md) —— 这个类型的全部成员
