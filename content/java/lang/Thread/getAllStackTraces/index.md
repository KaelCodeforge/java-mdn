---
title: getAllStackTraces()
compat: java.lang.Thread#getAllStackTraces
generated: true
---

# getAllStackTraces()

`Thread` 的 `getAllStackTraces` 是静态方法，不接收参数，返回 `Map<Thread, StackTraceElement[]>`。

```java
public static Map<Thread, StackTraceElement[]> getAllStackTraces()
```

> 规范原文：Returns a map of stack traces for all live threads. The map keys are threads and each map value is an array of StackTraceElement that represents the stack dump of the corresponding Thread. The returned stack traces are in the format specified for the getStackTrace method. The threads may be executing while this method is called. The stack trace of each thread only represents a snapshot and each st…

## 返回值

a Map from Thread to an array of StackTraceElement that represents the stack trace of the corresponding thread

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager exists and its checkPermission method doesn't al… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#getAllStackTraces}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员