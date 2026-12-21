---
title: activeCount()
compat: java.lang.ThreadGroup#activeCount
---

# activeCount()

```java
public int activeCount()
```

## 描述

`activeCount()` 返回本线程组及其所有子组中**活动线程数量的估计值**：它会递归遍历本组的所有子组，把各组的活动线程数加起来。

结果只是估计，不是精确快照：遍历内部数据结构期间可能有线程启动或结束，数量随时会变，系统线程的存在也可能影响计数。这个方法主要用于调试和监控，不适合用来做同步或容量判断；要拿到线程本身，见 {{Jref java.lang.ThreadGroup#enumerate}}。

## 返回值

`int`：本线程组以及所有以本组为祖先的线程组中活动线程数量的估计值。没有活动线程时返回 `0`；线程组销毁后也返回 `0`。返回值是计数，不是线程集合，也不返回任何线程引用。

## 示例

**单个组：启动前、运行中、结束后的计数**

<!-- doctest java/lang/ThreadGroup/ThreadGroupThreads.java#activeCount-running -->
```java
ThreadGroup group = new ThreadGroup("count-group");
CountDownLatch started = new CountDownLatch(1);
Thread worker = new Thread(group, () -> {
    started.countDown();
    try {
        Thread.sleep(60000);
    } catch (InterruptedException e) {
        // 被主线程 interrupt 后退出
    }
}, "worker");
System.out.println("启动前 activeCount() -> " + group.activeCount());
// => 启动前 activeCount() -> 0
worker.start();
started.await();
System.out.println("运行中 activeCount() -> " + group.activeCount());
// => 运行中 activeCount() -> 1
worker.interrupt();
worker.join();
System.out.println("结束后 activeCount() -> " + group.activeCount());
// => 结束后 activeCount() -> 0
```
<!-- /doctest -->

**子组里的线程也会被计入**

<!-- doctest java/lang/ThreadGroup/ThreadGroupThreads.java#activeCount-subgroups -->
```java
ThreadGroup root = new ThreadGroup("count-root");
ThreadGroup child = new ThreadGroup(root, "count-child");
CountDownLatch gate = new CountDownLatch(1);
Thread rootWorker = new Thread(root, () -> {
    try {
        gate.await();
    } catch (InterruptedException e) {
        // 结束
    }
}, "root-worker");
Thread childWorker = new Thread(child, () -> {
    try {
        gate.await();
    } catch (InterruptedException e) {
        // 结束
    }
}, "child-worker");
rootWorker.start();
childWorker.start();
System.out.println("root.activeCount()（含子组）-> " + root.activeCount());
// => root.activeCount()（含子组）-> 2
System.out.println("child.activeCount() -> " + child.activeCount());
// => child.activeCount() -> 1
gate.countDown();
rootWorker.join();
childWorker.join();
System.out.println("线程结束后 root.activeCount() -> " + root.activeCount());
// => 线程结束后 root.activeCount() -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#activeCount}}

## 参见

- {{Jref java.lang.ThreadGroup#activeGroupCount}}：线程组数量的估计
- {{Jref java.lang.ThreadGroup#enumerate}}：把线程或子组的引用复制到数组
- {{Jref java.lang.ThreadGroup#list}}：打印整棵线程组树，便于调试
- [`ThreadGroup`](../index.md)：这个类型的全部成员
