---
title: scheduledExecutionTime()
compat: java.util.TimerTask#scheduledExecutionTime
generated: true
---

# scheduledExecutionTime()

`TimerTask` 的 `scheduledExecutionTime` 是实例方法，不接收参数，返回 `long`。

```java
public long scheduledExecutionTime()
```

> 规范原文：Returns the scheduled execution time of the most recent actual execution of this task. (If this method is invoked while task execution is in progress, the return value is the scheduled execution time of the ongoing task execution.) This method is typically invoked from within a task's run method, to determine whether the current execution of the task is sufficiently timely to warrant performing th…

## 返回值

the time at which the most recent execution of this task was scheduled to occur, in the format returned by Date.getTime(). The return value is undefined if the task has yet to commence its first execution

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimerTask#scheduledExecutionTime}}

## 参见

- {{Jref java.util.TimerTask#cancel}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimerTask#run}} —— 同类的方法，放在一起看更清楚
- [`TimerTask`](../index.md) —— 这个类型的全部成员