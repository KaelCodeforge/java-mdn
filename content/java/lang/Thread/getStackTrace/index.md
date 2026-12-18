---
title: getStackTrace()
compat: java.lang.Thread#getStackTrace
---

# getStackTrace()

```java
public StackTraceElement[] getStackTrace()
```

## 描述

`Thread` 的实例方法 **`getStackTrace()`** 返回表示这个线程调用栈转储的 `StackTraceElement` 数组。

如果安装了安全管理器，而且这个线程不是当前线程，取得栈之前会以 `RuntimePermission("getStackTrace")` 权限调用安全管理器的 `checkPermission`，可能抛出 `SecurityException`。某些虚拟机在特定情况下可能省略一个或多个栈帧。

## 返回值

返回 `StackTraceElement[]`，每个元素代表一个栈帧，不会返回 `null`。以下情况返回长度为 `0` 的数组：这个线程尚未启动、已经启动但还未被系统调度运行、已经终止，或者虚拟机没有它的栈信息。数组非空时，**第一个元素代表栈顶**，也就是序列中最近的一次方法调用；最后一个元素代表栈底，也就是最早的一次调用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPermission` 不允许获取该线程的栈 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Runtime.java#getStackTrace-basic -->
```java
Thread neverStarted = new Thread(() -> {}, "never-started");
System.out.println("未启动线程的栈长度 -> " + neverStarted.getStackTrace().length);
// => 未启动线程的栈长度 -> 0
StackTraceElement[] frames = Thread.currentThread().getStackTrace();
boolean hasMainFrame = false;
for (StackTraceElement element : frames) {
    if ("main".equals(element.getMethodName())) {
        hasMainFrame = true;
    }
}
System.out.println("当前线程栈包含 main 方法 -> " + hasMainFrame);
// => 当前线程栈包含 main 方法 -> true
System.out.println("栈顶元素所在类 -> " + frames[0].getClassName());
// => 栈顶元素所在类 -> java.lang.Thread
java.util.concurrent.CountDownLatch stackReady = new java.util.concurrent.CountDownLatch(1);
java.util.concurrent.CountDownLatch stackRelease = new java.util.concurrent.CountDownLatch(1);
Thread sleeper = new Thread(() -> {
    stackReady.countDown();
    try {
        stackRelease.await();
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
    }
}, "stack-sleeper");
sleeper.start();
stackReady.await();
StackTraceElement[] other = sleeper.getStackTrace();
boolean hasThisClass = false;
for (StackTraceElement element : other) {
    if (element.getClassName().endsWith("ThreadJob021Runtime")) {
        hasThisClass = true;
    }
}
System.out.println("运行中线程的栈非空 -> " + (other.length > 0));
// => 运行中线程的栈非空 -> true
System.out.println("运行中线程的栈包含创建它的类 -> " + hasThisClass);
// => 运行中线程的栈包含创建它的类 -> true
stackRelease.countDown();
sleeper.join();
System.out.println("线程终止后的栈长度 -> " + sleeper.getStackTrace().length);
// => 线程终止后的栈长度 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getStackTrace}}

## 参见

- {{Jref java.lang.Thread#getAllStackTraces}} —— 一次取得所有存活线程的栈
- {{Jref java.lang.Thread#countStackFrames}} —— 已弃用的栈帧计数方法
- {{Jref java.lang.Throwable#getStackTrace}} —— 异常对象上的同形方法
- [`Thread`](../index.md) —— 这个类型的全部成员
