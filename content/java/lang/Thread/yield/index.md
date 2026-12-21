---
title: yield()
compat: java.lang.Thread#yield
---

# yield()

```java
public static void yield()
```

## 描述

`Thread` 的静态方法 **`yield()`** 是对线程调度器的一个提示：当前线程愿意让出当前使用的处理器。调度器可以完全忽略这个提示，调用后当前线程也可能立刻继续运行。

`yield` 是一种启发式的尝试：当线程之间过度争抢 CPU 时，用它来改善彼此的推进速度。它是否真的有效，需要结合剖析和基准测试来验证。

这个方法**很少需要用到**，适合的场景主要有两类：调试或测试时帮助复现由竞态条件引起的缺陷；设计并发控制结构时（例如 `java.util.concurrent.locks` 包里的那些工具）使用。

`yield` 只是提示，**不会释放任何锁或监视器**：如果线程正持有 `synchronized` 锁或其他同步资源，调用 `yield` 之后它仍然持有。它也不会阻塞或让线程进入等待状态，调用返回后线程状态仍然是 `RUNNABLE`。

## 返回值

没有返回值。

## 示例

**基本调用**

<!-- doctest java/lang/Thread/ThreadJob023Yield.java#yield-basic -->
```java
System.out.println("调用 yield 前: " + Thread.currentThread().getName());
// => 调用 yield 前: main
Thread.yield();
System.out.println("调用 yield 后: " + Thread.currentThread().getName());
// => 调用 yield 后: main
```
<!-- /doctest -->

`yield` 不会改变当前线程的身份，返回后线程继续执行下一条语句。

**调用后的线程状态**

<!-- doctest java/lang/Thread/ThreadJob023Yield.java#yield-state -->
```java
Thread.yield();
System.out.println("yield 之后当前线程状态: " + Thread.currentThread().getState());
// => yield 之后当前线程状态: RUNNABLE
```
<!-- /doctest -->

`yield` 不是 `sleep` 或 `wait`：线程没有进入 `TIMED_WAITING` 或 `BLOCKED`，仍然是 `RUNNABLE`。

**不会释放监视器锁**

<!-- doctest java/lang/Thread/ThreadJob023Yield.java#yield-monitor -->
```java
Object lock = new Object();
synchronized (lock) {
    Thread.yield();
    System.out.println("yield 期间仍持有锁: " + Thread.holdsLock(lock));
// => yield 期间仍持有锁: true
}
```
<!-- /doctest -->

`synchronized` 块里调用 `yield` 后，当前线程依然持有那把锁。

**循环中让出处理器**

<!-- doctest java/lang/Thread/ThreadJob023Yield.java#yield-loop -->
```java
int done = 0;
for (int i = 0; i < 3; i++) {
    Thread.yield();
    done++;
}
System.out.println("循环中 yield 3 次后 done = " + done);
// => 循环中 yield 3 次后 done = 3
```
<!-- /doctest -->

每轮循环都调用一次 `yield` 并不会跳过循环体的其他语句，`done` 照样递增；这只是给其他可运行线程一个抢占的机会。

**子线程里调用**

<!-- doctest java/lang/Thread/ThreadJob023Yield.java#yield-child-thread -->
```java
Thread worker = new Thread(() -> {
    Thread.yield();
    System.out.println("子线程运行: " + Thread.currentThread().getName());
// => 子线程运行: yield-worker
}, "yield-worker");
worker.start();
worker.join();
System.out.println("join 后子线程状态: " + worker.getState() + "，isAlive: " + worker.isAlive());
// => join 后子线程状态: TERMINATED，isAlive: false
```
<!-- /doctest -->

在线程体里调用的 `yield` 作用于那个线程本身；`join` 等到它终止后再看，状态是 `TERMINATED`。

## 版本兼容性

{{Compat java.lang.Thread#yield}}

## 参见

- {{Jref java.lang.Thread#currentThread}}：获取当前正在执行的线程
- {{Jref java.lang.Thread#sleep-long}}：让当前线程暂停指定时间，与 `yield` 不同，这是强制休眠
- {{Jref java.lang.Thread#join}}：等待线程终止
- {{Jref java.lang.Thread#getState}}：查询线程状态，`yield` 前后都是 `RUNNABLE`
- {{Jref java.lang.Thread#holdsLock}}：判断当前线程是否持有某个对象的监视器
- [`Thread`](../index.md)：这个类型的全部成员
