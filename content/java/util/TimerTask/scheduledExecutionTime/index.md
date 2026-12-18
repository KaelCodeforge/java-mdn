---
title: scheduledExecutionTime()
compat: java.util.TimerTask#scheduledExecutionTime
---

# scheduledExecutionTime()

```java
public long scheduledExecutionTime()
```

## 描述

返回这个任务最近一次**实际执行**所对应的**计划**执行时间。如果调用时任务正在执行，返回值就是当前这次正在进行的执行的计划执行时间。

它通常在任务的 `run` 方法内部调用，用来判断当前这次执行是否还算「及时」，从而决定要不要跳过这次任务：

```java
public void run() {
    if (System.currentTimeMillis() - scheduledExecutionTime() >= MAX_TARDINESS)
        return;  // 太晚了，跳过本次执行
    // 执行任务
}
```

对于**固定延迟执行**（fixed-delay）的重复任务，一般不用这个方法：这类任务的计划执行时间允许随时间漂移，意义不大。

## 返回值

以 `Date.getTime()` 的格式返回最近一次执行的计划时间（自纪元以来的毫秒数）。如果任务还没有开始第一次执行，返回值是未定义的。

## 示例

<!-- doctest java/util/TimerTask/TimerTaskBasics.java#scheduled-execution-time -->
```java
final long[] scheduled = new long[1];
final long[] actual = new long[1];
final CountDownLatch timeLatch = new CountDownLatch(1);
Timer timeTimer = new Timer("time-demo", true);
timeTimer.schedule(new TimerTask() {
    public void run() {
        scheduled[0] = scheduledExecutionTime();
        actual[0] = System.currentTimeMillis();
        timeLatch.countDown();
    }
}, 10);
System.out.println("任务已执行 -> " + timeLatch.await(2, TimeUnit.SECONDS));
// => 任务已执行 -> true
System.out.println("调度时间已设置 -> " + (scheduled[0] > 0));
// => 调度时间已设置 -> true
System.out.println("调度时间不晚于实际执行时间 -> " + (scheduled[0] <= actual[0]));
// => 调度时间不晚于实际执行时间 -> true
System.out.println("延迟在五秒以内 -> " + (actual[0] - scheduled[0] < 5000));
// => 延迟在五秒以内 -> true
timeTimer.cancel();

final long[] times = new long[2];
final CountDownLatch repeatLatch = new CountDownLatch(2);
Timer fixedRateTimer = new Timer("fixed-rate-demo", true);
fixedRateTimer.scheduleAtFixedRate(new TimerTask() {
    int count = 0;

    public void run() {
        times[count++] = scheduledExecutionTime();
        repeatLatch.countDown();
    }
}, 10, 50);
System.out.println("固定速率任务执行两次 -> " + repeatLatch.await(2, TimeUnit.SECONDS));
// => 固定速率任务执行两次 -> true
System.out.println("相邻两次调度时间相差一个周期 -> " + (times[1] - times[0] == 50));
// => 相邻两次调度时间相差一个周期 -> true
fixedRateTimer.cancel();
```
<!-- /doctest -->

一次性任务在 `run` 里记录 `scheduledExecutionTime()` 与当前时间：计划时间大于 0，且不晚于实际执行时间。随后用固定速率调度一个每 50 毫秒重复的任务，两次执行记录到的计划时间恰好相差一个周期（50 毫秒）。

## 版本兼容性

{{Compat java.util.TimerTask#scheduledExecutionTime}}

## 参见

- {{Jref java.util.TimerTask#run}} —— 通常在这里调用本方法
- {{Jref java.util.TimerTask#cancel}} —— 取消任务
- [`TimerTask`](../index.md) —— 这个类型的全部成员
- [`Date.getTime`](../../Date/index.md) —— 返回值的时间格式
