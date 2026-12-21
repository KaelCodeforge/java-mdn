---
title: getContextClassLoader()
compat: java.lang.Thread#getContextClassLoader
---

# getContextClassLoader()

```java
public ClassLoader getContextClassLoader()
```

## 描述

`Thread` 的实例方法 **`getContextClassLoader()`** 返回这个线程的**上下文类加载器**（context ClassLoader）。上下文类加载器由创建该线程的代码提供，供此线程中运行的代码在加载类和资源时使用。

如果从未通过 `setContextClassLoader` 设置过，默认值来自父线程（创建者线程）的上下文类加载器；原始线程（虚拟机启动时的主线程）的上下文类加载器通常被设为加载应用程序的类加载器。

如果存在安全管理器，且调用方的类加载器不为 `null`、也不是该上下文类加载器的同一个或祖先，则本方法会以 `RuntimePermission("getClassLoader")` 权限调用安全管理器的 `checkPermission`，验证是否允许读取上下文类加载器，可能抛出 `SecurityException`。

## 返回值

返回这个线程的上下文 `ClassLoader`。如果上下文类加载器被显式设为 `null`，本方法返回 `null`，表示使用系统类加载器（若系统类加载器不可用，则使用启动类加载器）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程不被允许获取上下文类加载器 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Handlers.java#getContextClassLoader-basic -->
```java
Thread current = Thread.currentThread();
ClassLoader context = current.getContextClassLoader();
System.out.println("当前线程有上下文类加载器 -> " + (context != null));
// => 当前线程有上下文类加载器 -> true
Thread child = new Thread(() -> {}, "ctx-child");
System.out.println("新线程默认继承创建者的上下文类加载器 -> " + (child.getContextClassLoader() == context));
// => 新线程默认继承创建者的上下文类加载器 -> true
child.setContextClassLoader(null);
System.out.println("子线程 setContextClassLoader(null) 后 getContextClassLoader() -> " + child.getContextClassLoader());
// => 子线程 setContextClassLoader(null) 后 getContextClassLoader() -> null
System.out.println("当前线程的上下文类加载器不受影响 -> " + (current.getContextClassLoader() == context));
// => 当前线程的上下文类加载器不受影响 -> true
```
<!-- /doctest -->

**设置自定义上下文类加载器并恢复**

<!-- doctest java/lang/Thread/ThreadJob021Handlers.java#getContextClassLoader-restore -->
```java
Thread mainThread = Thread.currentThread();
ClassLoader originalLoader = mainThread.getContextClassLoader();
ClassLoader customLoader = new ClassLoader(originalLoader) {};
mainThread.setContextClassLoader(customLoader);
try {
    System.out.println("setContextClassLoader(custom) 后 getContextClassLoader() == custom -> "
            + (mainThread.getContextClassLoader() == customLoader));
// => setContextClassLoader(custom) 后 getContextClassLoader() == custom -> true
} finally {
    mainThread.setContextClassLoader(originalLoader);
}
System.out.println("恢复后 getContextClassLoader() == original -> "
        + (mainThread.getContextClassLoader() == originalLoader));
// => 恢复后 getContextClassLoader() == original -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getContextClassLoader}}

## 参见

- {{Jref java.lang.Thread#setContextClassLoader}} —— 设置当前线程的上下文类加载器
- [`ClassLoader`](../../ClassLoader/index.md) —— 类加载器本身
- [`Thread`](../index.md) —— 这个类型的全部成员
