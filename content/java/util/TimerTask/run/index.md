---
title: run()
compat: java.util.TimerTask#run
---

# run()

```java
public abstract void run()
```

## 描述

这个定时任务要执行的动作。`TimerTask` 是抽象类，子类必须实现 `run()` 来定义任务内容；任务被调度后，由 `Timer` 在它的后台线程中调用这个方法。

一次性任务到点后运行一次；重复任务按调度方式周期性重复调用。方法签名来自 `Runnable` 接口，所以一个 `TimerTask` 也可以直接当作 `Runnable` 交给线程或其他执行器（通常不这样做，定时语义由 `Timer` 负责）。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/TimerTask/TimerTaskBasics.java#run -->
```java
final CountDownLatch runLatch = new CountDownLatch(1);
Timer runTimer = new Timer("run-demo", true);
runTimer.schedule(new TimerTask() {
    public void run() {
        System.out.println("run 方法在 Timer 的线程里被调用");
// => run 方法在 Timer 的线程里被调用
        runLatch.countDown();
    }
}, 10);
System.out.println("等待 run 完成 -> " + runLatch.await(2, TimeUnit.SECONDS));
// => 等待 run 完成 -> true
runTimer.cancel();
```
<!-- /doctest -->

匿名子类重写 `run()`，用 `Timer.schedule(task, 10)` 调度后，`run` 在定时器线程里被调用并打印内容；主线程用 `CountDownLatch` 等它执行完。

## 版本兼容性

{{Compat java.util.TimerTask#run}}

## 参见

- {{Jref java.util.TimerTask#cancel}} —— 取消任务，阻止后续执行
- {{Jref java.util.TimerTask#scheduledExecutionTime}} —— 在 `run` 内部判断本次执行是否迟到
- [`TimerTask`](../index.md) —— 这个类型的全部成员
- [`Runnable.run`](../../../../java/lang/Runnable/index.md) —— 本方法重写的接口方法
