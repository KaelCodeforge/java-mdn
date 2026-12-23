---
title: orElseThrow()
compat: java.lang.StableValue#orElseThrow
generated: true
---

# orElseThrow()

```java
public abstract T orElseThrow()
```

## 描述

返回内容，未设置则抛 NoSuchElementException

`StableValue` 的 `orElseThrow` 是实例方法，不接收参数，返回 `T`。

> 规范原文：the contents if set, otherwise, throws NoSuchElementException

## 返回值

返回 `T`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if no contents is set | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#orElseThrow}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员