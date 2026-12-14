---
title: getUncaughtExceptionHandler()
compat: java.lang.Thread#getUncaughtExceptionHandler
generated: true
---

# getUncaughtExceptionHandler()

`Thread` 的 `getUncaughtExceptionHandler` 是实例方法，不接收参数，返回 `Thread.UncaughtExceptionHandler`。

```java
public Thread.UncaughtExceptionHandler getUncaughtExceptionHandler()
```

> 规范原文：Returns the handler invoked when this thread abruptly terminates due to an uncaught exception. If this thread has not had an uncaught exception handler explicitly set then this thread's ThreadGroup object is returned, unless this thread has terminated, in which case null is returned

## 返回值

the uncaught exception handler for this thread

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#getUncaughtExceptionHandler}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员