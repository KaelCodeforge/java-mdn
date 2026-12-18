---
title: SecurityManager(...)
compat: java.lang.SecurityManager#SecurityManager
---

# SecurityManager(...)

```java
public SecurityManager()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **构造器**创建一个新的安全管理器实例。如果当前已经安装了一个安全管理器，构造时会先调用已安装管理器的 `checkPermission`，检查调用线程是否拥有 `RuntimePermission("createSecurityManager")` 权限；没有安装时直接完成初始化。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 系统中已安装安全管理器，且它拒绝 `RuntimePermission("createSecurityManager")` | `SecurityException` |

## 示例

无参构造与通过匿名子类覆写 `checkPermission`：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#SecurityManager-construct -->
```java
SecurityManager constructed = new SecurityManager();
System.out.println("new SecurityManager() -> " + (constructed instanceof SecurityManager));
// => new SecurityManager() -> true
System.out.println("System.getSecurityManager() -> " + System.getSecurityManager());
// => System.getSecurityManager() -> null
```
<!-- /doctest -->

构造出的子类会接管各个 `check` 方法委托过来的权限检查：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#SecurityManager-construct-hook -->
```java
SecurityManager hooked = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "exitVM.0")
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "createClassLoader")
    }
};
hooked.checkExit(0);
hooked.checkCreateClassLoader();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#SecurityManager}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：构造器检查权限时调用的方法
- {{Jref java.lang.System#getSecurityManager}}：获取当前安装的安全管理器
- {{Jref java.lang.System#setSecurityManager}}：安装安全管理器
- [`SecurityManager`](../index.md)：这个类型的全部成员
