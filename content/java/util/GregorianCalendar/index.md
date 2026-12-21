---
title: GregorianCalendar
compat: java.util.GregorianCalendar
---

# GregorianCalendar

**`GregorianCalendar`** 是 `Calendar` 的具体子类，提供世界上大多数地区使用的标准公历日历系统。它是一个混合日历：在可配置的改历日期之前按儒略历计算，之后按公历计算。

## 描述

`GregorianCalendar` 同时支持儒略历和公历两种日历系统，两者之间只有一个不连续点，默认对应公历开始推行时的公历日期（部分地区是 1582 年 10 月 15 日，其它地区更晚）。调用者可以通过 `setGregorianChange` 更改这个改历日期。

```java
public class GregorianCalendar extends java.util.Calendar
```

历史上，最早采用公历的国家里，儒略历 1582 年 10 月 4 日之后紧跟着公历 1582 年 10 月 15 日，本日历正确地对此建模。在改历日期之前，`GregorianCalendar` 按儒略历实现。公历与儒略历唯一的区别是闰年规则：儒略历规定每 4 年一个闰年，公历则排除不能被 400 整除的世纪年。

`GregorianCalendar` 实现的是**推算历（proleptic）**的格里高利历和儒略历：它把当前规则无限向前、向后外推来计算日期，因此可以对任意年份给出有意义且一致的结果。不过，只有从公元 4 年 3 月 1 日（现代儒略历规则被采用）开始，用 `GregorianCalendar` 得到的日期才在历史上准确；在这之前闰年规则执行得并不规律，公元前 45 年之前甚至还没有儒略历。

在公历确立之前，“新年”从 3 月 25 日开始。为避免混淆，本日历始终以 1 月 1 日为一年的开始。对于改历日期之前、落在 1 月 1 日到 3 月 24 日之间的日期，如需按旧习惯处理可以手动调整。

### 一年中的周与 week year

`WEEK_OF_YEAR` 字段的计算值范围是 1 到 53。一个日历年的第 1 周，是从 `getFirstDayOfWeek()` 开始、至少包含 `getMinimalDaysInFirstWeek()` 天属于该年的最早一个七天周期。因此它取决于 `getMinimalDaysInFirstWeek()`、`getFirstDayOfWeek()` 以及 1 月 1 日是星期几。某一年的第 1 周与下一年的第 1 周（不含）之间的周依次编号为 2 到 52 或 53（儒略历到公历过渡涉及的年份除外）。

`getFirstDayOfWeek()` 和 `getMinimalDaysInFirstWeek()` 的值在构造 `GregorianCalendar` 时从语言区域相关资源初始化。当 `getFirstDayOfWeek()` 为 `MONDAY` 且 `getMinimalDaysInFirstWeek()` 为 4 时，周的定义与 ISO 8601 标准兼容，偏好该标准的语言区域就使用这两个值。也可以通过 `setFirstDayOfWeek` 和 `setMinimalDaysInFirstWeek` 显式设置。

**week year** 与 `WEEK_OF_YEAR` 周期同步：第一周到最后一周（含）之间的所有周具有相同的 week year 值，因此 week year 的第一天和最后一天所在的日历年可能不同。

例如 1998 年 1 月 1 日是星期四。如果 `getFirstDayOfWeek()` 为 `MONDAY`、`getMinimalDaysInFirstWeek()` 为 4（ISO 8601 标准兼容设置），那么 1998 年的第 1 周从 1997 年 12 月 29 日开始、到 1998 年 1 月 4 日结束；1997 日历年的最后三天，其 week year 是 1998。但如果 `getFirstDayOfWeek()` 为 `SUNDAY`，1998 年的第 1 周从 1998 年 1 月 4 日开始、到 1 月 10 日结束，于是 1998 年的前三天属于 1997 年的第 53 周，它们的 week year 是 1997。

### 一月中的周

`WEEK_OF_MONTH` 字段的计算值范围是 0 到 6。一个月的第 1 周（`WEEK_OF_MONTH = 1` 的那些日子），是该月中最早的一组不少于 `getMinimalDaysInFirstWeek()` 个连续日子，并且在 `getFirstDayOfWeek()` 的前一天结束。与一年的第 1 周不同，一个月的第 1 周可以短于 7 天，不必从 `getFirstDayOfWeek()` 开始，也不会包含上个月的日子。第 1 周之前的本月日子，其 `WEEK_OF_MONTH` 为 0。

例如 `getFirstDayOfWeek()` 为 `SUNDAY`、`getMinimalDaysInFirstWeek()` 为 4 时，1998 年 1 月的第 1 周是 1 月 4 日星期日到 1 月 10 日星期六，这些日子的 `WEEK_OF_MONTH` 为 1；1 月 1 日星期四到 1 月 3 日星期六的 `WEEK_OF_MONTH` 为 0。如果把 `getMinimalDaysInFirstWeek()` 改成 3，那么 1 月 1 日到 1 月 3 日的 `WEEK_OF_MONTH` 就是 1。

### 字段默认值

`clear` 方法会把一个或多个日历字段置为未定义。当字段未定义时，`GregorianCalendar` 对每个字段使用以下默认值：

| 字段 | 默认值 |
|---|---|
| `ERA` | `AD` |
| `YEAR` | `1970` |
| `MONTH` | `JANUARY` |
| `DAY_OF_MONTH` | `1` |
| `DAY_OF_WEEK` | 一周的第一天 |
| `WEEK_OF_MONTH` | `0` |
| `DAY_OF_WEEK_IN_MONTH` | `1` |
| `AM_PM` | `AM` |
| `HOUR`、`HOUR_OF_DAY`、`MINUTE`、`SECOND`、`MILLISECOND` | `0` |

上表未列出的字段没有适用默认值。

### 基本用法

```java
GregorianCalendar cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
cal.clear();
cal.set(2024, Calendar.FEBRUARY, 29, 12, 30, 0);
```

`clear()` 先把字段清空为未定义，再用 `set` 填入指定日期时间；读取字段或调用 `add` 时会按需完成时间值与字段值之间的同步。`Calendar.getInstance()` 返回的通常也是 `GregorianCalendar`，如果不需要特定子类，可以直接用 `Calendar` 类型来操作。

### 官方示例

官方类文档附带了一个完整示例程序：先用 `TimeZone.getAvailableIDs(-8 * 60 * 60 * 1000)` 取得 GMT-08:00（太平洋标准时间）的可用时区 ID，若没有任何 ID 则退出；接着用第一个 ID 和同样的偏移量创建 `SimpleTimeZone`，并通过 `setStartRule(Calendar.APRIL, 1, Calendar.SUNDAY, 2 * 60 * 60 * 1000)` 与 `setEndRule(Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * 60 * 60 * 1000)` 设置夏令时的起止规则。然后用该时区构造 `GregorianCalendar` 并设为当前时间，逐一打印 `ERA`、`YEAR`、`MONTH`、`WEEK_OF_YEAR`、`WEEK_OF_MONTH`、`DATE`、`DAY_OF_MONTH`、`DAY_OF_YEAR`、`DAY_OF_WEEK`、`DAY_OF_WEEK_IN_MONTH`、`AM_PM`、`HOUR`、`HOUR_OF_DAY`、`MINUTE`、`SECOND`、`MILLISECOND`、`ZONE_OFFSET`、`DST_OFFSET` 等字段。示例最后把小时重置为 3：先 `clear(Calendar.HOUR_OF_DAY)` 以免覆盖，再 `set(Calendar.HOUR, 3)`，然后再次打印上述字段。

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob039.java#class-overview -->
```java
GregorianCalendar overview = utc();
overview.set(2024, Calendar.FEBRUARY, 29, 12, 30, 0);
System.out.println("字段 -> " + overview.get(Calendar.YEAR) + "-" + (overview.get(Calendar.MONTH) + 1) + "-"
        + overview.get(Calendar.DAY_OF_MONTH) + " " + overview.get(Calendar.HOUR_OF_DAY) + ":"
        + overview.get(Calendar.MINUTE));
// => 字段 -> 2024-2-29 12:30
System.out.println("getCalendarType() -> " + overview.getCalendarType());
// => getCalendarType() -> gregory
System.out.println("getGregorianChange() 毫秒值 -> " + overview.getGregorianChange().getTime());
// => getGregorianChange() 毫秒值 -> -12219292800000
```
<!-- /doctest -->

{{Members java.util.GregorianCalendar}}

## 版本兼容性

{{Compat java.util.GregorianCalendar}}

{{MemberCompat java.util.GregorianCalendar}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`Calendar`](../Calendar/index.md)：日历系统的抽象基类，定义字段、宽松模式和解析规则
- {{Jref java.util.GregorianCalendar#setGregorianChange}}：修改儒略历与公历之间的改历日期
- {{Jref java.util.GregorianCalendar#getWeekYear}}：读取 week year
- {{Jref java.util.GregorianCalendar#from}}：从 `ZonedDateTime` 创建纯公历实例
