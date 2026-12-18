---
title: isDaemon()
compat: java.lang.Thread#isDaemon
---

# isDaemon()

```java
public final boolean isDaemon()
```

## 描述

测试该线程是否是守护线程（daemon thread）。新建的线程默认是非守护线程，除非创建它的线程本身是守护线程（子线程继承创建者的守护属性）。当 Java Virtual Machine 中只剩下守护线程在运行时，虚拟机就会退出，因此守护线程适合执行不影响程序退出的后台任务。

## 返回值

如果该线程是守护线程，返回 `true`；否则返回 `false`。

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#isDaemon-basic -->
```java
Thread daemonCheck = new Thread(() -> {}, "daemon-check");
System.out.println("新线程默认 daemon -> " + daemonCheck.isDaemon());
// => 新线程默认 daemon -> false
daemonCheck.setDaemon(true);
System.out.println("setDaemon(true) 后 -> " + daemonCheck.isDaemon());
// => setDaemon(true) 后 -> true
System.out.println("main 线程 daemon -> " + Thread.currentThread().isDaemon());
// => main 线程 daemon -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#isDaemon}}

## 参见

- {{Jref java.lang.Thread#setDaemon}}：把线程标记为守护线程或用户线程
- {{Jref java.lang.Thread#isAlive}}：判断线程是否存活
- [`Thread`](../index.md)：这个类型的全部成员
