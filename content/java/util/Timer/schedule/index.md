---
title: schedule()
compat: java.util.Timer#schedule
generated: true
---

# schedule()

`Timer` 的 `schedule` 是实例方法，接收 2 个参数，共 4 个重载。

```java
public void schedule(java.util.TimerTask task, java.util.Date time)
public void schedule(java.util.TimerTask task, java.util.Date firstTime, long period)
public void schedule(java.util.TimerTask task, long delay)
public void schedule(java.util.TimerTask task, long delay, long period)
```

> 规范原文：Schedules the specified task for execution at the specified time. If the time is in the past, the task is scheduled for immediate execution

> 其余重载：Schedules the specified task for repeated fixed-delay execution, beginning at the specified time. Subsequent executions take place at approximately regular intervals, separated by the specified period. In fixed-delay execution, each execution is scheduled relative to the actual execution time of the…

> 其余重载：Schedules the specified task for execution after the specified delay

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>task</code></dt>
<dd>task to be scheduled</dd>
<dt><code>time</code></dt>
<dd>time at which task is to be executed</dd>
<dt><code>firstTime</code></dt>
<dd>First time at which task is to be executed</dd>
<dt><code>period</code></dt>
<dd>time in milliseconds between successive task executions</dd>
<dt><code>delay</code></dt>
<dd>delay in milliseconds before task is to be executed</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if time.getTime() is negative | `IllegalArgumentException` |
| if task was already scheduled or cancelled, timer was cancelled, or ti… | `IllegalStateException` |
| if task or time is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Timer#schedule-TimerTask-Date, java.util.Timer#schedule-TimerTask-Date-long, java.util.Timer#schedule-TimerTask-long, java.util.Timer#schedule-TimerTask-long-long}}

## 参见

- {{Jref java.util.Timer#cancel}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Timer#purge}} —— 同类的方法，放在一起看更清楚
- [`Timer`](../index.md) —— 这个类型的全部成员