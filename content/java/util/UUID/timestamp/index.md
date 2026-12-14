---
title: timestamp()
compat: java.util.UUID#timestamp
generated: true
---

# timestamp()

`UUID` 的 `timestamp` 是实例方法，不接收参数，返回 `long`。

```java
public long timestamp()
```

> 规范原文：The timestamp value associated with this UUID. The 60 bit timestamp value is constructed from the time_low, time_mid, and time_hi fields of this UUID. The resulting timestamp is measured in 100-nanosecond units since midnight, October 15, 1582 UTC. The timestamp value is only meaningful in a time-based UUID, which has version type 1. If this UUID is not a time-based UUID then this method throws Un…

## 返回值

The timestamp of this UUID

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If this UUID is not a version 1 UUID | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#timestamp}}

## 参见

- {{Jref java.util.UUID#clockSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#compareTo}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员