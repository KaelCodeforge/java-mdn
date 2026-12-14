---
title: getAsDouble()
compat: java.util.OptionalDouble#getAsDouble
generated: true
---

# getAsDouble()

`OptionalDouble` 的 `getAsDouble` 是实例方法，不接收参数，返回 `double`。

```java
public double getAsDouble()
```

> 规范原文：If a value is present in this OptionalDouble, returns the value, otherwise throws NoSuchElementException

## 返回值

the value held by this OptionalDouble

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if there is no value present | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.OptionalDouble#getAsDouble}}

## 参见

- {{Jref java.util.OptionalDouble#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.OptionalDouble#equals}} —— 同类的方法，放在一起看更清楚
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员