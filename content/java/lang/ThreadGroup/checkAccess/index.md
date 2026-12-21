---
title: checkAccess()
compat: java.lang.ThreadGroup#checkAccess
---

# checkAccess()

```java
public final void checkAccess()
```

## 描述

> **已废弃**：该成员已废弃，新代码不应再使用。

`checkAccess()` 检查当前运行的线程是否有权限修改本线程组。方法没有返回值：通过检查就直接返回；启用安全管理器时，它会调用安全管理器的 `checkAccess(this)`，检查 `RuntimePermission("modifyThreadGroup")` 权限，权限不足会抛 `SecurityException`。

`setDaemon`、`destroy`、`interrupt`、`getParent` 等修改或访问线程组的方法内部都会先调用它。没有安装安全管理器时，这个方法什么都不做，直接返回。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程没有 `modifyThreadGroup` 权限，被安全管理器拒绝 | `SecurityException` |

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#checkAccess-basic -->
```java
ThreadGroup access = new ThreadGroup("access-check");
access.checkAccess();
System.out.println("没有安全管理器时 checkAccess() 直接返回");
// => 没有安全管理器时 checkAccess() 直接返回
System.out.println("SecurityManager -> " + System.getSecurityManager());
// => SecurityManager -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#checkAccess}}

## 参见

- {{Jref java.lang.ThreadGroup#getParent}}：访问父组前也会调用 `checkAccess()`
- {{Jref java.lang.ThreadGroup#setDaemon}}：修改守护状态前先做权限检查
- {{Jref java.lang.ThreadGroup#destroy}}：销毁线程组前先做权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
