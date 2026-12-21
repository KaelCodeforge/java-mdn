---
title: uncaughtException()
compat: java.lang.ThreadGroup#uncaughtException
---

# uncaughtException()

```java
public void uncaughtException(Thread thread, Throwable cause)
```

## 描述

`uncaughtException(Thread, Throwable)` 在线程组中的线程因未捕获异常而终止、且该线程没有安装自己的 `Thread.UncaughtExceptionHandler` 时由虚拟机调用。

`ThreadGroup` 的默认实现按以下顺序处理：

1. 如果本线程组有父线程组，就把同样的两个参数转交给父组的 `uncaughtException`，一路向上传递。
2. 否则（到达顶层组）检查是否安装了默认的未捕获异常处理器（`Thread.getDefaultUncaughtExceptionHandler()`），有就调用它的 `uncaughtException`。
3. 如果也没有默认处理器：当异常是 `ThreadDeath` 时不做特殊处理；否则把包含线程名和完整堆栈的 `Exception in thread "线程名"` 信息，通过 `Throwable.printStackTrace` 打印到标准错误流 `System.err`。

应用可以继承 `ThreadGroup` 并重写 `uncaughtException`，为整个线程组的未捕获异常提供统一处理。这个类本身就实现了 `Thread.UncaughtExceptionHandler`，所以也可以直接把它注册到单个线程上。

## 参数

<dl class="api-list">
<dt><code>thread</code></dt>
<dd>即将退出的线程。</dd>
<dt><code>cause</code></dt>
<dd>未被捕获的异常。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**重写 uncaughtException 处理线程组内线程的未捕获异常**

<!-- doctest java/lang/ThreadGroup/ThreadGroupThreads.java#uncaughtException-custom -->
```java
ThreadGroup handlerGroup = new ThreadGroup("handler-group") {
    @Override
    public void uncaughtException(Thread t, Throwable e) {
        System.out.println("捕获到未捕获异常：线程=" + t.getName()
                + "，异常=" + e.getClass().getSimpleName() + "：" + e.getMessage());
// => 捕获到未捕获异常：线程=failing-thread，异常=IllegalStateException：boom
    }
};
Thread failing = new Thread(handlerGroup, () -> {
    throw new IllegalStateException("boom");
}, "failing-thread");
failing.start();
failing.join();
```
<!-- /doctest -->

**没有重写时，子组会把异常转交给父组的 uncaughtException**

<!-- doctest java/lang/ThreadGroup/ThreadGroupThreads.java#uncaughtException-forward -->
```java
AtomicReference<String> captured = new AtomicReference<>();
ThreadGroup parentHandler = new ThreadGroup("parent-handler") {
    @Override
    public void uncaughtException(Thread t, Throwable e) {
        captured.set(t.getName() + " -> " + e);
    }
};
ThreadGroup plainChild = new ThreadGroup(parentHandler, "plain-child");
Thread plainThread = new Thread(plainChild, "manual-thread");
plainChild.uncaughtException(plainThread, new IllegalArgumentException("bad-argument"));
System.out.println("子组转发给父组处理 -> " + captured.get());
// => 子组转发给父组处理 -> manual-thread -> java.lang.IllegalArgumentException: bad-argument
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#uncaughtException}}

## 参见

- {{Jref java.lang.Thread#setDefaultUncaughtExceptionHandler}}：设置全局默认处理器
- {{Jref java.lang.Thread#getDefaultUncaughtExceptionHandler}}：读取全局默认处理器
- [`ThreadGroup`](../index.md)：这个类型的全部成员
