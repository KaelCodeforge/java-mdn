---
title: scheduleAtFixedRate()
compat: java.util.Timer#scheduleAtFixedRate
generated: true
---

# scheduleAtFixedRate()

`Timer` 的 `scheduleAtFixedRate` 是实例方法，接收 3 个参数，共 2 个重载。

```java
public void scheduleAtFixedRate(java.util.TimerTask task, java.util.Date firstTime, long period)
public void scheduleAtFixedRate(java.util.TimerTask task, long delay, long period)
```

> 规范原文：Schedules the specified task for repeated fixed-rate execution, beginning at the specified time. Subsequent executions take place at approximately regular intervals, separated by the specified period. In fixed-rate execution, each execution is scheduled relative to the scheduled execution time of the initial execution. If an execution is delayed for any reason (such as garbage collection or other…

> 其余重载：Schedules the specified task for repeated fixed-rate execution, beginning after the specified delay. Subsequent executions take place at approximately regular intervals, separated by the specified period. In fixed-rate execution, each execution is scheduled relative to the scheduled execution time o…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>task</code></dt>
<dd>task to be scheduled</dd>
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
| if firstTime.getTime() &lt; 0 or period &lt;= 0 | `IllegalArgumentException` |
| if task was already scheduled or cancelled, timer was cancelled, or ti… | `IllegalStateException` |
| if task or firstTime is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Timer#scheduleAtFixedRate-TimerTask-Date-long, java.util.Timer#scheduleAtFixedRate-TimerTask-long-long}}

## 参见

- {{Jref java.util.Timer#cancel}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Timer#purge}} —— 同类的方法，放在一起看更清楚
- [`Timer`](../index.md) —— 这个类型的全部成员