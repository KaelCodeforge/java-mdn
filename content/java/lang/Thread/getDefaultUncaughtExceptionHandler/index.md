---
title: getDefaultUncaughtExceptionHandler()
compat: java.lang.Thread#getDefaultUncaughtExceptionHandler
generated: true
---

# getDefaultUncaughtExceptionHandler()

`Thread` 的 `getDefaultUncaughtExceptionHandler` 是静态方法，不接收参数，返回 `Thread.UncaughtExceptionHandler`。

```java
public static Thread.UncaughtExceptionHandler getDefaultUncaughtExceptionHandler()
```

> 规范原文：Returns the default handler invoked when a thread abruptly terminates due to an uncaught exception. If the returned value is null, there is no default

## 返回值

the default uncaught exception handler for all threads

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#getDefaultUncaughtExceptionHandler}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员