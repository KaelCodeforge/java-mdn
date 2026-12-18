---
title: getState()
compat: java.lang.Thread#getState
---

# getState()

```java
public Thread.State getState()
```

## 描述

`Thread` 的实例方法 **`getState()`** 返回这个线程当前所处的状态。这些状态是虚拟机层面的线程状态，不反映操作系统的线程状态。

这个方法是为**监控系统状态**设计的，不应用于同步控制：状态的读取只是某一瞬间的快照，读完就可能已经变化，不能拿它代替 `join()`、`wait()` 等同步手段判断线程是否结束或某个条件是否成立。各个状态的含义见 {{Jref java.lang.Thread#State}}。

## 返回值

返回 `Thread.State` 枚举值，表示这个线程当前的状态，可能为 `NEW`、`RUNNABLE`、`BLOCKED`、`WAITING`、`TIMED_WAITING` 或 `TERMINATED`，不会返回 `null`。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#getState-basic -->
```java
Thread stateDemo = new Thread(() -> {}, "getstate-fresh");
System.out.println("新建未启动 -> " + stateDemo.getState());
// => 新建未启动 -> NEW
stateDemo.start();
stateDemo.join();
System.out.println("join 返回后 -> " + stateDemo.getState());
// => join 返回后 -> TERMINATED
System.out.println("状态是 Thread.State 枚举 -> " + (stateDemo.getState() instanceof Thread.State));
// => 状态是 Thread.State 枚举 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getState}}

## 参见

- {{Jref java.lang.Thread#State}} —— 线程状态的完整枚举与各状态含义
- {{Jref java.lang.Thread#isAlive}} —— 线程是否已启动且尚未终止
- {{Jref java.lang.Thread#join}} —— 等待线程终止的同步方法
- [`Thread`](../index.md) —— 这个类型的全部成员
