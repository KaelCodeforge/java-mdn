---
title: setDaemon()
compat: java.lang.Thread#setDaemon
---

# setDaemon()

```java
public final void setDaemon(boolean enabled)
```

## 描述

将该线程标记为守护线程（daemon thread）或用户线程。当 Java Virtual Machine 中正在运行的线程只剩下守护线程时，虚拟机就会退出。本方法必须在启动线程之前调用。

## 参数

<dl class="api-list">
<dt><code>enabled</code></dt>
<dd>为 <code>true</code> 时把该线程标记为守护线程，为 <code>false</code> 时标记为用户线程。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 线程已经存活（已启动且尚未结束） | `IllegalThreadStateException` |
| `checkAccess` 判定当前线程无权修改该线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#setDaemon-basic -->
```java
final CountDownLatch daemonRelease = new CountDownLatch(1);
Thread daemonDemo = new Thread(() -> {
    try {
        daemonRelease.await();
    } catch (InterruptedException ignored) {
    }
}, "daemon-demo");
daemonDemo.setDaemon(true);
System.out.println("setDaemon(true) 后 isDaemon -> " + daemonDemo.isDaemon());
// => setDaemon(true) 后 isDaemon -> true
daemonDemo.start();
try {
    daemonDemo.setDaemon(false);
} catch (IllegalThreadStateException ex) {
    System.out.println("运行中 setDaemon -> " + ex.getClass().getName());
// => 运行中 setDaemon -> java.lang.IllegalThreadStateException
}
daemonRelease.countDown();
daemonDemo.join();
System.out.println("设置后一直保持 daemon -> " + daemonDemo.isDaemon());
// => 设置后一直保持 daemon -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#setDaemon}}

## 参见

- {{Jref java.lang.Thread#isDaemon}}：查询线程是否为守护线程
- {{Jref java.lang.Thread#start}}：启动线程，启动后不能再修改守护属性
- [`Thread`](../index.md)：这个类型的全部成员
