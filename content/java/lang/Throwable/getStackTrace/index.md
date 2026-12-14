---
title: getStackTrace()
compat: java.lang.Throwable#getStackTrace
generated: true
---

# getStackTrace()

`Throwable` 的 `getStackTrace` 是实例方法，不接收参数，返回 `StackTraceElement[]`。

```java
public StackTraceElement[] getStackTrace()
```

> 规范原文：Provides programmatic access to the stack trace information printed by #printStackTrace(). Returns an array of stack trace elements, each representing one stack frame. The zeroth element of the array (assuming the array's length is non-zero) represents the top of the stack, which is the last method invocation in the sequence. Typically, this is the point at which this throwable was created and thr…

## 返回值

an array of stack trace elements representing the stack trace pertaining to this throwable

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#getStackTrace}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员