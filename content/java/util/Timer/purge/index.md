---
title: purge()
compat: java.util.Timer#purge
generated: true
---

# purge()

`Timer` 的 `purge` 是实例方法，不接收参数，返回 `int`。

```java
public int purge()
```

> 规范原文：Removes all cancelled tasks from this timer's task queue. Calling this method has no effect on the behavior of the timer, but eliminates the references to the cancelled tasks from the queue. If there are no external references to these tasks, they become eligible for garbage collection. Most programs will have no need to call this method. It is designed for use by the rare application that cancels…

## 返回值

the number of tasks removed from the queue

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Timer#purge}}

## 参见

- {{Jref java.util.Timer#cancel}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Timer#schedule-TimerTask-Date}} —— 同类的方法，放在一起看更清楚
- [`Timer`](../index.md) —— 这个类型的全部成员