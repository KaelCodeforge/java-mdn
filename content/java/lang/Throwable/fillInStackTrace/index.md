---
title: fillInStackTrace()
compat: java.lang.Throwable#fillInStackTrace
generated: true
---

# fillInStackTrace()

`Throwable` 的 `fillInStackTrace` 是实例方法，不接收参数，返回 `Throwable`。

```java
public Throwable fillInStackTrace()
```

> 规范原文：Fills in the execution stack trace. This method records within this Throwable object information about the current state of the stack frames for the current thread. If the stack trace of this Throwable writable, calling this method has no effect

## 返回值

a reference to this Throwable instance

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#fillInStackTrace}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#getCause}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员