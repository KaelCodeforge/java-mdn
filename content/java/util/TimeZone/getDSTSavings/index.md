---
title: getDSTSavings()
compat: java.util.TimeZone#getDSTSavings
---

# getDSTSavings()

```java
public int getDSTSavings()
```

## 描述

`TimeZone` 的 **`getDSTSavings`** 返回夏令时期间时钟相对于标准时间拨快的毫秒数。默认实现很简单：{{Jref java.util.TimeZone#useDaylightTime}} 返回 `true` 时给出一小时（`3600000` 毫秒），否则返回 `0`。

它给出的是该时区最后已知的夏令时规则的增量，并不是某个具体时刻是否处于夏令时。要判断某一时刻是否在夏令时，用 {{Jref java.util.TimeZone#inDaylightTime}}；要知道某一时刻实际生效的偏移（含夏令时），用 {{Jref java.util.TimeZone#getOffset-long}} 或 `Calendar.get(Calendar.DST_OFFSET)`。

## 返回值

返回 `int`，单位毫秒。默认实现中，使用夏令时的时区返回 `3600000`（一小时），不使用的返回 `0`。支持历史或未来规则变化的实现会返回最后已知夏令时规则的增量。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getDSTSavings-basic -->
```java
System.out.println("America/Los_Angeles 的夏令时增量: "
        + TimeZone.getTimeZone("America/Los_Angeles").getDSTSavings());
// => America/Los_Angeles 的夏令时增量: 3600000
System.out.println("Asia/Shanghai 的夏令时增量: "
        + TimeZone.getTimeZone("Asia/Shanghai").getDSTSavings());
// => Asia/Shanghai 的夏令时增量: 0
System.out.println("UTC 的夏令时增量: " + TimeZone.getTimeZone("UTC").getDSTSavings());
// => UTC 的夏令时增量: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#getDSTSavings}}

## 参见

- {{Jref java.util.TimeZone#useDaylightTime}} —— 决定默认返回值的判断
- {{Jref java.util.TimeZone#getOffset-long}} —— 某一时刻含夏令时的总偏移
- {{Jref java.util.TimeZone#inDaylightTime}} —— 判断某一时刻是否在夏令时中
- [`TimeZone`](../index.md) —— 这个类型的全部成员
