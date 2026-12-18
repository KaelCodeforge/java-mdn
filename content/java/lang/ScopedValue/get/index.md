---
title: get()
compat: java.lang.ScopedValue#get
generated: true
---

# get()

`ScopedValue` 的 `get` 是实例方法，不接收参数，返回 `T`。

```java
public T get()
```

> 规范原文：{@return the value of the scoped value if bound in the current thread}

## 返回值

返回 `T`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the scoped value is not bound | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ScopedValue#get}}

## 参见

- {{Jref java.lang.ScopedValue#hashCode}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ScopedValue#isBound}} —— 同类的方法，放在一起看更清楚
- [`ScopedValue`](../index.md) —— 这个类型的全部成员