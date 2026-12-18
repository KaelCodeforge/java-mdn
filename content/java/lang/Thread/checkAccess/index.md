---
title: checkAccess()
compat: java.lang.Thread#checkAccess
---

# checkAccess()

```java
public final void checkAccess()
```

## 描述

> **已废弃**：该成员已废弃，新代码不应再使用。

`Thread` 的实例方法 **`checkAccess()`** 检查当前正在运行的线程是否有权限修改这个线程。它本身不返回检查结果，而是在没有权限时直接抛出异常。

如果没有安装安全管理器，本方法什么都不做，直接返回。如果安装了安全管理器，则会以这个线程对象为参数调用安全管理器的 `checkAccess(Thread)` 方法，由它决定是否抛出 `SecurityException`。

`setName`、`setPriority`、`setDaemon`、`setUncaughtExceptionHandler` 等修改线程状态的方法，在修改前都会先调用 `checkAccess()`。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程不被允许访问这个线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Runtime.java#checkAccess-basic -->
```java
Thread accessThread = new Thread(() -> {}, "check-access");
accessThread.checkAccess();
Thread.currentThread().checkAccess();
System.out.println("未安装 SecurityManager -> " + (System.getSecurityManager() == null));
// => 未安装 SecurityManager -> true
System.out.println("checkAccess() 无返回值，有权限时正常返回");
// => checkAccess() 无返回值，有权限时正常返回
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#checkAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 安全管理器中真正执行检查的方法
- {{Jref java.lang.Thread#setPriority}} —— 修改优先级前会先检查访问权限
- {{Jref java.lang.Thread#setName}} —— 修改名称前会先检查访问权限
- [`Thread`](../index.md) —— 这个类型的全部成员
