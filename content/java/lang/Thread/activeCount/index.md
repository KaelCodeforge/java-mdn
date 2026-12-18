---
title: activeCount()
compat: java.lang.Thread#activeCount
---

# activeCount()

```java
public static int activeCount()
```

## 描述

`Thread` 的静态方法 **`activeCount()`** 返回对「当前线程所在线程组及其所有子组中活动线程数量」的**估计值**。它会递归遍历当前线程所属线程组的全部子组。

## 返回值

返回 `int`，是当前线程所在线程组以及以它为祖先的所有线程组中活动线程数量的估计值。之所以只是估计，是因为方法遍历内部数据结构的过程中线程数量可能已经动态变化，而且返回值还可能受到某些系统线程的影响。这个方法主要用于调试和监控。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Runtime.java#activeCount-basic -->
```java
int before = Thread.activeCount();
java.util.concurrent.CountDownLatch ready = new java.util.concurrent.CountDownLatch(1);
java.util.concurrent.CountDownLatch release = new java.util.concurrent.CountDownLatch(1);
Thread worker = new Thread(() -> {
    ready.countDown();
    try {
        release.await();
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
    }
}, "activeCount-worker");
worker.start();
ready.await();
int during = Thread.activeCount();
release.countDown();
worker.join();
int after = Thread.activeCount();
System.out.println("估算值至少为 1 -> " + (during >= 1));
// => 估算值至少为 1 -> true
System.out.println("有存活子线程时计数大于启动前 -> " + (during > before));
// => 有存活子线程时计数大于启动前 -> true
System.out.println("子线程结束后计数回落 -> " + (after <= during));
// => 子线程结束后计数回落 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#activeCount}}

## 参见

- {{Jref java.lang.Thread#enumerate}} —— 把所有活动线程复制到数组，可用来校验是否拿全
- {{Jref java.lang.ThreadGroup#activeCount}} —— 本方法实际委托给线程组的同名方法
- {{Jref java.lang.Thread#getThreadGroup}} —— 查看当前线程属于哪个线程组
- [`Thread`](../index.md) —— 这个类型的全部成员
