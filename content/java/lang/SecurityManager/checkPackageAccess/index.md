---
title: checkPackageAccess()
compat: java.lang.SecurityManager#checkPackageAccess
---

# checkPackageAccess()

```java
public void checkPackageAccess(String packageName)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkPackageAccess(String packageName)`** 检查调用线程是否有权访问指定包；没有权限时抛出 `SecurityException`。类加载器的 `loadClass` 方法会调用它。

## 参数

<dl class="api-list">
<dt><code>packageName</code></dt>
<dd>包名；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有访问该受限包的权限 | `SecurityException` |
| `packageName` 为 `null` | `NullPointerException` |

默认实现先从 `java.security.Security.getProperty("package.access")` 读取逗号分隔的受限包列表，检查 `packageName` 是否以其中某一项开头或相等；若是，则调用 `checkPermission`，传入 `RuntimePermission("accessClassInPackage." + packageName)`。不在受限列表里的包直接放行。

覆写时应在覆写方法的第一行调用 `super.checkPackageAccess`。

## 示例

受限包与非受限包，以及 `null` 包名：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkPackageAccess-basic -->
```java
SecurityManager pkgSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => java.lang 不在受限包列表里，未请求权限
    }
};
pkgSm.checkPackageAccess("java.lang");
System.out.println("java.lang 不在受限包列表里，未请求权限");
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "accessClassInPackage.sun.misc")
pkgSm.checkPackageAccess("sun.misc");
try {
    pkgSm.checkPackageAccess(null);
} catch (NullPointerException ex) {
    System.out.println("pkg 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => pkg 为 null -> java.lang.NullPointerException - package name can't be null
}
System.out.println("package.access 第一项 -> " + Security.getProperty("package.access").split(",")[0]);
// => package.access 第一项 -> sun.
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPackageAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkPackageDefinition}}：检查在指定包里定义类
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- [`SecurityManager`](../index.md)：这个类型的全部成员
