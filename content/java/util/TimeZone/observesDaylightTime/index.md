---
title: observesDaylightTime()
compat: java.util.TimeZone#observesDaylightTime
---

# observesDaylightTime()

```java
public boolean observesDaylightTime()
```

## 描述

`TimeZone` 的 **`observesDaylightTime`** 判断该时区**当前**是否处于夏令时，或者将来是否会发生从标准时间到夏令时的切换。默认实现中，只要 {{Jref java.util.TimeZone#useDaylightTime}} 为 `true` 或 {{Jref java.util.TimeZone#inDaylightTime}} 对当前时间返回 `true`，结果就是 `true`（即 `useDaylightTime() || inDaylightTime(new Date())`）。

与 {{Jref java.util.TimeZone#useDaylightTime}} 相比，它额外考虑了"现在是否已经在夏令时中"，适合用来回答"这个时区现在/以后会不会有夏令时"。

## 返回值

返回 `boolean`：当前处于夏令时，或未来会发生标准时间到夏令时的切换时返回 `true`；否则返回 `false`。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#observesDaylightTime-basic -->
```java
System.out.println("America/Los_Angeles: " + TimeZone.getTimeZone("America/Los_Angeles").observesDaylightTime());
// => America/Los_Angeles: true
System.out.println("Asia/Shanghai: " + TimeZone.getTimeZone("Asia/Shanghai").observesDaylightTime());
// => Asia/Shanghai: false
System.out.println("UTC: " + TimeZone.getTimeZone("UTC").observesDaylightTime());
// => UTC: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#observesDaylightTime}}

## 参见

- {{Jref java.util.TimeZone#useDaylightTime}} —— 规则层面是否使用夏令时
- {{Jref java.util.TimeZone#inDaylightTime}} —— 某个具体时刻是否处于夏令时
- {{Jref java.util.TimeZone#getDSTSavings}} —— 夏令时增量
- [`TimeZone`](../index.md) —— 这个类型的全部成员
