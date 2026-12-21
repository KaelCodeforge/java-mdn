---
title: suspend()
compat: java.lang.Thread#suspend
---

# suspend()

```java
public final void suspend()
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

挂起该线程。方法会先无参调用该线程的 `checkAccess`，这可能抛出 `SecurityException`；如果线程存活，则被挂起并停止继续推进执行，直到调用 `resume` 恢复它。

本方法已废弃，因为它容易导致死锁：如果被挂起的目标线程此时正持有保护关键系统资源的监视器锁，在它被恢复之前任何线程都无法访问该资源；而本应负责恢复它的线程如果在调用 `resume` 之前先去获取这个监视器，就会死锁，表现为进程「冻结」。新代码应改用标志变量或 `interrupt` 等协作方式。

对尚未存活（例如还没启动）的线程调用 `suspend` 不会让它被挂起。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程无权修改该线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#suspend-basic -->
```java
Thread suspendDemo = new Thread(() -> {}, "suspend-demo");
suspendDemo.suspend();
suspendDemo.resume();
suspendDemo.start();
suspendDemo.join();
System.out.println("未启动线程 suspend/resume 后仍可正常启动结束 -> " + !suspendDemo.isAlive());
// => 未启动线程 suspend/resume 后仍可正常启动结束 -> true
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#suspend-resume -->
```java
final AtomicBoolean stopFlag = new AtomicBoolean(false);
final AtomicInteger counter = new AtomicInteger();
Thread pauseWorker = new Thread(() -> {
    while (!stopFlag.get()) {
        counter.incrementAndGet();
        Thread.yield();
    }
}, "suspend-resume-demo");
pauseWorker.start();
Thread.sleep(20);
pauseWorker.suspend();
long pausedAt = counter.get();
Thread.sleep(50);
long afterPause = counter.get();
System.out.println("挂起期间计数未增长 -> " + (pausedAt == afterPause));
// => 挂起期间计数未增长 -> true
pauseWorker.resume();
stopFlag.set(true);
pauseWorker.join(2000);
System.out.println("resume 后线程正常结束 -> " + !pauseWorker.isAlive());
// => resume 后线程正常结束 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#suspend}}

## 参见

- {{Jref java.lang.Thread#resume}}：恢复被挂起的线程（同样已废弃）
- {{Jref java.lang.Thread#interrupt}}：推荐的协作式控制方式
- [`Thread`](../index.md)：这个类型的全部成员
