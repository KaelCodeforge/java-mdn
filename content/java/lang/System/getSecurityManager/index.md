---
title: getSecurityManager()
compat: java.lang.System#getSecurityManager
---

# getSecurityManager()

```java
public static SecurityManager getSecurityManager()
```

## 描述

> **已废弃**：安全管理器机制已废弃，`System.getSecurityManager()` 随之废弃，新代码不应再依赖它。

`System` 的 **`getSecurityManager()`** 获取系统安全接口，也就是当前应用已经建立的安全管理器。

## 返回值

如果当前应用已经建立了安全管理器，返回这个 `SecurityManager` 对象本身；否则返回 `null`。许多 `System` 方法在访问敏感资源前都会通过它检查权限，它返回 `null` 表示当前没有启用这类检查。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#getSecurityManager-basic -->
```java
System.out.println("默认情况下没有安全管理器 -> " + (System.getSecurityManager() == null));
// => 默认情况下没有安全管理器 -> true
SecurityManager installed = new RecordingSecurityManager();
try {
    System.setSecurityManager(installed);
    System.out.println("安装后 getSecurityManager 返回同一个对象 -> " + (System.getSecurityManager() == installed));
// => 安装后 getSecurityManager 返回同一个对象 -> true
} finally {
    System.setSecurityManager(null);
}
System.out.println("移除后再次返回 null -> " + (System.getSecurityManager() == null));
// => 移除后再次返回 null -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#getSecurityManager}}

## 参见

- {{Jref java.lang.System#setSecurityManager}}：安装或移除安全管理器
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：安全管理器的权限检查入口
- {{Jref java.lang.System#exit}}：受安全管理器 `checkExit` 约束的退出操作
- [`System`](../index.md)：这个类型的全部成员
