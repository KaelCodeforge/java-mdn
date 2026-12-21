---
title: stop()
compat: java.lang.Thread#stop
---

# stop()

```java
public final void stop()
public final void stop(Throwable object)
```

## 描述

> **已删除**：`stop(Throwable)` 已在后续 JDK 中删除；`stop()` 仍保留但已废弃。

`stop()` 强制该线程停止执行；`stop(Throwable)` 则总是抛出 `UnsupportedOperationException`。两个重载均已废弃，不应在新代码中使用。

无参 `stop()` 的行为：如果安装了安全管理器，会先调用其 `checkAccess`；当试图停止的不是当前线程本身时，还会以 `RuntimePermission("stopThread")` 调用 `checkPermission`，这两步都可能抛出 `SecurityException`。随后目标线程被强制异常停止，并在其内部抛出一个新创建的 `ThreadDeath` 对象。允许停止尚未启动的线程；如果它之后被启动，会立即终止。`ThreadDeath` 会使 `try` 语句的 `finally` 块得到执行，但应用通常不应捕获它，若确实捕获了必须重新抛出，目标线程才能真正死亡。顶层未捕获异常处理器遇到 `ThreadDeath` 时既不打印消息也不通知应用。

本方法已废弃，原因是它本质上不安全：`Thread.stop` 抛出 `ThreadDeath` 会导致线程释放它已持有的所有监视器锁。如果这些锁保护的对象正处于不一致状态，损坏的对象就会暴露给其他线程，可能引发任意行为。许多 `stop` 的用途应改为修改一个标志变量来通知目标线程停止运行，由目标线程定期检查该变量并有序地从 `run` 返回；如果目标线程长时间等待，应使用 `interrupt` 中断等待。

`stop(Throwable)` 重载最初设计为强制线程停止并抛出给定的 `Throwable`，因不安全且可能让目标线程收到未准备好处理的异常而废弃，当前实现直接抛出 `UnsupportedOperationException`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd><code>stop(Throwable)</code> 重载的参数，被忽略。无参的 <code>stop()</code> 不接收参数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程无权修改该线程（`stop()` 在安装安全管理器时检查） | `SecurityException` |
| 调用 `stop(Throwable)` 重载 | `UnsupportedOperationException`（总是抛出） |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#stop-basic -->
```java
Thread stopDemo = new Thread(() -> {
    while (true) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {
        }
    }
}, "stop-demo");
stopDemo.start();
Thread.sleep(20);
stopDemo.stop();
stopDemo.join(2000);
System.out.println("stop 后 isAlive -> " + stopDemo.isAlive());
// => stop 后 isAlive -> false
```
<!-- /doctest -->

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#stop-throwable -->
```java
Thread throwableDemo = new Thread(() -> {}, "stop-throwable-demo");
try {
    throwableDemo.stop(new RuntimeException("ignored"));
} catch (UnsupportedOperationException ex) {
    System.out.println("stop(Throwable) -> " + ex.getClass().getName());
// => stop(Throwable) -> java.lang.UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#stop, java.lang.Thread#stop-Throwable}}

## 参见

- {{Jref java.lang.Thread#interrupt}}：推荐的协作式停止方式
- {{Jref java.lang.Thread#isAlive}}：判断线程是否还存活
- {{Jref java.lang.Thread#run}}：线程任务体
- [`Thread`](../index.md)：这个类型的全部成员
