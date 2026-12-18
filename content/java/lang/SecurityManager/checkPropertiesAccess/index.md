---
title: checkPropertiesAccess()
compat: java.lang.SecurityManager#checkPropertiesAccess
---

# checkPropertiesAccess()

```java
public void checkPropertiesAccess()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkPropertiesAccess()`** 检查调用线程是否有权访问或修改系统属性；没有权限时抛出 `SecurityException`。`System.getProperties` 与 `System.setProperties` 会用到这项检查。默认实现调用 `checkPermission`，传入 `PropertyPermission("*", "read,write")`，即同时要求读取和写入全部属性。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有访问或修改系统属性的权限 | `SecurityException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkPropertiesAccess`。

## 示例

默认实现转交的 `PropertyPermission("*", "read,write")` 权限：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkPropertiesAccess-basic -->
```java
SecurityManager propsSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.util.PropertyPermission" "*" "read,write")
    }
};
propsSm.checkPropertiesAccess();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPropertiesAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkPropertyAccess}}：只检查读取单个属性
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- [`SecurityManager`](../index.md)：这个类型的全部成员
