---
title: UncaughtExceptionHandler
compat: java.lang.Thread#UncaughtExceptionHandler
---

# UncaughtExceptionHandler

`Thread` 里声明的嵌套函数式接口 **`UncaughtExceptionHandler`** 是未捕获异常处理器：当线程因一个未被捕获的异常而突然终止时，虚拟机通过它来处理这个异常。

## 语法

```java
public static interface UncaughtExceptionHandler
```

## 描述

当线程即将因未捕获异常终止时，Java 虚拟机会先向该线程查询它的 `UncaughtExceptionHandler`（即调用 `getUncaughtExceptionHandler()`），然后调用处理器的 `uncaughtException` 方法，把线程对象和异常作为参数传入。

接口只有一个抽象方法：

| 方法 | 作用 |
|---|---|
| `void uncaughtException(Thread t, Throwable e)` | 指定线程 `t` 因未捕获异常 `e` 终止时被调用；这个方法自己抛出的任何异常都会被虚拟机忽略 |

查找处理器有明确的优先级：

1. 线程自己显式设置的处理器（通过 `setUncaughtExceptionHandler`）。
2. 如果没有显式设置，线程所属的 `ThreadGroup` 对象充当处理器。
3. 如果 `ThreadGroup` 没有特殊处理需求，它可以把调用转发给默认未捕获异常处理器（`getDefaultUncaughtExceptionHandler()` 的返回值）。

因为它是函数式接口，可以直接用 lambda 或方法引用来实现，比如 `(t, e) -> log(t.getName(), e)`。需要在整个应用范围内捕获所有线程的未捕获异常时，用 `setDefaultUncaughtExceptionHandler` 设置默认处理器。

## 示例

**为单个线程设置处理器并捕获未捕获异常**

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#UncaughtExceptionHandler-basic -->
```java
java.util.concurrent.atomic.AtomicReference<String> seen = new java.util.concurrent.atomic.AtomicReference<>();
Thread.UncaughtExceptionHandler handler = (thread, error) ->
        seen.set(thread.getName() + " 抛出 " + error.getClass().getSimpleName() + ": " + error.getMessage());
Thread worker = new Thread(() -> {
    throw new IllegalStateException("boom");
}, "handler-worker");
worker.setUncaughtExceptionHandler(handler);
System.out.println("getUncaughtExceptionHandler() == handler -> " + (worker.getUncaughtExceptionHandler() == handler));
// => getUncaughtExceptionHandler() == handler -> true
worker.start();
worker.join();
System.out.println("handler 收到 -> " + seen.get());
// => handler 收到 -> handler-worker 抛出 IllegalStateException: boom
System.out.println("嵌套接口全名 -> " + Thread.UncaughtExceptionHandler.class.getName());
// => 嵌套接口全名 -> java.lang.Thread$UncaughtExceptionHandler
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#UncaughtExceptionHandler}}

## 参见

- {{Jref java.lang.Thread#getUncaughtExceptionHandler}} —— 查询某个线程当前生效的处理器
- {{Jref java.lang.Thread#setUncaughtExceptionHandler}} —— 为单个线程设置处理器
- {{Jref java.lang.Thread#getDefaultUncaughtExceptionHandler}} —— 读取全局默认处理器
- {{Jref java.lang.ThreadGroup#uncaughtException}} —— 线程组作为处理器时的默认实现
- [`Thread`](../index.md) —— 这个类型的全部成员
