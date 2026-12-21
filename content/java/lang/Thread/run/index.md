---
title: run()
compat: java.lang.Thread#run
---

# run()

```java
public void run()
```

## 描述

线程实际执行的任务体。如果该线程是使用单独的 `Runnable` 对象构造的，本方法会调用那个 `Runnable` 对象的 `run` 方法；否则什么也不做，直接返回。`Thread` 的子类应当重写本方法来定义线程任务。

直接调用 `t.run()` 只是在**当前线程**里同步执行任务代码，并不会启动新线程，也不会改变 `t` 的存活状态；要并发执行必须调用 `start()`，由 Java Virtual Machine 在新线程中调用 `run()`。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#run-runnable -->
```java
final String[] runner = new String[1];
Thread runnableDemo = new Thread(() -> runner[0] = "Runnable.run 在线程 " + Thread.currentThread().getName() + " 上执行", "worker");
runnableDemo.run();
System.out.println("直接调用 run() -> " + runner[0]);
// => 直接调用 run() -> Runnable.run 在线程 main 上执行
System.out.println("run() 返回后线程未启动 isAlive -> " + runnableDemo.isAlive());
// => run() 返回后线程未启动 isAlive -> false
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#run-override -->
```java
final String[] overridden = new String[1];
class NamedThread extends Thread {
    NamedThread() {
        super("named-runner");
    }

    @Override
    public void run() {
        overridden[0] = "子类 run 在线程 " + Thread.currentThread().getName() + " 中执行";
    }
}
NamedThread namedThread = new NamedThread();
namedThread.run();
System.out.println("直接调用子类 run() -> " + overridden[0]);
// => 直接调用子类 run() -> 子类 run 在线程 main 中执行
Thread plain = new Thread();
plain.run();
System.out.println("无 Runnable 的 Thread.run() 无操作，isAlive -> " + plain.isAlive());
// => 无 Runnable 的 Thread.run() 无操作，isAlive -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#run}}

## 参见

- {{Jref java.lang.Thread#start}}：让新线程调用 `run()`
- {{Jref java.lang.Thread#isAlive}}：判断线程是否仍在运行
- [`Thread`](../index.md)：这个类型的全部成员
