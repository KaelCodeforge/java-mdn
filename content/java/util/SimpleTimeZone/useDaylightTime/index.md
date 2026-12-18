---
title: useDaylightTime()
compat: java.util.SimpleTimeZone#useDaylightTime
---

# useDaylightTime()

```java
public boolean useDaylightTime()
```

## 描述

`SimpleTimeZone` 的 **`useDaylightTime`** 查询这个时区是否使用夏令时。

只有当起始规则的日期（`startDay`）和结束规则的日期（`endDay`）都不为 0 时，时区才被视为使用夏令时。因此用 2 参构造器创建、尚未设置规则的时区返回 `false`；如果只设置了起始规则而结束日期仍为 0，也返回 `false`，直到结束规则也设置完成。

## 返回值

若这个时区使用夏令时，返回 `true`；否则返回 `false`。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#useDaylightTime-check -->
```java
SimpleTimeZone useZone = new SimpleTimeZone(0, "Test/UseDst");
System.out.println("初始 = " + useZone.useDaylightTime());
// => 初始 = false
useZone.setStartRule(Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR);
System.out.println("仅设起始规则 = " + useZone.useDaylightTime());
// => 仅设起始规则 = false
useZone.setEndRule(Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR);
System.out.println("再设结束规则 = " + useZone.useDaylightTime());
// => 再设结束规则 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#useDaylightTime}}

## 参见

- {{Jref java.util.SimpleTimeZone#observesDaylightTime}} —— 等价的方法
- {{Jref java.util.SimpleTimeZone#inDaylightTime}} —— 判断某一时刻是否处于夏令时
- {{Jref java.util.SimpleTimeZone#setStartRule}} / {{Jref java.util.SimpleTimeZone#setEndRule}} —— 设置起止规则
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
