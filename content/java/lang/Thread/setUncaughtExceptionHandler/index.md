---
title: setUncaughtExceptionHandler()
compat: java.lang.Thread#setUncaughtExceptionHandler
---

# setUncaughtExceptionHandler()

```java
public void setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handler)
```

## 描述

设置当该线程因未捕获异常而突然终止时所调用的处理器。线程通过显式设置处理器，可以完全控制自己如何响应未捕获异常；如果没有设置处理器，则由线程的 `ThreadGroup` 对象充当处理器。

## 参数

<dl class="api-list">
<dt><code>handler</code></dt>
<dd>用作该线程未捕获异常处理器的对象；传入 <code>null</code> 表示该线程没有显式处理器，恢复由线程组处理。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程无权修改该线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#setUncaughtExceptionHandler-basic -->
```java
final String[] handlerCaptured = new String[2];
Thread.UncaughtExceptionHandler handler = (thread, error) -> {
    handlerCaptured[0] = thread.getName();
    handlerCaptured[1] = error.getClass().getSimpleName() + ": " + error.getMessage();
};
Thread boomDemo = new Thread(() -> {
    throw new RuntimeException("boom");
}, "explicit-handler-demo");
boomDemo.setUncaughtExceptionHandler(handler);
System.out.println("getUncaughtExceptionHandler 返回同一实例 -> " + (boomDemo.getUncaughtExceptionHandler() == handler));
// => getUncaughtExceptionHandler 返回同一实例 -> true
boomDemo.start();
boomDemo.join();
System.out.println("处理器收到 -> " + handlerCaptured[0] + " / " + handlerCaptured[1]);
// => 处理器收到 -> explicit-handler-demo / RuntimeException: boom
Thread resetDemo = new Thread(() -> {});
resetDemo.setUncaughtExceptionHandler(handler);
resetDemo.setUncaughtExceptionHandler(null);
System.out.println("设为 null 后回到线程组 -> " + (resetDemo.getUncaughtExceptionHandler() == resetDemo.getThreadGroup()));
// => 设为 null 后回到线程组 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#setUncaughtExceptionHandler}}

## 参见

- {{Jref java.lang.Thread#getUncaughtExceptionHandler}}：查询该线程当前生效的处理器
- {{Jref java.lang.Thread#setDefaultUncaughtExceptionHandler}}：设置全局默认处理器
- [`Thread`](../index.md)：这个类型的全部成员
