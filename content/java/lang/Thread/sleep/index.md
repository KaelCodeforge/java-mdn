---
title: sleep()
compat: java.lang.Thread#sleep
---

# sleep()

```java
public static void sleep(long milliseconds)
public static void sleep(long milliseconds, int nanoseconds)
```

## 描述

使当前正在执行的线程睡眠（暂时停止执行）指定的毫秒数；带纳秒的重载再额外睡眠指定的纳秒数。实际睡眠时长受系统定时器和调度器的精度与准确性影响。线程在睡眠期间**不会**释放已经持有的任何监视器锁。

## 参数

<dl class="api-list">
<dt><code>milliseconds</code></dt>
<dd>睡眠的毫秒数，不能为负数。</dd>
<dt><code>nanoseconds</code></dt>
<dd>额外的纳秒数，取值范围 0 到 999999。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `milliseconds` 为负数，或 `nanoseconds` 不在 0 到 999999 范围内 | `IllegalArgumentException` |
| 当前线程在睡眠期间被其他线程中断 | `InterruptedException`（抛出时当前线程的中断状态被清除） |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#sleep-basic -->
```java
Thread.sleep(0);
Thread.sleep(20);
Thread.sleep(1, 500000);
System.out.println("sleep 正常返回，未抛异常 -> true");
// => sleep 正常返回，未抛异常 -> true
System.out.println("sleep 后当前线程仍存活 -> " + Thread.currentThread().isAlive());
// => sleep 后当前线程仍存活 -> true
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#sleep-invalid -->
```java
try {
    Thread.sleep(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("sleep(-1) -> " + ex.getClass().getName());
// => sleep(-1) -> java.lang.IllegalArgumentException
}
try {
    Thread.sleep(1, -1);
} catch (IllegalArgumentException ex) {
    System.out.println("sleep(1, -1) -> " + ex.getClass().getName());
// => sleep(1, -1) -> java.lang.IllegalArgumentException
}
try {
    Thread.sleep(1, 1_000_000);
} catch (IllegalArgumentException ex) {
    System.out.println("sleep(1, 1000000) -> " + ex.getClass().getName());
// => sleep(1, 1000000) -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#sleep-interrupted -->
```java
final String[] interruptedSleep = new String[2];
Thread.currentThread().interrupt();
try {
    Thread.sleep(1000);
    interruptedSleep[0] = "未抛出";
} catch (InterruptedException ex) {
    interruptedSleep[0] = ex.getClass().getSimpleName();
    interruptedSleep[1] = "抛出后中断状态=" + Thread.currentThread().isInterrupted();
}
System.out.println("已中断线程调用 sleep -> " + interruptedSleep[0]);
// => 已中断线程调用 sleep -> InterruptedException
System.out.println(interruptedSleep[1]);
// => 抛出后中断状态=false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#sleep-long, java.lang.Thread#sleep-long-int}}

## 参见

- {{Jref java.lang.Thread#interrupt}}：中断正在睡眠的线程
- {{Jref java.lang.Thread#join}}：等待另一个线程结束
- [`Thread`](../index.md)：这个类型的全部成员
