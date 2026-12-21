---
title: stop()
compat: java.lang.ThreadGroup#stop
---

# stop()

```java
public final void stop()
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`stop()` 停止本线程组中的所有线程。方法先调用本组的 `checkAccess()`，然后对本组以及所有子组中的每个线程调用 `Thread.stop()`。

该方法**已废弃**，因为本质上不安全：`Thread.stop()` 会在线程执行的任意位置异步抛出 `ThreadDeath`，可能让对象停留在不一致的状态、锁被释放而数据只改了一半。需要停止线程或线程组时，改用 {{Jref java.lang.ThreadGroup#interrupt}} 并让线程协作地退出。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程不允许访问本线程组或组内的线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupDeprecated.java#stop-basic -->
```java
ThreadGroup stopGroup = new ThreadGroup("stop-demo");
CountDownLatch stopStarted = new CountDownLatch(1);
Thread victim = new Thread(stopGroup, () -> {
    stopStarted.countDown();
    try {
        Thread.sleep(60000);
    } catch (InterruptedException e) {
        // stop 抛出的 ThreadDeath 会直接结束线程
    }
}, "victim");
victim.start();
stopStarted.await();
stopGroup.stop();
victim.join();
System.out.println("stop() 后线程存活 -> " + victim.isAlive());
// => stop() 后线程存活 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#stop}}

## 参见

- {{Jref java.lang.ThreadGroup#interrupt}}：推荐的中断方式
- {{Jref java.lang.ThreadGroup#suspend}}：已废弃的挂起操作
- {{Jref java.lang.ThreadGroup#checkAccess}}：停止前执行的权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
