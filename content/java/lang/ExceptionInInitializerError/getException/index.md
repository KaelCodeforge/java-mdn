---
title: getException()
compat: java.lang.ExceptionInInitializerError#getException
generated: true
---

# getException()

`ExceptionInInitializerError` 的 `getException` 是实例方法，不接收参数，返回 `Throwable`。

```java
public Throwable getException()
```

> 规范原文：Returns the exception that occurred during a static initialization that caused this error to be created. This method predates the general-purpose exception chaining facility. The Throwable#getCause() method is now the preferred means of obtaining this information

## 返回值

the saved throwable object of this ExceptionInInitializerError, or null if this ExceptionInInitializerError has no saved throwable object

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ExceptionInInitializerError#getException}}

## 参见

- {{Jref java.lang.ExceptionInInitializerError#getCause}} —— 同类的方法，放在一起看更清楚
- [`ExceptionInInitializerError`](../index.md) —— 这个类型的全部成员