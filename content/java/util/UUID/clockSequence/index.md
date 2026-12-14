---
title: clockSequence()
compat: java.util.UUID#clockSequence
generated: true
---

# clockSequence()

`UUID` 的 `clockSequence` 是实例方法，不接收参数，返回 `int`。

```java
public int clockSequence()
```

> 规范原文：The clock sequence value associated with this UUID. The 14 bit clock sequence value is constructed from the clock sequence field of this UUID. The clock sequence field is used to guarantee temporal uniqueness in a time-based UUID. The clockSequence value is only meaningful in a time-based UUID, which has version type 1. If this UUID is not a time-based UUID then this method throws UnsupportedOpera…

## 返回值

The clock sequence of this UUID

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If this UUID is not a version 1 UUID | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#clockSequence}}

## 参见

- {{Jref java.util.UUID#compareTo}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#equals}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员