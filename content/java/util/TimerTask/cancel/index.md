---
title: cancel()
compat: java.util.TimerTask#cancel
---

# cancel()

```java
public boolean cancel()
```

## 描述

取消这个定时任务。

取消后的效果按任务当前状态而定：

- 如果任务已调度为**一次性执行**且尚未运行，或者尚未被调度：它永远不会运行；
- 如果任务已调度为**重复执行**：它不会再运行；
- 如果调用时任务正在运行，本次执行会跑完，但之后不会再执行。

在重复任务的 `run` 方法内部调用本方法，可以绝对保证该任务不会再次运行。本方法可以重复调用，第二次及以后的调用没有效果。

## 返回值

返回 `boolean`：

- 当任务已调度为一次性执行且尚未运行，或者任务已调度为重复执行时，返回 `true`；
- 当任务是一次性任务且已经运行完、任务从未被调度、或者任务已经被取消过时，返回 `false`。

宽松地说，如果这次调用能阻止一次或多次计划中的执行发生，就返回 `true`。

## 示例

<!-- doctest java/util/TimerTask/TimerTaskBasics.java#cancel -->
```java
Timer cancelTimer = new Timer("cancel-demo", true);
NamedTask pending = new NamedTask("pending");
cancelTimer.schedule(pending, 60000);
System.out.println("调度后首次取消 -> " + pending.cancel());
// => 调度后首次取消 -> true
System.out.println("再次取消 -> " + pending.cancel());
// => 再次取消 -> false

final CountDownLatch onceDone = new CountDownLatch(1);
Timer onceTimer = new Timer("once-demo", true);
TimerTask once = new TimerTask() {
    public void run() {
        System.out.println("一次性任务已经执行");
// => 一次性任务已经执行
        onceDone.countDown();
    }
};
onceTimer.schedule(once, 10);
onceDone.await(2, TimeUnit.SECONDS);
System.out.println("已执行的一次性任务再取消 -> " + once.cancel());
// => 已执行的一次性任务再取消 -> false

final CountDownLatch repeatDone = new CountDownLatch(2);
final boolean[] cancelInRun = {false};
Timer repeatTimer = new Timer("repeat-cancel-demo", true);
TimerTask repeating = new TimerTask() {
    int count = 0;

    public void run() {
        count++;
        if (count == 2) {
            cancelInRun[0] = cancel();
        }
        repeatDone.countDown();
    }
};
repeatTimer.scheduleAtFixedRate(repeating, 10, 30);
System.out.println("重复任务执行两次 -> " + repeatDone.await(2, TimeUnit.SECONDS));
// => 重复任务执行两次 -> true
System.out.println("在 run 内取消的返回值 -> " + cancelInRun[0]);
// => 在 run 内取消的返回值 -> true
System.out.println("run 内取消后再次取消 -> " + repeating.cancel());
// => run 内取消后再次取消 -> false
cancelTimer.cancel();
onceTimer.cancel();
repeatTimer.cancel();
```
<!-- /doctest -->

刚调度、还在等待的一次性任务首次取消返回 `true`，再次取消返回 `false`；已经执行完的一次性任务再取消返回 `false`；重复任务在 `run` 内部取消返回 `true`，之后再次调用同样返回 `false`。

## 版本兼容性

{{Compat java.util.TimerTask#cancel}}

## 参见

- {{Jref java.util.TimerTask#run}} —— 任务要执行的内容
- {{Jref java.util.TimerTask#scheduledExecutionTime}} —— 最近一次执行的计划时间
- [`TimerTask`](../index.md) —— 这个类型的全部成员
- [`Timer.cancel`](../../Timer/index.md) —— 取消整个定时器
