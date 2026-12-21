---
title: getDefaultUncaughtExceptionHandler()
compat: java.lang.Thread#getDefaultUncaughtExceptionHandler
---

# getDefaultUncaughtExceptionHandler()

```java
public static Thread.UncaughtExceptionHandler getDefaultUncaughtExceptionHandler()
```

## 描述

`Thread` 的静态方法 **`getDefaultUncaughtExceptionHandler()`** 返回在线程因未捕获异常而突然终止时使用的**默认**未捕获异常处理器。

## 返回值

返回 `Thread.UncaughtExceptionHandler`，即所有线程的默认未捕获异常处理器；如果从来没有设置过默认处理器，返回 `null`，表示当前没有默认处理器。与单个线程的处理器不同，默认处理器是全局的静态状态，通常通过 `setDefaultUncaughtExceptionHandler` 设置。

## 示例

**设置默认处理器、观察它接收未捕获异常，然后恢复原值**

<!-- doctest java/lang/Thread/ThreadJob021Handlers.java#getDefaultUncaughtExceptionHandler-basic -->
```java
Thread.UncaughtExceptionHandler saved = Thread.getDefaultUncaughtExceptionHandler();
java.util.concurrent.atomic.AtomicReference<String> seen = new java.util.concurrent.atomic.AtomicReference<>();
Thread.UncaughtExceptionHandler custom = (thread, error) ->
        seen.set(thread.getName() + " -> " + error);
try {
    Thread.setDefaultUncaughtExceptionHandler(custom);
    System.out.println("设置后 getDefaultUncaughtExceptionHandler() == custom -> "
            + (Thread.getDefaultUncaughtExceptionHandler() == custom));
// => 设置后 getDefaultUncaughtExceptionHandler() == custom -> true
    Thread worker = new Thread(() -> {
        throw new RuntimeException("from-worker");
    }, "default-handler-worker");
    worker.start();
    worker.join();
    System.out.println("默认处理器收到 -> " + seen.get());
// => 默认处理器收到 -> default-handler-worker -> java.lang.RuntimeException: from-worker
} finally {
    Thread.setDefaultUncaughtExceptionHandler(saved);
}
System.out.println("恢复后与保存的处理器相同 -> "
        + (Thread.getDefaultUncaughtExceptionHandler() == saved));
// => 恢复后与保存的处理器相同 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getDefaultUncaughtExceptionHandler}}

## 参见

- {{Jref java.lang.Thread#setDefaultUncaughtExceptionHandler}} —— 设置全局默认处理器，传 `null` 表示取消
- {{Jref java.lang.Thread#UncaughtExceptionHandler}} —— 处理器接口本身
- {{Jref java.lang.Thread#getUncaughtExceptionHandler}} —— 查询某个线程当前生效的处理器
- [`Thread`](../index.md) —— 这个类型的全部成员
