---
title: currentThread()
compat: java.lang.Thread#currentThread
---

# currentThread()

```java
public static Thread currentThread()
```

## 描述

`Thread` 的静态方法 **`currentThread()`** 返回对当前正在执行的线程对象的引用。

## 返回值

返回正在执行的线程对象，类型是 `Thread`，不会为 `null`。在 `main` 方法里调用得到的是主线程对象；在某个子线程的 `run()` 里调用得到的就是那个子线程对象本身。多次在同一个线程里调用会返回同一个对象引用。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#currentThread-basic -->
```java
Thread main = Thread.currentThread();
System.out.println("当前线程名称 -> " + main.getName());
// => 当前线程名称 -> main
System.out.println("两次调用返回同一对象 -> " + (Thread.currentThread() == main));
// => 两次调用返回同一对象 -> true
java.util.concurrent.atomic.AtomicReference<Thread> seenThread = new java.util.concurrent.atomic.AtomicReference<>();
Thread selfWorker = new Thread(() -> seenThread.set(Thread.currentThread()), "self-thread");
selfWorker.start();
selfWorker.join();
System.out.println("run 内 currentThread() == selfWorker -> " + (seenThread.get() == selfWorker));
// => run 内 currentThread() == selfWorker -> true
System.out.println("run 内取到的线程名称 -> " + seenThread.get().getName());
// => run 内取到的线程名称 -> self-thread
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#currentThread}}

## 参见

- {{Jref java.lang.Thread#getName}} —— 读取当前线程的名称
- {{Jref java.lang.Thread#getId}} —— 读取当前线程的标识符
- {{Jref java.lang.Thread#getState}} —— 查看当前线程的状态
- [`Thread`](../index.md) —— 这个类型的全部成员
