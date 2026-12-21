---
title: variant()
compat: java.util.UUID#variant
---

# variant()

```java
public int variant()
```

## 描述

返回与此 UUID 关联的变体号。变体号描述 UUID 的布局方式。

变体号的含义如下：

| 值 | 含义 |
|---|---|
| 0 | 保留，用于 NCS 向后兼容 |
| 2 | IETF RFC 4122（Leach-Salz），本类使用的变体 |
| 6 | 保留，用于 Microsoft Corporation 向后兼容 |
| 7 | 保留，供未来定义 |

变体号由最低有效 64 位的最高几位决定：最高位为 0 时是 0，以 `10` 开头时是 2，以 `110` 开头时是 6，以 `111` 开头时是 7。`randomUUID()` 和 `nameUUIDFromBytes()` 生成的都是 IETF 变体（2）；用构造器传入任意 `long` 则可以造出其他变体。

## 返回值

返回这个 UUID 的变体号，类型为 `int`，取值是 0、2、6、7 之一（取决于最低有效 64 位的最高位模式）。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#variant-values -->
```java
System.out.println("全零（NCS 保留） -> " + new UUID(0L, 0L).variant());
// => 全零（NCS 保留） -> 0
System.out.println("IETF RFC 4122（randomUUID） -> " + UUID.randomUUID().variant());
// => IETF RFC 4122（randomUUID） -> 2
System.out.println("微软保留 -> " + new UUID(0L, 0xC000000000000000L).variant());
// => 微软保留 -> 6
System.out.println("未来保留 -> " + new UUID(0L, 0xE000000000000000L).variant());
// => 未来保留 -> 7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#variant}}

## 参见

- {{Jref java.util.UUID#version}} —— 描述生成方式的版本号
- {{Jref java.util.UUID#getLeastSignificantBits}} —— 变体位所在的那一半
- [`UUID`](../index.md) —— 这个类的全部成员
