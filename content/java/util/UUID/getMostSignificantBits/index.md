---
title: getMostSignificantBits()
compat: java.util.UUID#getMostSignificantBits
---

# getMostSignificantBits()

```java
public long getMostSignificantBits()
```

## 描述

返回这个 UUID 的 128 位值的最高有效 64 位。

在 Leach-Salz 布局里，这 64 位包含 `time_low`、`time_mid`、`version` 和 `time_hi` 字段。返回值与构造器 `UUID(long, long)` 的第一个参数完全相同；把它和 `getLeastSignificantBits()` 一起传到别的系统（例如数据库的两个 `BIGINT` 列）就能无损保存整个 UUID。

## 返回值

返回这个 UUID 的最高有效 64 位，类型为 `long`，按有符号数解释（最高位为 1 时是负数）；用 `Long.toHexString` 可以按无符号十六进制查看原始位。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#getMostSignificantBits-basic -->
```java
UUID most = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
System.out.println("getMostSignificantBits -> " + most.getMostSignificantBits());
// => getMostSignificantBits -> 1314564453825188563
System.out.println("十六进制 -> 0x" + Long.toHexString(most.getMostSignificantBits()));
// => 十六进制 -> 0x123e4567e89b12d3
System.out.println("等于构造器传入的第一个 long -> " + (most.getMostSignificantBits() == 0x123e4567e89b12d3L));
// => 等于构造器传入的第一个 long -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#getMostSignificantBits}}

## 参见

- {{Jref java.util.UUID#getLeastSignificantBits}} —— 低 64 位
- {{Jref java.util.UUID#version}} —— 从这 64 位里取版本号
- [`UUID`](../index.md) —— 这个类的全部成员
