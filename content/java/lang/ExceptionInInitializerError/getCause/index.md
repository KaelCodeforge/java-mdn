---
title: getCause()
compat: java.lang.ExceptionInInitializerError#getCause
generated: true
---

# getCause()

`ExceptionInInitializerError` 的 `getCause` 是实例方法，不接收参数，返回 `Throwable`。

```java
public Throwable getCause()
```

> 规范原文：Returns the cause of this error (the exception that occurred during a static initialization that caused this error to be created)

## 返回值

the cause of this error or null if the cause is nonexistent or unknown

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ExceptionInInitializerError#getCause}}

## 参见

- {{Jref java.lang.ExceptionInInitializerError#getException}} —— 同类的方法，放在一起看更清楚
- [`ExceptionInInitializerError`](../index.md) —— 这个类型的全部成员