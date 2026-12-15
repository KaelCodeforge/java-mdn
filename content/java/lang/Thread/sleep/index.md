---
title: sleep()
compat: java.lang.Thread#sleep
generated: true
---

# sleep()

`Thread` 的 `sleep` 是静态方法，共 2 个重载。

```java
public static void sleep(long milliseconds)
public static void sleep(long milliseconds, int nanoseconds)
```

> 规范原文：Causes the currently executing thread to sleep (temporarily cease execution) for the specified number of milliseconds plus the specified number of nanoseconds, subject to the precision and accuracy of system timers and schedulers. The thread does not lose ownership of any monitors

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>milliseconds</code></dt>
<dd>the length of time to sleep in milliseconds</dd>
<dt><code>nanoseconds</code></dt>
<dd>0-999999 additional nanoseconds to sleep</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the value of millis is negative, or the value of nanos is not in th… | `IllegalArgumentException` |
| if any thread has interrupted the current thread. The interrupted stat… | `InterruptedException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#sleep-long, java.lang.Thread#sleep-long-int}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员