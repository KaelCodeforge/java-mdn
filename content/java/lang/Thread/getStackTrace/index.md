---
title: getStackTrace()
compat: java.lang.Thread#getStackTrace
generated: true
---

# getStackTrace()

`Thread` 的 `getStackTrace` 是实例方法，不接收参数，返回 `StackTraceElement[]`。

```java
public StackTraceElement[] getStackTrace()
```

> 规范原文：Returns an array of stack trace elements representing the stack dump of this thread. This method will return a zero-length array if this thread has not started, has started but has not yet been scheduled to run by the system, or has terminated. If the returned array is of non-zero length then the first element of the array represents the top of the stack, which is the most recent method invocation…

## 返回值

an array of StackTraceElement, each represents one stack frame

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager exists and its checkPermission method doesn't al… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#getStackTrace}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员