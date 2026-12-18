---
title: countStackFrames()
compat: java.lang.Thread#countStackFrames
---

# countStackFrames()

```java
public int countStackFrames()
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Thread` 的实例方法 **`countStackFrames()`** 统计这个线程的栈帧数量。调用时目标线程必须处于被挂起（suspended）的状态。本方法已标记为弃用：它的定义依赖同样已弃用的 `suspend()`，而且结果从来没有被良好定义过。

由于 `suspend()` 容易导致死锁、已被弃用，依赖它的 `countStackFrames()` 也一并被弃用。需要查看线程调用栈时，用 `getStackTrace()` 取得栈帧数组，再取 `length` 即可；要获取所有线程的快照则用 `getAllStackTraces()`。

## 返回值

返回 `int`，表示这个线程的栈帧数。在实现中，尚未启动的线程返回 `0`；如果线程已经在运行但没有被挂起，则不会正常返回，而是抛出 `IllegalThreadStateException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个线程没有处于挂起状态 | `IllegalThreadStateException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Runtime.java#countStackFrames-basic -->
```java
Thread countFresh = new Thread(() -> {}, "never-started");
System.out.println("未启动线程的栈帧数 -> " + countFresh.countStackFrames());
// => 未启动线程的栈帧数 -> 0
java.util.concurrent.CountDownLatch countRelease = new java.util.concurrent.CountDownLatch(1);
Thread running = new Thread(() -> {
    try {
        countRelease.await();
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
    }
}, "not-suspended");
running.start();
try {
    running.countStackFrames();
} catch (IllegalThreadStateException ex) {
    System.out.println("运行中且未 suspend 的线程 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => 运行中且未 suspend 的线程 -> java.lang.IllegalThreadStateException: this thread is not suspended
} finally {
    countRelease.countDown();
    running.join();
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#countStackFrames}}

## 参见

- {{Jref java.lang.Thread#getStackTrace}} —— 推荐的替代方法：取得栈帧数组
- {{Jref java.lang.Thread#suspend}} —— 本方法要求线程先被它挂起
- [`Thread`](../index.md) —— 这个类型的全部成员
