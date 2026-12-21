---
title: checkCreateClassLoader()
compat: java.lang.SecurityManager#checkCreateClassLoader
---

# checkCreateClassLoader()

```java
public void checkCreateClassLoader()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkCreateClassLoader()`** 检查调用线程是否有权创建新的类加载器；没有权限时抛出 `SecurityException`。默认实现调用 `checkPermission`，传入 `RuntimePermission("createClassLoader")`。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有创建类加载器的权限 | `SecurityException` |

`ClassLoader` 的构造器会触发这项检查。覆写此方法时，应在原本要抛异常的路径上调用 `super.checkCreateClassLoader`。

## 示例

默认实现转交的 `createClassLoader` 权限：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkCreateClassLoader-basic -->
```java
SecurityManager classLoaderSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "createClassLoader")
    }
};
classLoaderSm.checkCreateClassLoader();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkCreateClassLoader}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkPackageAccess}}：类加载时对受限包的检查
- {{Jref java.lang.SecurityManager#checkPackageDefinition}}：类加载时定义类的包检查
- [`SecurityManager`](../index.md)：这个类型的全部成员
