---
title: inDaylightTime()
compat: java.util.SimpleTimeZone#inDaylightTime
---

# inDaylightTime()

```java
public boolean inDaylightTime(java.util.Date date)
```

## 描述

`SimpleTimeZone` 的 **`inDaylightTime`** 判断给定时刻是否处于夏令时期间。

内部做法是比较 `getOffset(date.getTime())` 与 `getRawOffset()`：总偏移不等于原始偏移，说明夏令时正在生效。对于没有设置夏令时规则（`useDaylightTime()` 为 `false`）的时区，始终返回 `false`。

## 参数

<dl class="api-list">
<dt><code>date</code></dt>
<dd>要判断的时刻。</dd>
</dl>

## 返回值

若 `date` 对应的时刻在夏令时期间，返回 `true`；否则返回 `false`。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#inDaylightTime-check -->
```java
SimpleTimeZone dstZone = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
System.out.println("六月在夏令时 = " + dstZone.inDaylightTime(utc(2023, Calendar.JUNE, 15, 12)));
// => 六月在夏令时 = true
System.out.println("一月在夏令时 = " + dstZone.inDaylightTime(utc(2023, Calendar.JANUARY, 15, 12)));
// => 一月在夏令时 = false
SimpleTimeZone noDst2 = new SimpleTimeZone(-8 * HOUR, "Test/NoDst");
System.out.println("无夏令时规则 = " + noDst2.inDaylightTime(utc(2023, Calendar.JUNE, 15, 12)));
// => 无夏令时规则 = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#inDaylightTime}}

## 参见

- {{Jref java.util.SimpleTimeZone#getOffset}} —— 取得该时刻包含夏令时的总偏移
- {{Jref java.util.SimpleTimeZone#useDaylightTime}} —— 判断这个时区是否使用夏令时
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
