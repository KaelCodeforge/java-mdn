---
title: setUncaughtExceptionHandler()
compat: java.lang.Thread#setUncaughtExceptionHandler
generated: true
---

# setUncaughtExceptionHandler()

`Thread` 的 `setUncaughtExceptionHandler` 是实例方法，接收 1 个参数。

```java
public void setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler eh)
```

> 规范原文：Set the handler invoked when this thread abruptly terminates due to an uncaught exception. A thread can take full control of how it responds to uncaught exceptions by having its uncaught exception handler explicitly set. If no such handler is set then the thread's ThreadGroup object acts as its handler

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>eh</code></dt>
<dd>the object to use as this thread's uncaught exception handler. If null then this thread ha…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the current thread is not allowed to modify this thread | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#setUncaughtExceptionHandler}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员