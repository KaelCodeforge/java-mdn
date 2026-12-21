---
title: checkAwtEventQueueAccess()
compat: java.lang.SecurityManager#checkAwtEventQueueAccess
---

# checkAwtEventQueueAccess()

```java
public void checkAwtEventQueueAccess()
```

## 描述

> **已废弃并已删除**：`SecurityManager` 已废弃，本成员随之废弃，且已在后续 JDK 中删除；此处仅保留供对照旧代码。

`SecurityManager` 的 **`checkAwtEventQueueAccess()`** 检查调用线程是否有权访问 AWT 事件队列；不允许时抛出 `SecurityException`。默认实现调用 `checkPermission`，传入 `AWTPermission("accessEventQueue")`；在不包含 `java.awt` 的精简环境中改为检查 `java.security.AllPermission`。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有访问 AWT 事件队列的权限 | `SecurityException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkAwtEventQueueAccess`。

## 示例

默认实现转交的 `accessEventQueue` 权限：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkAwtEventQueueAccess-basic -->
```java
SecurityManager awtSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.awt.AWTPermission" "accessEventQueue")
    }
};
awtSm.checkAwtEventQueueAccess();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkAwtEventQueueAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkPrintJobAccess}}：另一项 AWT 相关的访问检查
- [`SecurityManager`](../index.md)：这个类型的全部成员
