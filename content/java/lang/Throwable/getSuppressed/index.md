---
title: getSuppressed()
compat: java.lang.Throwable#getSuppressed
generated: true
---

# getSuppressed()

`Throwable` 的 `getSuppressed` 是实例方法，不接收参数，返回 `Throwable[]`。

```java
public final Throwable[] getSuppressed()
```

> 规范原文：Returns an array containing all of the exceptions that were suppressed, typically by the try-with-resources statement, in order to deliver this exception. If no exceptions were suppressed or disabled, an empty array is returned. This method is thread-safe. Writes to the returned array do not affect future calls to this method

## 返回值

an array containing all of the exceptions that were suppressed to deliver this exception

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#getSuppressed}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员