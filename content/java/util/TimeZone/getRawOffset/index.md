---
title: getRawOffset()
compat: java.util.TimeZone#getRawOffset
---

# getRawOffset()

```java
public abstract int getRawOffset()
```

## 描述

`TimeZone` 的 **`getRawOffset`** 返回该时区相对 UTC 的"原始偏移"（raw offset），单位毫秒。这个值不受夏令时影响，是标准时间的固定偏移。

它是抽象方法，由子类实现。对支持历史 GMT 偏移变化的实现，它返回当前日期的原始偏移。例如 `Asia/Shanghai` 的原始偏移是 `28800000`（UTC+8），`GMT-05:00` 是 `-18000000`。

## 返回值

返回 `int`，单位毫秒，是加到 UTC 上得到标准时间所需的偏移量。它不包含夏令时调整；要取某一时刻实际生效的偏移，用 {{Jref java.util.TimeZone#getOffset-long}}。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getRawOffset-basic -->
```java
System.out.println("Asia/Shanghai 原始偏移: " + TimeZone.getTimeZone("Asia/Shanghai").getRawOffset());
// => Asia/Shanghai 原始偏移: 28800000
System.out.println("自定义 GMT-05:00 原始偏移: " + TimeZone.getTimeZone("GMT-05:00").getRawOffset());
// => 自定义 GMT-05:00 原始偏移: -18000000
System.out.println("夏季 Los Angeles 的原始偏移不受夏令时影响: "
        + TimeZone.getTimeZone("America/Los_Angeles").getRawOffset());
// => 夏季 Los Angeles 的原始偏移不受夏令时影响: -28800000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#getRawOffset}}

## 参见

- {{Jref java.util.TimeZone#setRawOffset}} —— 修改原始偏移
- {{Jref java.util.TimeZone#getOffset}} —— 某一时刻含夏令时的偏移
- {{Jref java.util.TimeZone#getDSTSavings}} —— 夏令时相比标准时间的增量
- [`TimeZone`](../index.md) —— 这个类型的全部成员
