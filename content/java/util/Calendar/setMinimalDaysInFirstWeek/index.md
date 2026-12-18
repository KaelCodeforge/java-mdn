---
title: setMinimalDaysInFirstWeek()
compat: java.util.Calendar#setMinimalDaysInFirstWeek
---

# setMinimalDaysInFirstWeek()

```java
public void setMinimalDaysInFirstWeek(int value)
```

## 描述

`Calendar` 的 **`setMinimalDaysInFirstWeek(int)`** 方法设置一年的第一周至少需要包含多少天。如果第一周定义为“包含当年第一个月第一天的那一周”，传 1；如果要求第一周必须满一周，传 7。

这个值决定了 `WEEK_OF_YEAR` 等周字段的划分边界：年初不足 `value` 天的那些天会被算作上一年的最后一周。修改后周相关的缓存字段会失效，下次读取时重新计算。默认值来自创建日历时的 `Locale`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>一年第一周至少需要的天数。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#setMinimalDaysInFirstWeek-basic -->
```java
Calendar minDays = utc();
System.out.println("默认 minimalDaysInFirstWeek -> " + minDays.getMinimalDaysInFirstWeek());
// => 默认 minimalDaysInFirstWeek -> 1
minDays.setMinimalDaysInFirstWeek(4);
System.out.println("setMinimalDaysInFirstWeek(4) 后 -> " + minDays.getMinimalDaysInFirstWeek());
// => setMinimalDaysInFirstWeek(4) 后 -> 4
minDays.setMinimalDaysInFirstWeek(7);
System.out.println("setMinimalDaysInFirstWeek(7) 后 -> " + minDays.getMinimalDaysInFirstWeek());
// => setMinimalDaysInFirstWeek(7) 后 -> 7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#setMinimalDaysInFirstWeek}}

## 参见

- {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}} —— 读取第一周最少天数
- {{Jref java.util.Calendar#setFirstDayOfWeek}} —— 设置一周的起始日
- {{Jref java.util.Calendar#getWeeksInWeekYear}} —— 读取周历年的周数
- [`Calendar`](../index.md) —— 这个类型的全部成员
