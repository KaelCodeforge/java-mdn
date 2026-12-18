---
title: timestamp()
compat: java.util.UUID#timestamp
---

# timestamp()

返回与此 UUID 关联的时间戳值。这个 60 位的时间戳由 UUID 的 `time_low`、`time_mid` 和 `time_hi` 三个字段构造而来，单位是 100 纳秒，起点是 1582 年 10 月 15 日 UTC 午夜。

```java
public long timestamp()
```

时间戳只在基于时间的 UUID（版本类型 1）中有意义。如果这个 UUID 不是基于时间的 UUID，这个方法会抛出 `UnsupportedOperationException`。

## 返回值

返回这个 UUID 的时间戳，类型为 `long`：从高 64 位中按 `time_hi`、`time_mid`、`time_low` 的顺序拼出的 60 位无符号数，表示自 1582-10-15 00:00:00 UTC 起经过的 100 纳秒间隔数。它不是 `System.currentTimeMillis()` 那种毫秒时间戳，需要换算才能得到常见的日期时间。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 UUID 不是版本 1 的 UUID | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#timestamp-v1 -->
```java
UUID timeOnly = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
System.out.println("timestamp -> " + timeOnly.timestamp());
// => timestamp -> 203762160885450087
System.out.println("从 1582-10-15 UTC 起的 100 纳秒数，为正 -> " + (timeOnly.timestamp() > 0));
// => 从 1582-10-15 UTC 起的 100 纳秒数，为正 -> true
try {
    UUID.randomUUID().timestamp();
} catch (UnsupportedOperationException ex) {
    System.out.println("非版本 1 UUID -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 非版本 1 UUID -> UnsupportedOperationException: Not a time-based UUID
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#timestamp}}

## 参见

- {{Jref java.util.UUID#version}} —— 只有版本号为 1 时本方法才可用
- {{Jref java.util.UUID#clockSequence}} —— 时钟序列字段
- {{Jref java.util.UUID#node}} —— 节点字段
- [`UUID`](../index.md) —— 这个类的全部成员
