---
title: join()
compat: java.lang.Thread#join
---

# join()

等待该线程终止。无参的 `join()` 等价于 `join(0)`，表示一直等待到该线程结束；带超时的重载最多等待指定的毫秒数（加上额外的纳秒数），超时为 0 时同样表示无限等待。

```java
public final void join()
public final void join(long milliseconds)
public final void join(long milliseconds, int nanoseconds)
```

## 参数

<dl class="api-list">
<dt><code>milliseconds</code></dt>
<dd>等待的毫秒数；为 0 时表示一直等待到线程结束。</dd>
<dt><code>nanoseconds</code></dt>
<dd>额外的纳秒数，取值 0 到 999999。</dd>
</dl>

无参重载不接收参数。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程在等待期间被其他线程中断 | `InterruptedException`（抛出时当前线程的中断状态被清除） |
| `milliseconds` 为负数 | `IllegalArgumentException` |
| `nanoseconds` 不在 0 到 999999 范围内 | `IllegalArgumentException` |

## 说明

实现上，本方法以 `this.isAlive()` 为条件循环调用 `this.wait(...)`；线程终止时会调用 `this.notifyAll()`。因此规范建议应用程序不要在线程实例上使用 `wait`、`notify` 或 `notifyAll`，以免与本机制互相干扰。

`join(timeout)` 返回时并不保证目标线程已经结束：如果超时先到，线程可能仍然存活，需要再检查 `isAlive()` 或再次 `join()`。

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#join-basic -->
```java
final CountDownLatch joinStarted = new CountDownLatch(1);
Thread joinDemo = new Thread(() -> {
    joinStarted.countDown();
    try {
        Thread.sleep(50);
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
    }
}, "join-demo");
joinDemo.start();
joinStarted.await();
joinDemo.join();
System.out.println("join() 返回后 isAlive -> " + joinDemo.isAlive());
// => join() 返回后 isAlive -> false
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#join-timeout -->
```java
Thread timeoutDemo = new Thread(() -> {
    try {
        Thread.sleep(300);
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
    }
}, "join-timeout-demo");
timeoutDemo.start();
timeoutDemo.join(10);
System.out.println("join(10) 返回时仍存活 -> " + timeoutDemo.isAlive());
// => join(10) 返回时仍存活 -> true
timeoutDemo.join();
System.out.println("再次 join() 后存活 -> " + timeoutDemo.isAlive());
// => 再次 join() 后存活 -> false
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#join-invalid -->
```java
Thread neverStarted = new Thread(() -> {});
try {
    neverStarted.join(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("join(-1) -> " + ex.getClass().getName());
// => join(-1) -> java.lang.IllegalArgumentException
}
try {
    neverStarted.join(10, 1_000_000);
} catch (IllegalArgumentException ex) {
    System.out.println("join(10, 1000000) -> " + ex.getClass().getName());
// => join(10, 1000000) -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#join-interrupted -->
```java
final Thread mainThread = Thread.currentThread();
Thread interrupter = new Thread(() -> {
    try {
        Thread.sleep(50);
    } catch (InterruptedException ignored) {
    }
    mainThread.interrupt();
}, "interrupter");
Thread longSleeper = new Thread(() -> {
    try {
        Thread.sleep(2000);
    } catch (InterruptedException ignored) {
    }
}, "long-sleeper");
longSleeper.start();
interrupter.start();
String joinOutcome;
try {
    longSleeper.join();
    joinOutcome = "join 未被中断";
} catch (InterruptedException ex) {
    joinOutcome = "join 被中断 -> " + ex.getClass().getSimpleName() + "，中断状态=" + Thread.currentThread().isInterrupted();
}
System.out.println(joinOutcome);
// => join 被中断 -> InterruptedException，中断状态=false
longSleeper.interrupt();
longSleeper.join();
interrupter.join();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#join, java.lang.Thread#join-long, java.lang.Thread#join-long-int}}

## 参见

- {{Jref java.lang.Thread#isAlive}}：判断目标线程是否已经结束
- {{Jref java.lang.Thread#interrupt}}：中断正在等待的线程
- {{Jref java.lang.Thread#sleep}}：让当前线程等待指定时间
- [`Thread`](../index.md)：这个类型的全部成员
