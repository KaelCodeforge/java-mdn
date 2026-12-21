---
title: setWeekDate()
compat: java.util.GregorianCalendar#setWeekDate
---

# setWeekDate()

```java
public void setWeekDate(int weekYear, int weekOfYear, int dayOfWeek)
```

## 描述

`GregorianCalendar` 的 **`setWeekDate`** 用三个日期说明符设置日历：**周年**（`weekYear`）、**周年内的周号**（`weekOfYear`）和**星期几**（`dayOfWeek`）。

`weekOfYear` 采用 `WEEK_OF_YEAR` 的编号规则。`dayOfWeek` 必须是 `DAY_OF_WEEK` 的常量之一：`SUNDAY` 到 `SATURDAY`。

需要注意两点：

- 星期几的数字表示与 ISO 8601 标准不同：`Calendar.SUNDAY` 是 1，`Calendar.SATURDAY` 是 7（ISO 里星期一才是 1）。当 `getFirstDayOfWeek()` 为 `MONDAY` 且 `getMinimalDaysInFirstWeek()` 为 4 时，`weekOfYear` 的编号与 ISO 8601 一致。
- 与 `set` 方法不同，`setWeekDate` 返回时**所有日历字段和表示的时间点都已经计算完成**，不需要再调用 `getTime()` 之类的触发计算。
- 如果 `weekOfYear` 超出了一年有效的周范围：宽松模式下自动调整 `weekYear` 与 `weekOfYear`；非宽松模式下抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>weekYear</code></dt>
<dd>周年份（week year），即该日期所属周所落的年份，可能与日历年相差一年。</dd>
<dt><code>weekOfYear</code></dt>
<dd>基于 <code>weekYear</code> 的周号，编号规则见 <code>WEEK_OF_YEAR</code>。</dd>
<dt><code>dayOfWeek</code></dt>
<dd>星期几，取 <code>DAY_OF_WEEK</code> 字段的常量：<code>Calendar.SUNDAY</code> 到 <code>Calendar.SATURDAY</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 任一日期说明符无效，例如 `dayOfWeek` 不在 `SUNDAY` 到 `SATURDAY` 之间 | `IllegalArgumentException` |
| 非宽松模式下，`weekOfYear` 超出 `weekYear` 的有效范围，或日历字段与给定说明符不一致 | `IllegalArgumentException` |

## 示例

**按 ISO 周规则设置日期**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob040.java#setWeekDate-basic -->
```java
GregorianCalendar iso = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.UK);
iso.clear();
iso.setWeekDate(2021, 1, Calendar.MONDAY);
System.out.println("英国 locale 下 setWeekDate(2021, 1, MONDAY) -> " + ymd(iso));
// => 英国 locale 下 setWeekDate(2021, 1, MONDAY) -> 2021-1-4
System.out.println("回读 weekYear=" + iso.getWeekYear() + "，WEEK_OF_YEAR=" + iso.get(Calendar.WEEK_OF_YEAR)
        + "，DAY_OF_WEEK=" + iso.get(Calendar.DAY_OF_WEEK));
// => 回读 weekYear=2021，WEEK_OF_YEAR=1，DAY_OF_WEEK=2
iso.setWeekDate(2020, 53, Calendar.SUNDAY);
System.out.println("setWeekDate(2020, 53, SUNDAY) -> " + ymd(iso));
// => setWeekDate(2020, 53, SUNDAY) -> 2021-1-3
GregorianCalendar lenient = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.UK);
lenient.clear();
lenient.setWeekDate(2021, 54, Calendar.MONDAY);
System.out.println("宽松模式 setWeekDate(2021, 54, MONDAY) 自动调整 -> " + ymd(lenient)
        + "，weekYear=" + lenient.getWeekYear() + "，WEEK_OF_YEAR=" + lenient.get(Calendar.WEEK_OF_YEAR));
// => 宽松模式 setWeekDate(2021, 54, MONDAY) 自动调整 -> 2022-1-10，weekYear=2022，WEEK_OF_YEAR=2
```
<!-- /doctest -->

**非法输入与非宽松模式**

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob040.java#setWeekDate-exceptions -->
```java
GregorianCalendar strictIso = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.UK);
strictIso.clear();
try {
    strictIso.setWeekDate(2021, 1, 9);
} catch (IllegalArgumentException e) {
    System.out.println("dayOfWeek=9 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => dayOfWeek=9 抛: IllegalArgumentException，消息 invalid dayOfWeek: 9
}
strictIso.setLenient(false);
try {
    strictIso.setWeekDate(2021, 54, Calendar.MONDAY);
} catch (IllegalArgumentException e) {
    System.out.println("非宽松模式下 weekOfYear=54 抛: " + e.getClass().getSimpleName());
// => 非宽松模式下 weekOfYear=54 抛: IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.GregorianCalendar#setWeekDate}}

## 参见

- {{Jref java.util.GregorianCalendar#isWeekDateSupported}} —— 判断日历是否支持周日期
- {{Jref java.util.GregorianCalendar#getWeekYear}} —— 读取周年份
- {{Jref java.util.GregorianCalendar#getWeeksInWeekYear}} —— 读取某周年有多少周
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员
