---
title: getUncaughtExceptionHandler()
compat: java.lang.Thread#getUncaughtExceptionHandler
---

# getUncaughtExceptionHandler()

```java
public Thread.UncaughtExceptionHandler getUncaughtExceptionHandler()
```

## 描述

`Thread` 的实例方法 **`getUncaughtExceptionHandler()`** 返回该线程因未捕获异常而突然终止时所调用的处理器。若该线程没有显式设置过处理器，则由它的 `ThreadGroup` 对象充当默认处理器。

## 返回值

该线程的未捕获异常处理器，类型是 `Thread.UncaughtExceptionHandler`；若线程已经终止，则返回 `null`。返回值有三种情况：

| 情况 | 返回值 |
|---|---|
| 通过 `setUncaughtExceptionHandler` 显式设置过 | 那块处理器对象本身（与设置的是同一实例） |
| 从未显式设置，且线程尚未终止 | 该线程所属的 `ThreadGroup` 对象（与 `getThreadGroup()` 是同一实例） |
| 线程已经终止 | `null` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#getUncaughtExceptionHandler-basic -->
```java
Thread handlerDemo = new Thread(() -> {}, "handler-demo");
System.out.println("未显式设置时返回线程组 -> " + (handlerDemo.getUncaughtExceptionHandler() == handlerDemo.getThreadGroup()));
// => 未显式设置时返回线程组 -> true
Thread.UncaughtExceptionHandler custom = (thread, error) -> {};
handlerDemo.setUncaughtExceptionHandler(custom);
System.out.println("显式设置后返回同一实例 -> " + (handlerDemo.getUncaughtExceptionHandler() == custom));
// => 显式设置后返回同一实例 -> true
handlerDemo.start();
handlerDemo.join();
System.out.println("线程终止后 getUncaughtExceptionHandler() -> " + handlerDemo.getUncaughtExceptionHandler());
// => 线程终止后 getUncaughtExceptionHandler() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getUncaughtExceptionHandler}}

## 参见

- {{Jref java.lang.Thread#setUncaughtExceptionHandler}}：为线程显式设置处理器
- {{Jref java.lang.Thread#setDefaultUncaughtExceptionHandler}}：设置全局默认处理器
- {{Jref java.lang.Thread#getThreadGroup}}：未设置处理器时返回的兜底对象
- [`Thread`](../index.md)：这个类型的全部成员
