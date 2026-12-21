---
title: cancel()
compat: java.util.Timer#cancel
---

# cancel()

```java
public void cancel()
```

## 描述

`cancel` 终止这个定时器，并丢弃所有当前已安排的任务；正在执行的任务不受影响。

定时器一旦终止，其执行线程会优雅终止，之后不能再向它安排任务（会抛 `IllegalStateException`）。如果从本定时器调用、正在执行的任务的 `run` 方法内部调用 `cancel`，可以绝对保证当前这次任务执行是该定时器执行的最后一次任务。

本方法可以重复调用，第二次及之后的调用没有效果。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Timer/TimerBasics.java#cancel-basic -->
```java
Timer cancelTimer = new Timer("cancel-demo", true);
final AtomicBoolean ran = new AtomicBoolean(false);
cancelTimer.schedule(new TimerTask() {
    public void run() {
        ran.set(true);
    }
}, 60000);
cancelTimer.cancel();
System.out.println("cancel 丢弃尚未执行的任务 -> " + !ran.get());
// => cancel 丢弃尚未执行的任务 -> true
cancelTimer.cancel();
System.out.println("重复 cancel 无副作用");
// => 重复 cancel 无副作用
try {
    cancelTimer.schedule(new TimerTask() {
        public void run() {
        }
    }, 10);
} catch (IllegalStateException ex) {
    System.out.println("已终止的 Timer 再调度 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => 已终止的 Timer 再调度 -> IllegalStateException：Timer already cancelled.
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Timer#cancel}}

## 参见

- {{Jref java.util.Timer#purge}} —— 从队列中移除已取消的任务
- {{Jref java.util.Timer#schedule-TimerTask-Date}} —— 安排任务
- [`Timer`](../index.md) —— 这个类型的全部成员
