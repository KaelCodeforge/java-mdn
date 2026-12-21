---
title: getSystemClassLoader()
compat: java.lang.ClassLoader#getSystemClassLoader
---

# getSystemClassLoader()

```java
public static ClassLoader getSystemClassLoader()
```

## 描述

`ClassLoader` 的 **`getSystemClassLoader`** 返回用于委派的系统类加载器。它是新建 `ClassLoader` 实例的默认父加载器，通常也是启动应用的类加载器。

运行时启动序列很早就首次调用该方法，此时它会创建系统类加载器，并把它设为调用线程的上下文类加载器。默认的系统类加载器是实现相关的本类实例。

如果首次调用时系统属性 `java.system.class.loader` 有定义，该属性的值会被当作用作系统类加载器的类名：先由默认系统类加载器加载这个类，它必须提供一个接收单个 `ClassLoader` 参数的 `public` 构造器作为委派父级；然后用默认系统类加载器作为参数创建实例，这个实例就成为新的系统类加载器。

存在安全管理器时，如果调用方的类加载器非 `null`，并且调用方的类加载器不是系统类加载器本身、也不是系统类加载器的祖先，那么本方法会调用安全管理器的 `checkPermission` 方法，传入 `RuntimePermission("getClassLoader")` 权限，以校验对系统类加载器的访问；如果不允许访问，则抛出 `SecurityException`。

## 返回值

返回用于委派的系统 `ClassLoader`；如果不存在则返回 `null`。多次调用返回的是同一个实例。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器且其 `checkPermission` 不允许访问系统类加载器 | `SecurityException` |
| 在构造 `java.system.class.loader` 指定类加载器的过程中被递归调用 | `IllegalStateException` |
| `java.system.class.loader` 指定的类无法加载、缺少要求的构造器，或该构造器抛出了异常 | `Error`（底层原因可用 `getCause()` 取得） |

## 示例

**获取系统类加载器并确认其唯一性**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getSystemClassLoader-basic -->
```java
ClassLoader first = ClassLoader.getSystemClassLoader();
ClassLoader second = ClassLoader.getSystemClassLoader();
System.out.println("系统加载器非 null：" + (first != null) + "，两次调用是同一个实例：" + (first == second));
// => 系统加载器非 null：true，两次调用是同一个实例：true
System.out.println("它就是默认 Thread 的上下文类加载器："
        + (Thread.currentThread().getContextClassLoader() == first));
// => 它就是默认 Thread 的上下文类加载器：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getSystemClassLoader}}

## 参见

- {{Jref java.lang.ClassLoader#getParent}} —— 查看新建加载器委派到的父加载器
- {{Jref java.lang.ClassLoader#getSystemResource}} —— 通过系统类加载器查找资源
- {{Jref java.lang.ClassLoader#findSystemClass}} —— 通过系统类加载器查找类
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
