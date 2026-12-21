---
title: getLeastSignificantBits()
compat: java.util.UUID#getLeastSignificantBits
---

# getLeastSignificantBits()

```java
public long getLeastSignificantBits()
```

## 描述

返回这个 UUID 的 128 位值的最低有效 64 位。

在 Leach-Salz 布局里，这 64 位包含 `variant`、`clock_seq` 和 `node` 字段。返回值与构造器 `UUID(long, long)` 的第二个参数完全相同，也是 `compareTo` 在高 64 位相同时比较的部分。

## 返回值

返回这个 UUID 的最低有效 64 位，类型为 `long`，按有符号数解释（最高位为 1 时是负数）；用 `Long.toHexString` 可以按无符号十六进制查看原始位。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#getLeastSignificantBits-basic -->
```java
UUID least = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
System.out.println("getLeastSignificantBits -> " + least.getLeastSignificantBits());
// => getLeastSignificantBits -> -6605018797301088256
System.out.println("十六进制 -> 0x" + Long.toHexString(least.getLeastSignificantBits()));
// => 十六进制 -> 0xa456426614174000
System.out.println("等于构造器传入的第二个 long -> " + (least.getLeastSignificantBits() == 0xa456426614174000L));
// => 等于构造器传入的第二个 long -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#getLeastSignificantBits}}

## 参见

- {{Jref java.util.UUID#getMostSignificantBits}} —— 高 64 位
- {{Jref java.util.UUID#UUID}} —— 接收这两个 long 的构造器
- [`UUID`](../index.md) —— 这个类的全部成员
