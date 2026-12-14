---
title: cancel()
compat: java.util.TimerTask#cancel
generated: true
---

# cancel()

`TimerTask` 的 `cancel` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean cancel()
```

> 规范原文：Cancels this timer task. If the task has been scheduled for one-time execution and has not yet run, or has not yet been scheduled, it will never run. If the task has been scheduled for repeated execution, it will never run again. (If the task is running when this call occurs, the task will run to completion, but will never run again.) Note that calling this method from within the run method of a r…

## 返回值

true if this task is scheduled for one-time execution and has not yet run, or this task is scheduled for repeated execution. Returns false if the task was scheduled for one-time execution and has already run, or if the task was never scheduled, or if the task was already cancelled. (Loosely speaking…

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimerTask#cancel}}

## 参见

- {{Jref java.util.TimerTask#run}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimerTask#scheduledExecutionTime}} —— 同类的方法，放在一起看更清楚
- [`TimerTask`](../index.md) —— 这个类型的全部成员