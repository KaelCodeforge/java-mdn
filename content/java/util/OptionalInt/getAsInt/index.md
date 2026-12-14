---
title: getAsInt()
compat: java.util.OptionalInt#getAsInt
generated: true
---

# getAsInt()

`OptionalInt` 的 `getAsInt` 是实例方法，不接收参数，返回 `int`。

```java
public int getAsInt()
```

> 规范原文：If a value is present in this OptionalInt, returns the value, otherwise throws NoSuchElementException

## 返回值

the value held by this OptionalInt

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if there is no value present | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.OptionalInt#getAsInt}}

## 参见

- {{Jref java.util.OptionalInt#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.OptionalInt#equals}} —— 同类的方法，放在一起看更清楚
- [`OptionalInt`](../index.md) —— 这个类型的全部成员