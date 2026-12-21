---
title: TimerTask
compat: java.util.TimerTask
---

# TimerTask

**`TimerTask`** 是 `Timer` 可以安排的一次性或重复执行的任务：继承这个抽象类并实现 `run()` 方法，再把实例交给 `Timer` 调度。

## 描述

`TimerTask` 是可由 `Timer` 调度为一次性或重复执行的任务。它是一个实现 `Runnable` 的抽象类，只负责描述「任务是什么」和「任务状态」；什么时候执行由 [`Timer`](../Timer/index.md) 决定。每个任务在生命周期中会经历这些状态：

- **尚未调度**：刚创建，还没交给 `Timer`；
- **已调度**：已经交给 `Timer`，对一次性任务来说还没有执行；
- **已执行**：一次性任务已经执行完（或正在执行）且没有被取消；
- **已取消**：调用过 `cancel()`。

子类必须实现抽象方法 {{Jref java.util.TimerTask#run}}，也就是任务到点时要执行的动作；受保护的构造器 {{Jref java.util.TimerTask#TimerTask}} 只供子类调用。

调度相关的问题都由 `Timer` 处理：一次性任务用 `Timer.schedule`，重复任务用固定速率或固定延迟的方式调度。任务对象本身还提供两个方法：

| 成员 | 作用 |
|---|---|
| {{Jref java.util.TimerTask#cancel}} | 取消任务，返回是否真的阻止了后续执行 |
| {{Jref java.util.TimerTask#scheduledExecutionTime}} | 返回最近一次执行的计划时间，通常在 `run` 里判断是否迟到 |

更多定时任务相关内容见 [`Timer`](../Timer/index.md)。

## 示例

<!-- doctest java/util/TimerTask/TimerTaskBasics.java#class-demo -->
```java
final CountDownLatch demoLatch = new CountDownLatch(1);
Timer demoTimer = new Timer("class-demo", true);
demoTimer.schedule(new TimerTask() {
    public void run() {
        System.out.println("Timer 调用了 TimerTask.run");
// => Timer 调用了 TimerTask.run
        demoLatch.countDown();
    }
}, 10);
System.out.println("等待任务执行 -> " + demoLatch.await(2, TimeUnit.SECONDS));
// => 等待任务执行 -> true
demoTimer.cancel();
```
<!-- /doctest -->

匿名继承 `TimerTask` 并重写 `run()`，交给 `Timer` 调度后，到点由定时器线程调用 `run()`；主线程用 `CountDownLatch` 等待执行完成后再取消定时器。

## 成员一览

{{Members java.util.TimerTask}}

## 版本兼容性

{{Compat java.util.TimerTask}}

{{MemberCompat java.util.TimerTask}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Timer`](../Timer/index.md) —— 调度 `TimerTask` 的定时器
- [`java.lang.Runnable`](../../lang/Runnable/index.md) —— `TimerTask` 实现的接口
- `java.util.concurrent.ScheduledThreadPoolExecutor` —— 更通用的定时任务线程池，不要求继承 `TimerTask`
