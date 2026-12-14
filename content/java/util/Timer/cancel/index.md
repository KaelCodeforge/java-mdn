---
title: cancel()
compat: java.util.Timer#cancel
generated: true
---

# cancel()

`Timer` 的 `cancel` 是实例方法，不接收参数。

```java
public void cancel()
```

> 规范原文：Terminates this timer, discarding any currently scheduled tasks. Does not interfere with a currently executing task (if it exists). Once a timer has been terminated, its execution thread terminates gracefully, and no more tasks may be scheduled on it. Note that calling this method from within the run method of a timer task that was invoked by this timer absolutely guarantees that the ongoing task…

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Timer#cancel}}

## 参见

- {{Jref java.util.Timer#purge}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Timer#schedule-TimerTask-Date}} —— 同类的方法，放在一起看更清楚
- [`Timer`](../index.md) —— 这个类型的全部成员