---
title: isAlive()
compat: java.lang.Thread#isAlive
---

# isAlive()

```java
public final boolean isAlive()
```

## 描述

测试该线程是否存活。线程已经启动（调用了 `start`）且尚未死亡时即为存活。

## 返回值

线程已经启动且尚未结束（尚未死亡）时返回 `true`；否则返回 `false`。因此：

| 线程状态 | 返回值 |
|---|---|
| 刚创建、尚未调用 `start` | `false` |
| 已调用 `start` 且 `run` 尚未返回 | `true` |
| 已执行结束（`run` 返回或异常终止） | `false` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#isAlive-lifecycle -->
```java
final CountDownLatch aliveStarted = new CountDownLatch(1);
final CountDownLatch aliveRelease = new CountDownLatch(1);
Thread aliveDemo = new Thread(() -> {
    aliveStarted.countDown();
    try {
        aliveRelease.await();
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
    }
}, "alive-demo");
System.out.println("start 前 -> " + aliveDemo.isAlive());
// => start 前 -> false
aliveDemo.start();
aliveStarted.await();
System.out.println("运行中 -> " + aliveDemo.isAlive());
// => 运行中 -> true
aliveRelease.countDown();
aliveDemo.join();
System.out.println("结束后 -> " + aliveDemo.isAlive());
// => 结束后 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#isAlive}}

## 参见

- {{Jref java.lang.Thread#start}}：只有启动过的线程才可能存活
- {{Jref java.lang.Thread#join}}：等待线程结束，返回后 `isAlive()` 为 `false`
- {{Jref java.lang.Thread#getState}}：查看更细的运行状态
- [`Thread`](../index.md)：这个类型的全部成员
