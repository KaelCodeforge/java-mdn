---
title: setDefaultUncaughtExceptionHandler()
compat: java.lang.Thread#setDefaultUncaughtExceptionHandler
---

# setDefaultUncaughtExceptionHandler()

```java
public static void setDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handler)
```

## 描述

设置默认的未捕获异常处理器：当线程因未捕获异常而突然终止，且没有为该线程定义其他处理器时调用它。

未捕获异常的处理顺序是：先由线程自身显式设置的处理器处理，其次由线程的 `ThreadGroup` 处理，最后才轮到默认未捕获异常处理器。如果线程没有显式设置处理器，且它的线程组（包括各级父线程组）没有特化 `uncaughtException` 方法，就会调用默认处理器的 `uncaughtException` 方法。

通过设置默认处理器，应用可以为那些沿用系统默认行为的线程统一改变未捕获异常的处理方式，例如写到特定设备或文件。注意默认处理器通常不应再委托给线程的 `ThreadGroup`，否则可能造成无限递归。

## 参数

<dl class="api-list">
<dt><code>handler</code></dt>
<dd>用作默认未捕获异常处理器的对象；传入 <code>null</code> 表示取消默认处理器。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器且拒绝 `RuntimePermission("setDefaultUncaughtExceptionHandler")` | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#setDefaultUncaughtExceptionHandler-basic -->
```java
Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
final String[] defaultCaptured = new String[2];
try {
    Thread.setDefaultUncaughtExceptionHandler((thread, error) -> {
        defaultCaptured[0] = thread.getName();
        defaultCaptured[1] = error.getClass().getSimpleName();
    });
    System.out.println("设置后默认处理器非空 -> " + (Thread.getDefaultUncaughtExceptionHandler() != null));
// => 设置后默认处理器非空 -> true
    Thread boom = new Thread(() -> {
        throw new IllegalStateException("boom");
    }, "default-handler-demo");
    boom.start();
    boom.join();
    System.out.println("默认处理器收到 -> " + defaultCaptured[0] + " / " + defaultCaptured[1]);
// => 默认处理器收到 -> default-handler-demo / IllegalStateException
} finally {
    Thread.setDefaultUncaughtExceptionHandler(previous);
}
Thread.setDefaultUncaughtExceptionHandler(null);
System.out.println("设为 null 后 getDefaultUncaughtExceptionHandler() -> " + Thread.getDefaultUncaughtExceptionHandler());
// => 设为 null 后 getDefaultUncaughtExceptionHandler() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#setDefaultUncaughtExceptionHandler}}

## 参见

- {{Jref java.lang.Thread#getDefaultUncaughtExceptionHandler}}：读取当前的默认处理器
- {{Jref java.lang.Thread#setUncaughtExceptionHandler}}：为单个线程设置处理器
- {{Jref java.lang.Thread#getUncaughtExceptionHandler}}：查询某线程最终生效的处理器
- [`Thread`](../index.md)：这个类型的全部成员
