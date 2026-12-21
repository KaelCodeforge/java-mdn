---
title: interrupt()
compat: java.lang.ThreadGroup#interrupt
---

# interrupt()

```java
public final void interrupt()
```

## 描述

`interrupt()` 中断本线程组中的所有线程。方法先调用本组的 `checkAccess()`，然后对本组以及所有子组中的每个线程调用 `Thread.interrupt()`。

这是对整棵子树的一次批量中断：递归覆盖所有后代子组。它只设置线程的中断状态、唤醒阻塞在可中断方法上的线程，具体如何响应由线程自己的代码决定。需要停止某个线程组时，优先用这个方法配合线程的协作式退出逻辑。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程不允许访问本线程组或组内的线程 | `SecurityException` |

## 示例

**本组和子组里的线程都会被中断**

<!-- doctest java/lang/ThreadGroup/ThreadGroupThreads.java#interrupt-basic -->
```java
ThreadGroup intRoot = new ThreadGroup("interrupt-root");
ThreadGroup intChild = new ThreadGroup(intRoot, "interrupt-child");
CountDownLatch intStarted = new CountDownLatch(2);
final boolean[] interrupted = new boolean[2];
Thread intRootThread = new Thread(intRoot, () -> {
    intStarted.countDown();
    try {
        Thread.sleep(60000);
    } catch (InterruptedException e) {
        interrupted[0] = true;
    }
}, "root-worker");
Thread intChildThread = new Thread(intChild, () -> {
    intStarted.countDown();
    try {
        Thread.sleep(60000);
    } catch (InterruptedException e) {
        interrupted[1] = true;
    }
}, "child-worker");
intRootThread.start();
intChildThread.start();
intStarted.await();
intRoot.interrupt();
intRootThread.join();
intChildThread.join();
System.out.println("本组线程被中断 -> " + interrupted[0]);
// => 本组线程被中断 -> true
System.out.println("子组线程也被递归中断 -> " + interrupted[1]);
// => 子组线程也被递归中断 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#interrupt}}

## 参见

- {{Jref java.lang.Thread#interrupt}}：对单个线程调用的底层操作
- {{Jref java.lang.ThreadGroup#stop}}：已废弃的强制停止方式
- {{Jref java.lang.ThreadGroup#checkAccess}}：批量中断前执行的权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
