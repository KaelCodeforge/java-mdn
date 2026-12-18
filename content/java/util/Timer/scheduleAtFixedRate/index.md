---
title: scheduleAtFixedRate()
compat: java.util.Timer#scheduleAtFixedRate
---

# scheduleAtFixedRate()

```java
public void scheduleAtFixedRate(java.util.TimerTask task, java.util.Date firstTime, long period)
public void scheduleAtFixedRate(java.util.TimerTask task, long delay, long period)
```

## 描述

`scheduleAtFixedRate` 安排一个 `TimerTask` 按**固定速率**（fixed-rate）重复执行：从指定时刻或延迟之后开始，之后每隔约 `period` 毫秒执行一次。

固定速率执行中，每次执行都相对**初始执行的预定执行时间**排期。如果某次执行因任何原因（如垃圾回收或其他后台活动）被推迟，会有两次或更多次执行紧接着快速发生，以「追赶」进度；长期来看，执行频率恰好等于指定周期的倒数（假设 `Object.wait(long)` 依赖的系统时钟准确）。如果预定的首次执行时间已经过去，错过的那几次执行会被安排为立即补执行。

固定速率适合对**绝对时间**敏感的周期性活动，例如每小时整点敲钟、每天在固定时刻运行维护任务；也适合总执行次数的时间长度很重要的场景，例如每秒滴答一次、持续十秒的倒计时器；还适合安排多个必须彼此保持同步的重复定时任务。

## 参数

<dl class="api-list">
<dt><code>task</code></dt>
<dd>要安排的任务。</dd>
<dt><code>firstTime</code></dt>
<dd>任务第一次执行的时刻。</dd>
<dt><code>period</code></dt>
<dd>相邻两次任务执行之间的时间间隔，单位为毫秒，必须大于 0。</dd>
<dt><code>delay</code></dt>
<dd>任务执行前的延迟毫秒数，不能为负。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `delay < 0`，或 `delay + System.currentTimeMillis() < 0`，或 `period <= 0` | `IllegalArgumentException` |
| `firstTime` 的时刻为负，或 `period <= 0` | `IllegalArgumentException` |
| `task` 已被安排过或已被取消，或定时器已取消、定时器线程已终止 | `IllegalStateException` |
| `task` 为 `null`，或 `firstTime` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Timer/TimerBasics.java#scheduleAtFixedRate-basic -->
```java
Timer rateTimer = new Timer("rate-demo", true);
final CountDownLatch rateLatch = new CountDownLatch(3);
final AtomicInteger rateCount = new AtomicInteger();
TimerTask rateTask = new TimerTask() {
    public void run() {
        if (rateCount.incrementAndGet() == 3) {
            cancel();
        }
        rateLatch.countDown();
    }
};
rateTimer.scheduleAtFixedRate(rateTask, 0, 20);
System.out.println("固定速率重复执行 3 次 -> " + rateLatch.await(2, TimeUnit.SECONDS)
        + "，总次数 " + rateCount.get());
// => 固定速率重复执行 3 次 -> true，总次数 3

final CountDownLatch rateDateLatch = new CountDownLatch(2);
final AtomicInteger rateDateCount = new AtomicInteger();
TimerTask rateAtDate = new TimerTask() {
    public void run() {
        if (rateDateCount.incrementAndGet() == 2) {
            cancel();
        }
        rateDateLatch.countDown();
    }
};
rateTimer.scheduleAtFixedRate(rateAtDate, new Date(System.currentTimeMillis() + 20), 20);
System.out.println("指定首次时刻的固定速率执行 -> " + rateDateLatch.await(2, TimeUnit.SECONDS)
        + "，总次数 " + rateDateCount.get());
// => 指定首次时刻的固定速率执行 -> true，总次数 2

final TimerTask invalidRateTask = new TimerTask() {
    public void run() {
    }
};
try {
    rateTimer.scheduleAtFixedRate(invalidRateTask, -1, 10);
} catch (IllegalArgumentException ex) {
    System.out.println("负延迟 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 负延迟 -> IllegalArgumentException：Negative delay.
}
try {
    rateTimer.scheduleAtFixedRate(invalidRateTask, 0, 0);
} catch (IllegalArgumentException ex) {
    System.out.println("非正周期 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 非正周期 -> IllegalArgumentException：Non-positive period.
}
try {
    rateTimer.scheduleAtFixedRate(invalidRateTask, new Date(-1), 10);
} catch (IllegalArgumentException ex) {
    System.out.println("负的首次时刻 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 负的首次时刻 -> IllegalArgumentException：Illegal execution time.
}
try {
    rateTimer.scheduleAtFixedRate(null, 10, 10);
} catch (NullPointerException ex) {
    System.out.println("task 为 null -> " + ex.getClass().getSimpleName());
// => task 为 null -> NullPointerException
}
TimerTask duplicateRate = new TimerTask() {
    public void run() {
    }
};
rateTimer.scheduleAtFixedRate(duplicateRate, 60000, 10);
try {
    rateTimer.scheduleAtFixedRate(duplicateRate, 60000, 10);
} catch (IllegalStateException ex) {
    System.out.println("任务重复调度 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 任务重复调度 -> IllegalStateException：Task already scheduled or cancelled
}
duplicateRate.cancel();
rateTimer.cancel();
try {
    rateTimer.scheduleAtFixedRate(new TimerTask() {
        public void run() {
        }
    }, 0, 10);
} catch (IllegalStateException ex) {
    System.out.println("已终止的 Timer 再调度 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 已终止的 Timer 再调度 -> IllegalStateException：Timer already cancelled.
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Timer#scheduleAtFixedRate-TimerTask-Date-long, java.util.Timer#scheduleAtFixedRate-TimerTask-long-long}}

## 参见

- {{Jref java.util.Timer#schedule}} —— 一次性执行与固定延迟重复执行
- {{Jref java.util.Timer#cancel}} —— 取消任务或终止定时器
- {{Jref java.util.Timer#purge}} —— 清理已取消的任务
- [`Timer`](../index.md) —— 这个类型的全部成员
