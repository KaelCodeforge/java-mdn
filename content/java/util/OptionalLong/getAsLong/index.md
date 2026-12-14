---
title: getAsLong()
compat: java.util.OptionalLong#getAsLong
generated: true
---

# getAsLong()

`OptionalLong` 的 `getAsLong` 是实例方法，不接收参数，返回 `long`。

```java
public long getAsLong()
```

> 规范原文：If a value is present in this OptionalLong, returns the value, otherwise throws NoSuchElementException

## 返回值

the value held by this OptionalLong

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if there is no value present | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.OptionalLong#getAsLong}}

## 参见

- {{Jref java.util.OptionalLong#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.OptionalLong#equals}} —— 同类的方法，放在一起看更清楚
- [`OptionalLong`](../index.md) —— 这个类型的全部成员