---
title: flush()
compat: java.util.Formatter#flush
generated: true
---

# flush()

`Formatter` 的 `flush` 是实例方法，不接收参数。

```java
public void flush()
```

> 规范原文：Flushes this formatter. If the destination implements the java.io.Flushable interface, its flush method will be invoked. Flushing a formatter writes any buffered output in the destination to the underlying stream

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If this formatter has been closed by invoking its #close() method | `FormatterClosedException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Formatter#flush}}

## 参见

- {{Jref java.util.Formatter#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Formatter#format-Locale-String-Object}} —— 同类的方法，放在一起看更清楚
- [`Formatter`](../index.md) —— 这个类型的全部成员