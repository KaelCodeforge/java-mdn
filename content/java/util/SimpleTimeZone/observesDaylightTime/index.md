---
title: observesDaylightTime()
compat: java.util.SimpleTimeZone#observesDaylightTime
---

# observesDaylightTime()

```java
public boolean observesDaylightTime()
```

## 描述

`SimpleTimeZone` 的 **`observesDaylightTime`** 返回这个时区是否实行夏令时，效果与 {{Jref java.util.SimpleTimeZone#useDaylightTime}} 完全相同。

该方法重写自 `TimeZone`，实现就是直接调用 `useDaylightTime()`。时区是否使用夏令时取决于起止规则是否都已设置（`startDay` 与 `endDay` 都不为 0）。

## 返回值

若这个 `SimpleTimeZone` 观察夏令时，返回 `true`；否则返回 `false`。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#observesDaylightTime-check -->
```java
SimpleTimeZone obsDst = new SimpleTimeZone(0, "Test/Dst",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
SimpleTimeZone obsNoDst = new SimpleTimeZone(0, "Test/NoDst");
System.out.println("有规则 = " + obsDst.observesDaylightTime() + ", 与 useDaylightTime 一致 = "
    + (obsDst.observesDaylightTime() == obsDst.useDaylightTime()));
// => 有规则 = true, 与 useDaylightTime 一致 = true
System.out.println("无规则 = " + obsNoDst.observesDaylightTime());
// => 无规则 = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#observesDaylightTime}}

## 参见

- {{Jref java.util.SimpleTimeZone#useDaylightTime}} —— 等价的方法
- {{Jref java.util.SimpleTimeZone#inDaylightTime}} —— 判断某一时刻是否在夏令时期间
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
