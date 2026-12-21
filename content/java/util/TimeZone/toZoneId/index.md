---
title: toZoneId()
compat: java.util.TimeZone#toZoneId
---

# toZoneId()

```java
public ZoneId toZoneId()
```

## 描述

`TimeZone` 的 **`toZoneId`** 把当前 `TimeZone` 对象转换成 `java.time.ZoneId`，用于在新旧时间 API 之间桥接。

转换时取 `getID()` 的 ID，并用 `ZoneId.of(id, ZoneId.SHORT_IDS)` 解析：完整 ID（如 `Asia/Shanghai`）直接对应；归一化自定义 ID（如 `GMT+08:00`）对应一个固定偏移的 `ZoneId`；`UTC` 对应 `ZoneId.of("UTC")`。反向转换用 {{Jref java.util.TimeZone#getTimeZone-ZoneId}}。

## 返回值

返回 `ZoneId`，表示与当前 `TimeZone` 相同的时区。不会返回 `null`。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#toZoneId-basic -->
```java
System.out.println("Asia/Shanghai: " + TimeZone.getTimeZone("Asia/Shanghai").toZoneId());
// => Asia/Shanghai: Asia/Shanghai
System.out.println("UTC: " + TimeZone.getTimeZone("UTC").toZoneId());
// => UTC: UTC
System.out.println("自定义 GMT+08:00: " + TimeZone.getTimeZone("GMT+08:00").toZoneId());
// => 自定义 GMT+08:00: GMT+08:00
ZoneId paris = ZoneId.of("Europe/Paris");
System.out.println("ZoneId 往返一致: " + TimeZone.getTimeZone(paris).toZoneId().equals(paris));
// => ZoneId 往返一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#toZoneId}}

## 参见

- {{Jref java.util.TimeZone#getTimeZone-ZoneId}} —— 从 `ZoneId` 反向获取 `TimeZone`
- {{Jref java.util.TimeZone#getID}} —— 转换依据的 ID
- {{Jref java.util.TimeZone#getDisplayName}} —— 面向用户的名称展示
- [`TimeZone`](../index.md) —— 这个类型的全部成员
