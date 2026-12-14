---
title: randomUUID()
compat: java.util.UUID#randomUUID
generated: true
---

# randomUUID()

`UUID` 的 `randomUUID` 是静态方法，不接收参数，返回 `UUID`。

```java
public static UUID randomUUID()
```

> 规范原文：Static factory to retrieve a type 4 (pseudo randomly generated) UUID. The UUID is generated using a cryptographically strong pseudo random number generator

## 返回值

A randomly generated UUID

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#randomUUID}}

## 参见

- {{Jref java.util.UUID#clockSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#compareTo}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员