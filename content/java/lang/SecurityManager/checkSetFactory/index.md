---
title: checkSetFactory()
compat: java.lang.SecurityManager#checkSetFactory
---

# checkSetFactory()

```java
public void checkSetFactory()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkSetFactory()`** 检查调用线程是否有权设置 `ServerSocket` / `Socket` 使用的套接字工厂，或 `URL` 使用的流处理器工厂；没有权限时抛出 `SecurityException`。默认实现调用 `checkPermission`，传入 `RuntimePermission("setFactory")`。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有设置套接字工厂或流处理器工厂的权限 | `SecurityException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkSetFactory`。

## 示例

默认实现转交的 `setFactory` 权限：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkSetFactory-basic -->
```java
SecurityManager factorySm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "setFactory")
    }
};
factorySm.checkSetFactory();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkSetFactory}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkCreateClassLoader}}：另一项检查全局可替换组件的操作
- [`SecurityManager`](../index.md)：这个类型的全部成员
