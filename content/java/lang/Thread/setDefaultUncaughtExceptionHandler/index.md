---
title: setDefaultUncaughtExceptionHandler()
compat: java.lang.Thread#setDefaultUncaughtExceptionHandler
generated: true
---

# setDefaultUncaughtExceptionHandler()

`Thread` 的 `setDefaultUncaughtExceptionHandler` 是静态方法，接收 1 个参数。

```java
public static void setDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler eh)
```

> 规范原文：Set the default handler invoked when a thread abruptly terminates due to an uncaught exception, and no other handler has been defined for that thread. Uncaught exception handling is controlled first by the thread, then by the thread's ThreadGroup object and finally by the default uncaught exception handler. If the thread does not have an explicit uncaught exception handler set, and the thread's th…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>eh</code></dt>
<dd>the object to use as the default uncaught exception handler. If null then there is no defa…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager is present and it denies RuntimePermission ( set… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#setDefaultUncaughtExceptionHandler}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员