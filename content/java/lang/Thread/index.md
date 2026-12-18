---
title: Thread
compat: java.lang.Thread
---

# Thread

**`Thread`** 是程序中的一条执行流：一个 `Thread` 对象对应 Java 虚拟机中可以并发运行的一个线程。

## 描述

Java 虚拟机允许一个应用同时运行多个线程。每个线程都有优先级，优先级高的线程通常优先于优先级低的线程执行；每个线程还可以被标记为守护线程（daemon）。当代码在某个线程中创建一个新的 `Thread` 对象时，新线程的优先级初始等于创建它的那个线程的优先级，并且当且仅当创建它的线程是守护线程时，新线程也是守护线程。

虚拟机启动时通常只有一个非守护线程，它通常会调用某个指定类的 `main` 方法。虚拟机将持续执行线程，直到以下两种情况之一发生：

- 调用了 `Runtime.exit` 方法，并且安全管理器允许退出操作；
- 所有非守护线程都已经终止：它们或者从 `run` 方法调用中返回，或者抛出的异常传播到了 `run` 方法之外。

### 创建并启动线程

创建新的执行线程有两种方式。

**方式一：继承 `Thread` 并覆写 `run`。** 声明一个 `Thread` 的子类，覆写它的 `run` 方法，然后分配该子类的实例并调用 `start()`：

```java
class PrimeThread extends Thread {
    long minPrime;

    PrimeThread(long minPrime) {
        this.minPrime = minPrime;
    }

    public void run() {
        // 计算比 minPrime 更大的素数……
    }
}

PrimeThread p = new PrimeThread(143);
p.start();
```

**方式二：实现 `Runnable` 并传给 `Thread`。** 声明一个实现 `Runnable` 接口的类，实现它的 `run` 方法，创建实例后作为参数传给 `Thread` 构造器，再启动该线程：

```java
class PrimeRun implements Runnable {
    long minPrime;

    PrimeRun(long minPrime) {
        this.minPrime = minPrime;
    }

    public void run() {
        // 计算比 minPrime 更大的素数……
    }
}

PrimeRun p = new PrimeRun(143);
new Thread(p).start();
```

两种方式里，直接调用 `run()` 都只是普通的方法调用，不会产生新线程；只有调用 `start()` 才会让新线程开始执行。

<!-- doctest java/lang/Thread/ThreadClassJob021.java#thread-subclass -->
```java
class PrimeThread extends Thread {
    final long minPrime;
    volatile String record;

    PrimeThread(long minPrime) {
        super("prime-thread");
        this.minPrime = minPrime;
    }

    @Override
    public void run() {
        record = "PrimeThread[" + getName() + "] minPrime=" + minPrime + " 正在运行";
    }
}
PrimeThread p = new PrimeThread(143);
System.out.println("start 前 getState() -> " + p.getState());
// => start 前 getState() -> NEW
p.start();
p.join();
System.out.println("run 执行记录 -> " + p.record);
// => run 执行记录 -> PrimeThread[prime-thread] minPrime=143 正在运行
System.out.println("join 后 getState() -> " + p.getState());
// => join 后 getState() -> TERMINATED
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadClassJob021.java#thread-runnable -->
```java
java.util.concurrent.atomic.AtomicReference<String> ranIn = new java.util.concurrent.atomic.AtomicReference<>();
Runnable task = () -> ranIn.set("Runnable 在 " + Thread.currentThread().getName() + " 中运行");
Thread t = new Thread(task, "runnable-worker");
t.start();
t.join();
System.out.println("任务运行结果 -> " + ranIn.get());
// => 任务运行结果 -> Runnable 在 runnable-worker 中运行
System.out.println("任务结束后 isAlive() -> " + t.isAlive());
// => 任务结束后 isAlive() -> false
```
<!-- /doctest -->

### 名称、优先级与守护属性

每个线程都有一个用于标识的名称，多个线程可以拥有相同的名称。如果创建线程时没有指定名称，会自动为它生成一个（形如 `"Thread-" + n`）。新线程的优先级与是否为守护线程都继承自创建它的线程：

<!-- doctest java/lang/Thread/ThreadClassJob021.java#thread-inherit -->
```java
Thread creator = Thread.currentThread();
Thread child = new Thread(() -> {}, "inherit-child");
System.out.println("继承创建者的优先级 -> " + (child.getPriority() == creator.getPriority()));
// => 继承创建者的优先级 -> true
System.out.println("守护属性与创建者一致 -> " + (child.isDaemon() == creator.isDaemon()));
// => 守护属性与创建者一致 -> true
```
<!-- /doctest -->

### 空参数约定

除非另有说明，向 `Thread` 的构造器或方法传入 `null` 参数都会抛出 `NullPointerException`。

{{Members java.lang.Thread}}

## 版本兼容性

下表逐行列出 `Thread` 全部成员的兼容情况：

{{Compat java.lang.Thread}}

{{MemberCompat java.lang.Thread}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Runnable`](../Runnable/index.md) —— 线程执行任务的接口
- [`ThreadGroup`](../ThreadGroup/index.md) —— 线程所属的线程组
- [`Object`](../Object/index.md) —— 线程之间可以用 `wait` / `notify` / `notifyAll` 做协作
