---
title: purge()
compat: java.util.Timer#purge
---

# purge()

```java
public int purge()
```

## 描述

`purge` 从这个定时器的任务队列中移除所有已取消的任务。

调用本方法**不会影响定时器的行为**，但会消除队列里对已取消任务的引用；如果这些任务没有其他外部引用，它们就可以被垃圾回收。大多数程序不需要调用这个方法；它面向的是会取消大量任务的少数应用。调用它是以时间换空间：运行时间可能与 n + c log n 成正比，其中 n 是队列中的任务数，c 是已取消的任务数。

在一个安排到本定时器上的任务内部调用 `purge` 也是允许的。

## 返回值

返回 `int`：从队列中移除的任务数量。队列里没有已取消任务时返回 `0`。

## 示例

<!-- doctest java/util/Timer/TimerBasics.java#purge-basic -->
```java
final Timer purgeTimer = new Timer("purge-demo", true);
final CountDownLatch blockerStarted = new CountDownLatch(1);
final CountDownLatch releaseBlocker = new CountDownLatch(1);
purgeTimer.schedule(new TimerTask() {
    public void run() {
        blockerStarted.countDown();
        try {
            releaseBlocker.await();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}, 0);
System.out.println("计时线程正忙（任务执行中）-> " + blockerStarted.await(2, TimeUnit.SECONDS));
// => 计时线程正忙（任务执行中）-> true
TimerTask cancelled1 = new TimerTask() {
    public void run() {
    }
};
TimerTask cancelled2 = new TimerTask() {
    public void run() {
    }
};
TimerTask alive = new TimerTask() {
    public void run() {
    }
};
purgeTimer.schedule(cancelled1, 60000);
purgeTimer.schedule(cancelled2, 60000);
purgeTimer.schedule(alive, 60000);
System.out.println("首次 cancel 任务 -> " + cancelled1.cancel());
// => 首次 cancel 任务 -> true
System.out.println("再次 cancel 同一任务 -> " + cancelled1.cancel());
// => 再次 cancel 同一任务 -> false
cancelled2.cancel();
System.out.println("purge 移除的已取消任务数 -> " + purgeTimer.purge());
// => purge 移除的已取消任务数 -> 2
System.out.println("再次 purge -> " + purgeTimer.purge());
// => 再次 purge -> 0
releaseBlocker.countDown();
purgeTimer.cancel();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Timer#purge}}

## 参见

- {{Jref java.util.Timer#cancel}} —— 取消单个任务或整个定时器
- {{Jref java.util.Timer#schedule-TimerTask-Date}} —— 安排任务
- [`Timer`](../index.md) —— 这个类型的全部成员
