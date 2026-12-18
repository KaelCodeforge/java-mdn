---
title: interrupt()
compat: java.lang.Thread#interrupt
---

# interrupt()

```java
public void interrupt()
```

## 描述

中断该线程。中断是一种协作式的停止信号：它不会强行杀死线程，而是设置线程的中断状态，并在某些阻塞点上让阻塞调用抛出 `InterruptedException`。

### 中断的效果

除了当前线程中断自身（总是允许）之外，调用本方法会先执行该线程的 `checkAccess`，可能抛出 `SecurityException`。随后按线程当时的状态产生不同效果：

| 线程当时的状态 | 效果 |
|---|---|
| 阻塞在 `Object.wait`、`join` 或 `sleep` | 中断状态被清除，阻塞调用收到 `InterruptedException` |
| 阻塞在 `InterruptibleChannel` 的 I/O 操作 | 通道关闭，中断状态被置位，收到 `ClosedByInterruptException` |
| 阻塞在 `Selector` 的选择操作 | 中断状态被置位，选择操作立即返回，如同调用了 `wakeup` |
| 其他情况 | 线程的中断状态被置位 |

对尚未存活或已经结束的线程调用 `interrupt` 不一定有任何效果。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程无权修改该线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#interrupt-sleep -->
```java
final String[] sleepResult = new String[1];
final CountDownLatch enteredSleep = new CountDownLatch(1);
Thread sleeper = new Thread(() -> {
    enteredSleep.countDown();
    try {
        Thread.sleep(5000);
        sleepResult[0] = "正常结束";
    } catch (InterruptedException ex) {
        sleepResult[0] = ex.getClass().getSimpleName() + "，中断状态=" + Thread.currentThread().isInterrupted();
    }
}, "sleeper");
sleeper.start();
enteredSleep.await();
sleeper.interrupt();
sleeper.join();
System.out.println("sleep 中被 interrupt -> " + sleepResult[0]);
// => sleep 中被 interrupt -> InterruptedException，中断状态=false
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#interrupt-flag -->
```java
Thread.currentThread().interrupt();
System.out.println("interrupt 自身后 isInterrupted -> " + Thread.currentThread().isInterrupted());
// => interrupt 自身后 isInterrupted -> true
System.out.println("再次读取仍为 -> " + Thread.currentThread().isInterrupted());
// => 再次读取仍为 -> true
Thread.interrupted();
System.out.println("清除后 isInterrupted -> " + Thread.currentThread().isInterrupted());
// => 清除后 isInterrupted -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#interrupt}}

## 参见

- {{Jref java.lang.Thread#interrupted}}：测试并清除当前线程的中断状态
- {{Jref java.lang.Thread#isInterrupted}}：测试而不清除中断状态
- {{Jref java.lang.Thread#sleep}}：被中断时抛 `InterruptedException` 的典型阻塞方法
- [`Thread`](../index.md)：这个类型的全部成员
