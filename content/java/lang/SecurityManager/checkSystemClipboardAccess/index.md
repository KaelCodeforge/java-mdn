---
title: checkSystemClipboardAccess()
compat: java.lang.SecurityManager#checkSystemClipboardAccess
---

# checkSystemClipboardAccess()

```java
public void checkSystemClipboardAccess()
```

## 描述

> **已废弃并已删除**：`SecurityManager` 已废弃，本成员随之废弃，且已在后续 JDK 中删除；此处仅保留供对照旧代码。

`SecurityManager.checkSystemClipboardAccess` 检查调用线程是否有权访问系统剪贴板。允许时安静返回，无权时抛出 `SecurityException`。它只负责权限判断，并不会真的去读写剪贴板。

默认实现调用 `checkPermission(new AWTPermission("accessClipboard"))`；在不包含 `java.awt` 的精简 Profile 中改为检查 `java.security.AllPermission`。如果子类重写了这个方法，应在原本要抛异常的位置调用 `super.checkSystemClipboardAccess()`，让父类的权限检查仍然生效。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有访问系统剪贴板的权限 | `SecurityException` |

## 示例

**权限检查通过：正常返回，并观察到底层调用的权限**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#checkSystemClipboardAccess-allowed -->
```java
Probe pClipAllow = new Probe();
pClipAllow.checkSystemClipboardAccess();
System.out.println("允许时正常返回，检查的权限: " + pClipAllow.lastPermission);
// => 允许时正常返回，检查的权限: AWTPermission(accessClipboard)
```
<!-- /doctest -->

**权限被拒绝：`checkPermission` 抛出的 `SecurityException` 直接向外传播**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#checkSystemClipboardAccess-denied -->
```java
Probe denyClip = new Probe();
denyClip.denyClipboard = true;
try {
    denyClip.checkSystemClipboardAccess();
} catch (SecurityException e) {
    System.out.println("拒绝剪贴板访问抛出: " + e.getMessage());
// => 拒绝剪贴板访问抛出: 拒绝 accessClipboard
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkSystemClipboardAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkAwtEventQueueAccess}}：检查是否可访问 AWT 事件队列
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：直接执行权限检查的通用入口
- {{Jref java.lang.SecurityManager#getSecurityContext}}：先保存当前安全上下文，稍后再做检查
- [`SecurityManager`](../index.md)：这个类型的全部成员
