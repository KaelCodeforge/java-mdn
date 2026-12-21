---
title: addShutdownHook()
compat: java.lang.Runtime#addShutdownHook
---

# addShutdownHook()

```java
public void addShutdownHook(Thread hook)
```

## 描述

`Runtime` 的 **`addShutdownHook(Thread)`** 注册一个虚拟机关闭钩子：当 JVM 开始关闭时，所有已注册的钩子线程会被启动并并发执行。

JVM 会在两种情况下关闭：程序正常退出（最后一个非守护线程结束，或调用了 `exit` / `System.exit`），或者虚拟机收到外部终止（如用户按下 `^C`、系统注销或关机）。所谓关闭钩子，就是一个**已初始化但尚未启动**的 `Thread`。关闭序列开始时，JVM 会以不保证的顺序启动所有已注册的钩子，等它们全部结束后再运行未执行的 finalizer（如果启用了退出时终结），最后停机。注意：关闭序列进行期间守护线程会继续运行；如果关闭是由调用 `exit` 发起的，非守护线程也会继续运行。

一旦关闭序列开始，就无法再注册或注销钩子，调用本方法或 {{Jref java.lang.Runtime#removeShutdownHook}} 都会抛 `IllegalStateException`；只有 {{Jref java.lang.Runtime#halt}} 能强行中止关闭过程。

钩子运行在 JVM 生命周期的敏感时刻，编写时要防御性：保证线程安全、尽量避免死锁、不要盲目依赖可能自己已注册关闭钩子因而正在关闭的服务（例如 AWT 事件分发线程，使用它可能导致死锁）。钩子还应当尽快完成工作：程序调用 `exit` 时，预期是 JVM 迅速关闭退出；而由于用户注销或系统关机导致虚拟机被终止时，底层操作系统可能只留出固定时间供其关闭退出。因此不要在钩子里尝试任何用户交互或执行长时间计算。

钩子里未捕获的异常按普通线程处理：交给线程组的 `uncaughtException`，其默认实现把异常的堆栈回溯打印到 `System.err` 并终止该线程；这不会导致 JVM 退出或停机。

在极少数情况下 JVM 会非正常中止（abort），即没有干净关闭就停止运行：例如被外部终止（Unix 上的 `SIGKILL` 信号、Windows 上的 `TerminateProcess` 调用），或本地方法出错（如破坏内部数据结构、试图访问不存在的内存）。JVM 中止时，无法保证关闭钩子是否会被执行。

## 参数

<dl class="api-list">
<dt><code>hook</code></dt>
<dd>一个已初始化但尚未启动的 <code>Thread</code> 对象。传入正在运行或已经运行过的线程、或者已经注册过的同一个钩子，都会抛异常。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的钩子已经注册过，或者可以确定它已经在运行或已经运行结束 | `IllegalArgumentException` |
| 虚拟机已经处于关闭过程中 | `IllegalStateException` |
| 存在安全管理器，且它拒绝 `RuntimePermission("shutdownHooks")` 权限 | `SecurityException` |

## 示例

**注册与注销**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#addShutdownHook-register -->
```java
Runtime hookRuntime = Runtime.getRuntime();
Thread hook = new Thread("job056-hook");
hookRuntime.addShutdownHook(hook);
System.out.println("注册后立即注销 -> " + hookRuntime.removeShutdownHook(hook));
// => 注册后立即注销 -> true
System.out.println("再次注销同一个 hook -> " + hookRuntime.removeShutdownHook(hook));
// => 再次注销同一个 hook -> false
```
<!-- /doctest -->

**重复注册同一个钩子**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#addShutdownHook-duplicate -->
```java
Runtime dupRuntime = Runtime.getRuntime();
Thread dupHook = new Thread();
dupRuntime.addShutdownHook(dupHook);
try {
    dupRuntime.addShutdownHook(dupHook);
} catch (IllegalArgumentException e) {
    System.out.println("重复注册同一个 hook -> " + e.getClass().getSimpleName());
// => 重复注册同一个 hook -> IllegalArgumentException
} finally {
    dupRuntime.removeShutdownHook(dupHook);
}
```
<!-- /doctest -->

**在子进程正常退出时观察钩子执行**

下面启动一个子进程，它注册钩子后让 `main` 正常返回；JVM 退出前会自动运行钩子线程，所以输出里能看到钩子打印的那一行。

<!-- doctest java/lang/Runtime/RuntimeJob056.java#addShutdownHook-child -->
```java
Process hookChild = new ProcessBuilder(
        System.getProperty("java.home") + "/bin/java",
        "-Dfile.encoding=UTF-8",
        "-cp", System.getProperty("java.class.path"),
        "RuntimeJob056$HookChild")
        .redirectErrorStream(true).start();
printChild(hookChild);

// => 子进程输出 -> 主流程结束 | shutdown hook 已执行
// => 子进程退出码 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#addShutdownHook}}

## 参见

- {{Jref java.lang.Runtime#removeShutdownHook}}：注销已注册的钩子
- {{Jref java.lang.Runtime#exit}}：启动正常的关闭序列，钩子会被执行
- {{Jref java.lang.Runtime#halt}}：强行停机，钩子不会被执行
