---
title: schedule()
compat: java.util.Timer#schedule
---

# schedule()

```java
public void schedule(java.util.TimerTask task, java.util.Date time)
public void schedule(java.util.TimerTask task, java.util.Date firstTime, long period)
public void schedule(java.util.TimerTask task, long delay)
public void schedule(java.util.TimerTask task, long delay, long period)
```

## 描述

`schedule` 安排一个 `TimerTask`：可以延迟一段时间后执行一次、在指定时刻执行一次，也可以按**固定延迟**（fixed-delay）重复执行。

- **一次执行**：`schedule(task, delay)` 在延迟 `delay` 毫秒后执行；`schedule(task, time)` 在指定的 `Date` 时刻执行，如果该时刻已经过去，则安排为立即执行。
- **固定延迟重复执行**：`schedule(task, delay, period)` 在延迟 `delay` 毫秒后第一次执行，之后每隔约 `period` 毫秒重复；`schedule(task, firstTime, period)` 从指定时刻开始重复，若首次时刻已过去则立即执行。

固定延迟执行中，每次执行都相对**上一次实际执行时间**排期。如果某次执行因任何原因（如垃圾回收或其他后台活动）被推迟，后续执行也会顺延；长期来看，执行频率通常会略低于指定周期的倒数（假设 `Object.wait(long)` 依赖的系统时钟准确）。

固定延迟适合对「平滑度」有要求的周期性活动，也就是短期内频率准确比长期总量更重要的场景：大多数动画任务（例如按固定间隔闪烁光标），以及响应人工输入而反复执行的任务（例如按住键时自动重复字符）。

## 参数

<dl class="api-list">
<dt><code>task</code></dt>
<dd>要安排的任务。</dd>
<dt><code>time</code></dt>
<dd>任务执行的时刻。</dd>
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
| `time` / `firstTime` 的时刻为负 | `IllegalArgumentException` |
| `task` 已被安排过或已被取消，或定时器已取消、定时器线程已终止 | `IllegalStateException` |
| `task` 为 `null`，或 `time` / `firstTime` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Timer/TimerBasics.java#schedule-basic -->
```java
Timer timer = new Timer("schedule-demo", true);
final CountDownLatch delayLatch = new CountDownLatch(1);
final AtomicInteger delayCount = new AtomicInteger();
TimerTask delayed = new TimerTask() {
    public void run() {
        delayCount.incrementAndGet();
        delayLatch.countDown();
    }
};
timer.schedule(delayed, 20);
System.out.println("延迟执行一次 -> " + delayLatch.await(2, TimeUnit.SECONDS) + "，次数 " + delayCount.get());
// => 延迟执行一次 -> true，次数 1

final CountDownLatch dateLatch = new CountDownLatch(1);
TimerTask atDate = new TimerTask() {
    public void run() {
        dateLatch.countDown();
    }
};
timer.schedule(atDate, new Date(System.currentTimeMillis() + 20));
System.out.println("指定日期时刻执行一次 -> " + dateLatch.await(2, TimeUnit.SECONDS));
// => 指定日期时刻执行一次 -> true

final CountDownLatch pastLatch = new CountDownLatch(1);
TimerTask pastDate = new TimerTask() {
    public void run() {
        pastLatch.countDown();
    }
};
timer.schedule(pastDate, new Date(System.currentTimeMillis() - 1000));
System.out.println("过去的日期安排为立即执行 -> " + pastLatch.await(2, TimeUnit.SECONDS));
// => 过去的日期安排为立即执行 -> true

final CountDownLatch repeatLatch = new CountDownLatch(3);
final AtomicInteger repeatCount = new AtomicInteger();
TimerTask repeating = new TimerTask() {
    public void run() {
        if (repeatCount.incrementAndGet() == 3) {
            cancel();
        }
        repeatLatch.countDown();
    }
};
timer.schedule(repeating, 0, 20);
System.out.println("固定延迟重复执行 3 次 -> " + repeatLatch.await(2, TimeUnit.SECONDS)
        + "，总次数 " + repeatCount.get());
// => 固定延迟重复执行 3 次 -> true，总次数 3

final TimerTask neverRun = new TimerTask() {
    public void run() {
    }
};
try {
    timer.schedule(neverRun, -1);
} catch (IllegalArgumentException ex) {
    System.out.println("负延迟 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 负延迟 -> IllegalArgumentException：Negative delay.
}
try {
    timer.schedule(neverRun, 0, 0);
} catch (IllegalArgumentException ex) {
    System.out.println("非正周期 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 非正周期 -> IllegalArgumentException：Non-positive period.
}
try {
    timer.schedule(neverRun, new Date(-1));
} catch (IllegalArgumentException ex) {
    System.out.println("负的时刻 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 负的时刻 -> IllegalArgumentException：Illegal execution time.
}
try {
    timer.schedule(null, 10);
} catch (NullPointerException ex) {
    System.out.println("task 为 null -> " + ex.getClass().getSimpleName());
// => task 为 null -> NullPointerException
}
try {
    timer.schedule(null, new Date());
} catch (NullPointerException ex) {
    System.out.println("task 和 Date 版本 task 为 null -> " + ex.getClass().getSimpleName());
// => task 和 Date 版本 task 为 null -> NullPointerException
}
TimerTask duplicate = new TimerTask() {
    public void run() {
    }
};
timer.schedule(duplicate, 60000);
try {
    timer.schedule(duplicate, 60000);
} catch (IllegalStateException ex) {
    System.out.println("任务重复调度 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 任务重复调度 -> IllegalStateException：Task already scheduled or cancelled
}
duplicate.cancel();
timer.cancel();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Timer#schedule-TimerTask-Date, java.util.Timer#schedule-TimerTask-Date-long, java.util.Timer#schedule-TimerTask-long, java.util.Timer#schedule-TimerTask-long-long}}

## 参见

- {{Jref java.util.Timer#scheduleAtFixedRate}} —— 固定速率重复执行
- {{Jref java.util.Timer#cancel}} —— 取消任务或终止定时器
- {{Jref java.util.Timer#purge}} —— 清理已取消的任务
- [`Timer`](../index.md) —— 这个类型的全部成员
