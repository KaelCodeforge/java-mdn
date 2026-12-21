---
title: resume()
compat: java.lang.ThreadGroup#resume
---

# resume()

```java
public final void resume()
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`resume()` 恢复本线程组中所有被挂起的线程。方法先调用本组的 `checkAccess()`，然后对本组及所有子组中的每个线程调用 `Thread.resume()`。

该方法**已废弃**：它只用于配合 {{Jref java.lang.ThreadGroup#suspend}} 和 `Thread.suspend`，而挂起操作本身容易导致死锁。新代码不应使用挂起/恢复，改用协作式中断或 `wait`/`notify` 之类的机制控制线程。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程不允许访问本线程组或组内的线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupDeprecated.java#resume-basic -->
```java
ThreadGroup resumeGroup = new ThreadGroup("resume-demo");
CountDownLatch resumeGate = new CountDownLatch(1);
Thread resumedWorker = new Thread(resumeGroup, () -> {
    try {
        resumeGate.await();
    } catch (InterruptedException e) {
        // 结束
    }
}, "resume-worker");
resumedWorker.start();
resumeGroup.suspend();
resumeGroup.resume();
resumeGate.countDown();
resumedWorker.join();
System.out.println("resume() 恢复后线程继续运行并结束 -> " + !resumedWorker.isAlive());
// => resume() 恢复后线程继续运行并结束 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#resume}}

## 参见

- {{Jref java.lang.ThreadGroup#suspend}}：已废弃的挂起操作，与本方法配对
- {{Jref java.lang.ThreadGroup#checkAccess}}：恢复前执行的权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
