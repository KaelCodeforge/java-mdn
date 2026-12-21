---
title: getSecurityContext()
compat: java.lang.SecurityManager#getSecurityContext
---

# getSecurityContext()

```java
public Object getSecurityContext()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.getSecurityContext` 创建一个封装当前执行环境的对象，也就是当前调用上下文的一份“快照”。它用在“受托方法代替另一个方法执行敏感操作”的场景：例如三参数的 `checkConnect` 和两参数的 `checkRead` 都需要判断另一个（可能不受信任的）方法自己是否有权读文件或打开套接字，于是先用这个方法保存那个方法调用时的上下文，之后再拿它做权限判断。

默认实现返回一个 `java.security.AccessControlContext` 对象（取自 `AccessController.getContext()`）。这个对象可以传给带上下文参数的 `checkPermission(Permission, Object)`、`checkConnect(String, int, Object)`、`checkRead(String, Object)` 等方法；如果传给这些方法的是其他类型（包括 `null`），它们会抛出 `SecurityException`。

## 返回值

返回 `Object`：一个实现相关的对象，封装了足够的信息以便稍后针对当前执行环境做安全检查。默认实现返回 `AccessControlContext` 实例。

## 示例

**默认返回 `AccessControlContext`；把它传给要求上下文的检查方法；传入非上下文对象会被拒绝**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#getSecurityContext -->
```java
SecurityManager sm = new Probe();
Object context = sm.getSecurityContext();
System.out.println("返回对象: " + (context == null ? "null" : context.getClass().getName()));
// => 返回对象: java.security.AccessControlContext
try {
    sm.checkPermission(new RuntimePermission("probe"), "不是 AccessControlContext");
} catch (SecurityException e) {
    System.out.println("上下文不是 AccessControlContext 时抛: " + e.getClass().getSimpleName());
// => 上下文不是 AccessControlContext 时抛: SecurityException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#getSecurityContext}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission-Object}}：在指定安全上下文中做权限检查
- {{Jref java.lang.SecurityManager#checkConnect-String-int-Object}}：带上下文的套接字连接检查
- {{Jref java.lang.SecurityManager#checkRead-String-Object}}：带上下文的文件读取检查
- [`SecurityManager`](../index.md)：这个类型的全部成员
