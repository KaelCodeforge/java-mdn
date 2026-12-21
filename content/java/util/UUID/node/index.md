---
title: node()
compat: java.util.UUID#node
---

# node()

```java
public long node()
```

## 描述

返回与此 UUID 关联的节点值。这个 48 位的节点值由 UUID 的 `node` 字段构造而来，该字段用于保存生成这个 UUID 的机器的 IEEE 802 地址，以保证空间上的唯一性。

节点值只在基于时间的 UUID（版本类型 1）中有意义。如果这个 UUID 不是基于时间的 UUID，这个方法会抛出 `UnsupportedOperationException`。

## 返回值

返回这个 UUID 的节点值，类型为 `long`：从最低有效 64 位的低 48 位（掩码 `0x0000FFFFFFFFFFFF`）取出，按无符号 48 位整数解释，范围 0 到 281474976710655，因此不会为负数。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 UUID 不是版本 1 的 UUID | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#node-v1 -->
```java
UUID timeUuid = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
System.out.println("node 十六进制 -> 0x" + Long.toHexString(timeUuid.node()));
// => node 十六进制 -> 0x426614174000
System.out.println("node 十进制 -> " + timeUuid.node());
// => node 十进制 -> 73006191165440
try {
    UUID.randomUUID().node();
} catch (UnsupportedOperationException ex) {
    System.out.println("非版本 1 UUID -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 非版本 1 UUID -> UnsupportedOperationException: Not a time-based UUID
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#node}}

## 参见

- {{Jref java.util.UUID#version}} —— 只有版本号为 1 时本方法才可用
- {{Jref java.util.UUID#clockSequence}} —— 时钟序列字段
- {{Jref java.util.UUID#timestamp}} —— 时间戳字段
- [`UUID`](../index.md) —— 这个类的全部成员
