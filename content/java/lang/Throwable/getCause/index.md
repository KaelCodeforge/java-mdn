---
title: getCause()
compat: java.lang.Throwable#getCause
generated: true
---

# getCause()

`Throwable` 的 `getCause` 是实例方法，不接收参数，返回 `Throwable`。

```java
public Throwable getCause()
```

> 规范原文：Returns the cause of this throwable or null if the cause is nonexistent or unknown. (The cause is the throwable that caused this throwable to get thrown.) This implementation returns the cause that was supplied via one of the constructors requiring a Throwable, or that was set after creation with the #initCause(Throwable) method. While it is typically unnecessary to override this method, a subclas…

## 返回值

the cause of this throwable or null if the cause is nonexistent or unknown

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#getCause}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员