---
title: start()
compat: java.lang.Thread#start
---

# start()

```java
public void start()
```

## 描述

使该线程开始执行：Java Virtual Machine 会在新线程中调用该线程的 `run` 方法。结果是两个线程同时运行——当前线程从 `start` 调用返回，另一个线程执行 `run`。

同一个线程永远不允许启动多次；尤其是线程执行结束之后，不能再重新启动。需要再次执行同样的任务时，应创建一个新的 `Thread` 实例。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 该线程已经被启动过 | `IllegalThreadStateException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#start-basic -->
```java
final String[] startRan = new String[1];
Thread startDemo = new Thread(() -> startRan[0] = "run() 在线程 " + Thread.currentThread().getName() + " 中执行", "start-demo");
System.out.println("start 前 isAlive -> " + startDemo.isAlive());
// => start 前 isAlive -> false
startDemo.start();
startDemo.join();
System.out.println("start 后执行结果 -> " + startRan[0]);
// => start 后执行结果 -> run() 在线程 start-demo 中执行
System.out.println("join 后 isAlive -> " + startDemo.isAlive());
// => join 后 isAlive -> false
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#start-twice -->
```java
Thread twiceDemo = new Thread(() -> {}, "start-twice-demo");
twiceDemo.start();
twiceDemo.join();
try {
    twiceDemo.start();
} catch (IllegalThreadStateException ex) {
    System.out.println("重复 start -> " + ex.getClass().getName());
// => 重复 start -> java.lang.IllegalThreadStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#start}}

## 参见

- {{Jref java.lang.Thread#run}}：线程启动后执行的方法
- {{Jref java.lang.Thread#isAlive}}：判断线程是否已启动且尚未结束
- {{Jref java.lang.Thread#join}}：等待新线程执行完毕
- [`Thread`](../index.md)：这个类型的全部成员
