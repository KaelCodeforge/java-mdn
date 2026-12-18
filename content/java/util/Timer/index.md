---
title: Timer
compat: java.util.Timer
---

# Timer

**`Timer`** 是给线程安排「将来执行」任务的工具：任务可以只执行一次，也可以按固定间隔重复执行，全部由与这个 `Timer` 对应的一个后台线程顺序完成。

## 描述

每个 `Timer` 对象对应**一个**后台线程，这个线程按顺序执行该定时器的所有任务。定时任务应当尽快完成：如果某个任务耗时过长，就会「霸占」线程，进而推迟后续任务的执行；被推迟的任务可能挤在一起，在慢任务终于结束时连续快速地执行。

当 `Timer` 对象的最后一个活引用消失，**并且**所有尚未完成的任务都执行完毕之后，定时器的任务执行线程会优雅终止（并可以被垃圾回收）。不过这一过程可能需要任意长的时间。默认情况下，任务执行线程不是守护线程，因此它可能阻止应用退出。如果调用方希望尽快终止定时器的任务执行线程，应当调用该定时器的 `cancel` 方法。

如果定时器的任务执行线程意外终止（例如因为线程的 `stop` 方法被调用），之后再向这个定时器安排任务会像调用过 `cancel` 方法一样抛出 `IllegalStateException`。

`Timer` 类是**线程安全**的：多个线程可以共享同一个 `Timer` 对象，不需要额外的同步。它**不提供实时性保证**：任务调度基于 `Object.wait(long)` 实现。

`java.util.concurrent` 包中的 `ScheduledThreadPoolExecutor` 是按给定速率或延迟重复执行任务的线程池，实际上是 `Timer` / `TimerTask` 组合更通用的替代品：它允许配置多个工作线程、接受不同的时间单位，并且不要求继承 `TimerTask`（实现 `Runnable` 即可）。把 `ScheduledThreadPoolExecutor` 配置为单线程时，它等价于 `Timer`。

实现说明：`Timer` 可以扩展支持大量并发安排的任务（数千个任务没有问题）。它在内部用二叉堆表示任务队列，因此安排一个任务的代价是 O(log n)，其中 n 是当前并发安排的任务数。所有构造器都会启动一个定时器线程。

## 示例

<!-- doctest java/util/Timer/TimerBasics.java#class-demo -->
```java
final Timer demo = new Timer("class-demo", true);
final CountDownLatch demoLatch = new CountDownLatch(1);
demo.schedule(new TimerTask() {
    public void run() {
        System.out.println("定时任务在后台线程执行");
// => 定时任务在后台线程执行
        demoLatch.countDown();
    }
}, 10);
System.out.println("等待任务完成 -> " + demoLatch.await(2, TimeUnit.SECONDS));
// => 等待任务完成 -> true
demo.cancel();
```
<!-- /doctest -->

## 成员一览

{{Members java.util.Timer}}

## 版本兼容性

{{Compat java.util.Timer}}

{{MemberCompat java.util.Timer}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`TimerTask`](../TimerTask/index.md) —— `Timer` 调度的任务类型
- `java.util.concurrent.ScheduledThreadPoolExecutor` —— 更通用的定时任务线程池
- [`Object`](../../lang/Object/index.md) —— `wait(long)` 是定时器的等待基础
