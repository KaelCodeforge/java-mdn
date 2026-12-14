---
title: get()
compat: java.util.Optional#get
generated: true
---

# get()

直接取值，空的时候抛 NoSuchElementException

`Optional` 的 `get` 是实例方法，不接收参数，返回 `T`。

```java
public T get()
```

> 规范原文：If a value is present in this Optional, returns the value, otherwise throws NoSuchElementException

## 返回值

the non-null value held by this Optional

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if there is no value present | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Optional#get}}

## 参见

- {{Jref java.util.Optional#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#equals}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员