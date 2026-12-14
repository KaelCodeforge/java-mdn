---
title: ioException()
compat: java.util.Formatter#ioException
generated: true
---

# ioException()

`Formatter` 的 `ioException` 是实例方法，不接收参数，返回 `IOException`。

```java
public IOException ioException()
```

> 规范原文：Returns the IOException last thrown by this formatter's Appendable. If the destination's append() method never throws IOException, then this method will always return null

## 返回值

The last exception thrown by the Appendable or null if no such exception exists

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Formatter#ioException}}

## 参见

- {{Jref java.util.Formatter#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Formatter#flush}} —— 同类的方法，放在一起看更清楚
- [`Formatter`](../index.md) —— 这个类型的全部成员