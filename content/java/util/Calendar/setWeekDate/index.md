---
title: setWeekDate()
compat: java.util.Calendar#setWeekDate
---

# setWeekDate()

```java
public void setWeekDate(int weekYear, int weekOfYear, int dayOfWeek)
```

## 描述

`Calendar` 的 **`setWeekDate(int, int, int)`** 方法用周历表示设置日期：周历年（week year）、周序号（week of year）和星期几（day of week）。与 {{Jref java.util.Calendar#set-int-int}} 不同，调用返回时所有日历字段和 `time` 值都已经计算完毕。

如果 `weekOfYear` 超出该 `weekYear` 的合法周范围，宽松模式下会自动调整周历年和周序号，非宽松模式下抛出 `IllegalArgumentException`。`Calendar` 中的默认实现直接抛出 `UnsupportedOperationException`，表示当前实现不支持周历编号；支持周历的子类（如 `GregorianCalendar`）会覆写它。可以先通过 {{Jref java.util.Calendar#isWeekDateSupported}} 判断是否支持。

## 参数

<dl class="api-list">
<dt><code>weekYear</code></dt>
<dd>周历年。</dd>
<dt><code>weekOfYear</code></dt>
<dd>基于 <code>weekYear</code> 的周序号。</dd>
<dt><code>dayOfWeek</code></dt>
<dd>星期几，取 <code>DAY_OF_WEEK</code> 字段的常量之一：<code>SUNDAY</code> 到 <code>SATURDAY</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 任一日期说明符无效，或非宽松模式下已有日历字段与给定日期说明符不一致 | `IllegalArgumentException` |
| 当前 `Calendar` 不支持周历编号（基类默认行为） | `UnsupportedOperationException` |

## 示例

**支持周历的实现**

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#setWeekDate-basic -->
```java
Calendar weekCal = utc();
System.out.println("isWeekDateSupported() -> " + weekCal.isWeekDateSupported());
// => isWeekDateSupported() -> true
weekCal.setWeekDate(2024, 1, Calendar.MONDAY);
System.out.println("setWeekDate(2024, 1, MONDAY) -> " + ymd(weekCal));
// => setWeekDate(2024, 1, MONDAY) -> 2024-1-1
System.out.println("getWeekYear() -> " + weekCal.getWeekYear());
// => getWeekYear() -> 2024
System.out.println("get(WEEK_OF_YEAR) -> " + weekCal.get(Calendar.WEEK_OF_YEAR));
// => get(WEEK_OF_YEAR) -> 1
System.out.println("get(DAY_OF_WEEK) -> " + weekCal.get(Calendar.DAY_OF_WEEK));
// => get(DAY_OF_WEEK) -> 2
weekCal.setWeekDate(2024, 1, Calendar.SUNDAY);
System.out.println("同一周的 SUNDAY -> " + ymd(weekCal));
// => 同一周的 SUNDAY -> 2023-12-31
```
<!-- /doctest -->

**不支持周历的实现**

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#setWeekDate-unsupported -->
```java
MinimalCalendar minimal = new MinimalCalendar();
try {
    minimal.setWeekDate(2024, 1, Calendar.MONDAY);
} catch (UnsupportedOperationException ex) {
    System.out.println("不支持周历的 Calendar -> " + ex.getClass().getName());
// => 不支持周历的 Calendar -> java.lang.UnsupportedOperationException
}
```
<!-- /doctest -->

**非宽松模式下的越界周**

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#setWeekDate-nonlenient -->
```java
Calendar strict = utc();
strict.setLenient(false);
try {
    strict.setWeekDate(2024, 60, Calendar.MONDAY);
} catch (IllegalArgumentException ex) {
    System.out.println("非宽松模式 setWeekDate(2024, 60, MONDAY) -> " + ex.getClass().getName());
// => 非宽松模式 setWeekDate(2024, 60, MONDAY) -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#setWeekDate}}

## 参见

- {{Jref java.util.Calendar#isWeekDateSupported}} —— 判断实现是否支持周历
- {{Jref java.util.Calendar#getWeekYear}} —— 读取周历年
- {{Jref java.util.Calendar#getWeeksInWeekYear}} —— 读取周历年包含的周数
- {{Jref java.util.Calendar#setFirstDayOfWeek}} —— 一周起始日影响周的划分
- [`Calendar`](../index.md) —— 这个类型的全部成员
