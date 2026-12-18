---
title: getRawOffset()
compat: java.util.SimpleTimeZone#getRawOffset
---

# getRawOffset()

```java
public int getRawOffset()
```

## 描述

`SimpleTimeZone` 的 **`getRawOffset`** 返回这个时区的原始 GMT 偏移量，不包含夏令时的调整。

原始偏移是「为得到当地时间需要加到 UTC 上的基础毫秒数」，例如东八区为 `28800000`，西八区为 `-28800000`。要得到某一时刻实际生效的总偏移（含夏令时），用 {{Jref java.util.SimpleTimeZone#getOffset}}。

## 返回值

返回 `int` 类型的 GMT 偏移量，单位为毫秒；等于构造时传入的 `rawOffset`，或最近一次 {{Jref java.util.SimpleTimeZone#setRawOffset}} 设置的值。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#getRawOffset-value -->
```java
SimpleTimeZone rawZone = new SimpleTimeZone(8 * HOUR, "Test/Raw");
System.out.println("初始 rawOffset = " + rawZone.getRawOffset());
// => 初始 rawOffset = 28800000
rawZone.setRawOffset(-5 * HOUR);
System.out.println("修改后 rawOffset = " + rawZone.getRawOffset());
// => 修改后 rawOffset = -18000000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#getRawOffset}}

## 参见

- {{Jref java.util.SimpleTimeZone#setRawOffset}} —— 修改原始偏移
- {{Jref java.util.SimpleTimeZone#getOffset}} —— 某时刻包含夏令时的实际偏移
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
