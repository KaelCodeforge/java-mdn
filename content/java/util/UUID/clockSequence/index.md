---
title: clockSequence()
compat: java.util.UUID#clockSequence
---

# clockSequence()

```java
public int clockSequence()
```

## 描述

返回与此 UUID 关联的时钟序列值。这个 14 位的时钟序列值由 UUID 的 `clock_seq` 字段构造而来，该字段用于在基于时间的 UUID 中保证时间上的唯一性。

`clockSequence` 只在基于时间的 UUID（版本类型 1）中有意义。如果这个 UUID 不是基于时间的 UUID，这个方法会抛出 `UnsupportedOperationException`。

## 返回值

返回这个 UUID 的时钟序列值，类型为 `int`。它是从最低有效 64 位的 `clock_seq` 字段（掩码 `0x3FFF000000000000`）取出的 14 位无符号整数，范围是 0 到 16383。`randomUUID()`、`nameUUIDFromBytes` 生成的 UUID 版本不是 1，调用会抛异常而不是返回 0。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 UUID 不是版本 1 的 UUID | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#clockSequence-v1 -->
```java
UUID timeBased = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
System.out.println("版本 1 的 clockSequence -> " + timeBased.clockSequence());
// => 版本 1 的 clockSequence -> 9302
try {
    UUID.randomUUID().clockSequence();
} catch (UnsupportedOperationException ex) {
    System.out.println("非版本 1 UUID -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 非版本 1 UUID -> UnsupportedOperationException: Not a time-based UUID
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#clockSequence}}

## 参见

- {{Jref java.util.UUID#version}} —— 只有版本号为 1 时本方法才可用
- {{Jref java.util.UUID#timestamp}} —— 同一 UUID 中的时间戳字段
- {{Jref java.util.UUID#node}} —— 同一 UUID 中的节点字段
- [`UUID`](../index.md) —— 这个类的全部成员
