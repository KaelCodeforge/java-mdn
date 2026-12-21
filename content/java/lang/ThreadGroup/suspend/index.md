---
title: suspend()
compat: java.lang.ThreadGroup#suspend
---

# suspend()

```java
public final void suspend()
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`suspend()` 挂起本线程组中的所有线程。方法先调用本组的 `checkAccess()`，然后对本组以及所有子组中的每个线程调用 `Thread.suspend()`。

该方法**已废弃**，因为容易导致死锁：被挂起的线程可能正持有某个锁，其他线程再去获取这个锁就会永远阻塞。需要暂停或停止线程时，改用协作式机制（如 `wait`/`notify`、`LockSupport.park` 或中断标志）。如果目标线程组里包含当前线程，挂起后当前线程自己也会被暂停，必须由其他线程恢复。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程不允许访问本线程组或组内的线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupDeprecated.java#suspend-basic -->
```java
ThreadGroup suspendGroup = new ThreadGroup("suspend-demo");
CountDownLatch suspendGate = new CountDownLatch(1);
Thread suspendedWorker = new Thread(suspendGroup, () -> {
    try {
        suspendGate.await();
    } catch (InterruptedException e) {
        // 结束
    }
}, "suspend-worker");
suspendedWorker.start();
suspendGroup.suspend();
suspendGroup.resume();
suspendGate.countDown();
suspendedWorker.join();
System.out.println("suspend() 后再 resume()，线程正常结束 -> " + !suspendedWorker.isAlive());
// => suspend() 后再 resume()，线程正常结束 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#suspend}}

## 参见

- {{Jref java.lang.ThreadGroup#resume}}：已废弃的恢复操作，与本方法配对
- {{Jref java.lang.ThreadGroup#stop}}：已废弃的强制停止方式
- {{Jref java.lang.ThreadGroup#checkAccess}}：挂起前执行的权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
