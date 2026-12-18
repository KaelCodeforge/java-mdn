---
title: getDSTSavings()
compat: java.util.SimpleTimeZone#getDSTSavings
---

# getDSTSavings()

```java
public int getDSTSavings()
```

## 描述

`SimpleTimeZone` 的 **`getDSTSavings`** 返回夏令时期间时钟提前的毫秒数。

## 返回值

返回夏令时规则生效时相对标准时间提前的毫秒数（通常为 3600000）。如果这个时区不使用夏令时，返回 `0`，即使内部保存过偏移量（例如用 2 参构造器创建、尚未设置起止规则时）。可用 {{Jref java.util.SimpleTimeZone#setDSTSavings}} 修改该值。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#getDSTSavings-values -->
```java
SimpleTimeZone noDstZone = new SimpleTimeZone(0, "Test/NoDst");
SimpleTimeZone halfHour = new SimpleTimeZone(0, "Test/HalfHour",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, 1800000);
System.out.println("无夏令时 = " + noDstZone.getDSTSavings());
// => 无夏令时 = 0
System.out.println("夏令时 1800000 = " + halfHour.getDSTSavings());
// => 夏令时 1800000 = 1800000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#getDSTSavings}}

## 参见

- {{Jref java.util.SimpleTimeZone#setDSTSavings}} —— 设置夏令时偏移量
- {{Jref java.util.SimpleTimeZone#useDaylightTime}} —— 判断这个时区是否使用夏令时
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
