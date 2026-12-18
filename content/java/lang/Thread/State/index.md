---
title: State
compat: java.lang.Thread#State
---

# State

`Thread` 里声明的嵌套枚举 **`State`** 表示线程的生命周期状态。线程某一时刻只能处于其中一种状态，通过 `Thread.getState()` 读取。

## 语法

```java
public static final enum State
```

## 描述

`State` 有六个枚举常量，完整覆盖线程从创建到终止的各个阶段：

| 常量 | 含义 |
|---|---|
| `NEW` | 尚未启动的线程所处的状态 |
| `RUNNABLE` | 在 Java 虚拟机中执行的线程所处的状态；它可能正在等待操作系统提供的处理器等资源 |
| `BLOCKED` | 阻塞等待监视器锁的线程所处的状态：正在等待进入或重新进入 `synchronized` 块/方法，或调用 `Object.wait()` 后等待重新进入 |
| `WAITING` | 无限期等待另一个线程执行某个动作的线程所处的状态：调用了不带超时的 `Object.wait()`、`Thread.join()` 或 `LockSupport.park()` |
| `TIMED_WAITING` | 带指定等待时间等待另一个线程执行动作的线程所处的状态：调用了 `Thread.sleep`、带超时的 `Object.wait`、带超时的 `Thread.join`、`LockSupport.parkNanos` 或 `LockSupport.parkUntil` |
| `TERMINATED` | 已经退出的线程所处的状态，即执行已经结束 |

有两点需要留意：

- 同一时刻线程只能处于一种状态，这个状态是虚拟机层面的状态，**不反映操作系统的线程状态**。
- `getState()` 是为监控系统状态设计的，不能拿它做同步控制（例如用轮询 `TERMINATED` 来代替 `join()` 并不可靠，也不保证内存可见性之外的语义）。

## 示例

**枚举常量与 NEW / TERMINATED**

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#State-basic -->
```java
System.out.println("State 常量 -> " + java.util.Arrays.toString(Thread.State.values()));
// => State 常量 -> [NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED]
Thread fresh = new Thread(() -> {}, "state-fresh");
System.out.println("未启动 -> " + fresh.getState());
// => 未启动 -> NEW
fresh.start();
fresh.join();
System.out.println("执行完毕 -> " + fresh.getState());
// => 执行完毕 -> TERMINATED
System.out.println("嵌套枚举全名 -> " + Thread.State.class.getName());
// => 嵌套枚举全名 -> java.lang.Thread$State
```
<!-- /doctest -->

**观察到 WAITING 与 TIMED_WAITING**

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#State-waiting -->
```java
java.util.concurrent.CountDownLatch release = new java.util.concurrent.CountDownLatch(1);
Thread waiting = new Thread(() -> {
    try {
        release.await();
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
    }
}, "state-waiting");
waiting.start();
while (waiting.getState() != Thread.State.WAITING) {
    Thread.yield();
}
System.out.println("无限等待 -> " + waiting.getState());
// => 无限等待 -> WAITING
release.countDown();
waiting.join();
Thread sleeper = new Thread(() -> {
    try {
        Thread.sleep(200L);
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
    }
}, "state-sleeper");
sleeper.start();
while (sleeper.getState() != Thread.State.TIMED_WAITING) {
    Thread.yield();
}
System.out.println("限时等待 -> " + sleeper.getState());
// => 限时等待 -> TIMED_WAITING
sleeper.join();
System.out.println("sleeper 结束后 -> " + sleeper.getState());
// => sleeper 结束后 -> TERMINATED
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#State}}

## 参见

- {{Jref java.lang.Thread#getState}} —— 读取线程当前所处的状态
- {{Jref java.lang.Thread#sleep-long}} —— 使线程进入 `TIMED_WAITING`
- {{Jref java.lang.Thread#join}} —— 无限期等待时使调用线程进入 `WAITING`
- [`Thread`](../index.md) —— 这个类型的全部成员
